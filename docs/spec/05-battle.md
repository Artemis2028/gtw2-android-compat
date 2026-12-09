# 05. Battle rules

The battle is real time (no turns). Source of everything below: direct read of
the reference rules, plus the arithmetic cross-checked against measured setups
(04). Anything about frame rate is flagged.

## 1. Start of a battle

- Two sides (human = side 0, AI = side 1). Units are already deployed (04).
- An opening **countdown of 5 seconds** (battle time) runs. Nobody may launch
  until it ends; the human tapping a launcher during it sees "N sec to start".
  The AI also waits. The HUD shows the countdown (01).
- Ticker messages (max 5 queued) rotate every 5 s of battle time: the oldest
  line is dropped after 5 s. The first line of a round is "Your arsenal has
  been automatically deployed." when the human arsenal was auto-generated.
  Other lines: "CITY DESTROYED", "SILO DESTROYED", and the refusal strings in
  03.

## 2. Clock and speed

- Battle time advances only while not paused. Speeds: 0.25x, 0.5x, 1x, 2x,
  4x; each frame's elapsed real time is multiplied by the speed and
  fractional milliseconds carry over to the next frame so 0.25x is exactly a
  quarter. The speed button cycles 0.25 -> 0.5 -> 1 -> 2 -> 4 -> 0.25 and can
  be pressed while running or paused (it never un-pauses).
- A battle starts at the saved default speed (07). Changing speed in the
  battle does not change the saved default.
- Pause: the Pause button, the system Back key, or the app going to the
  background pause; Back while paused = Quit (to the menu/prep as in 01).
  Resume continues without a time jump.
- Everything advances with battle time: countdown, flights, flashes, ticker.

## 3. Launch budget ("ICBMs in the air")

Each side may have at most `launchBudget` missiles flying at once. Human:
8 (EASY), 6 (NORMAL), 5 (HARD); AI: 4 at every difficulty; plus 2 for every
owned region that is not one of the side's homes (allies). A missile counts
until it lands or is dropped. Bombers do not count. A side at its budget
cannot launch ("Too many ICBMs in the air (n)").

Difficulty (setting or per-game; see 07) changes only: the human's budget,
and the AI's target ordering (section 5). It does not change counts of units.

## 4. Impact resolution

When a missile (or bomber) reaches its target:
1. Spawn a flash (03). Play the impact sound.
2. The shooter's remainingWeapons -= warhead yield (never below 0). This
   happens at impact, not at launch, and also when the target was already
   destroyed.
3. Target city (still alive): lose min(yield, pop) population; owner's
   population drops by the same amount; "CITY DESTROYED" when it reaches 0.
   Loss tally (for Game Over): city row of the victim += yield (the full
   yield even if the city had less left; flagged).
4. Target launcher (not yet destroyed): destroyed. All its still-flying
   missiles vanish without impact (and are never subtracted from the owner's
   remainingWeapons: flagged). The owner's remainingWeapons -= yield x
   missiles it still held (bombers: yield). Loss tally += the same amount in
   the right row (silo / submarine / bomber) and size bucket. Ticker "SILO
   DESTROYED".
5. Target already destroyed: nothing else.

## 5. AI behavior

At build time (start of round) the AI lists every (own launcher, enemy
non-region unit) pair with its distance (wrapped, same as flight distance)
and sorts by distance ascending (closest pairs first). Then:
- EASY: shuffle the whole list randomly (random targeting);
- NORMAL: each pair's sort key = distance x (0.65 + 0.7 x random(0..1))
  (i.e. +-35% jitter), sorted ascending;
- HARD: pure closest-first.
Each "AI turn" (only after the countdown, and not paused), for each AI side
that is under its budget: take the first pair in the list where the target is
alive, the launcher is alive, no missile already in flight uses the same
target or the same launcher, and the launcher can fire at that target (has
missiles, target not a bomber, not a hidden submarine, not same side). Launch
it. At most one launch per AI turn per side.
Net effect: the AI keeps its budget of missiles in the air at all times, one
per launcher and at most one per target, nearest first (EASY: random).
AI bombers are launchers in the same list (a bomber sortie is also a
launch, but not counted toward budget).
**Frame-rate dependence (flag):** AI turns run once per rendered frame,
multiplied by speed (carrying fractions). At 60 fps it can launch up to 60 x
speed missiles per second, so in practice it fills its budget almost
instantly and refills one frame after a missile lands. UNVERIFIED how it
behaved at other frame rates in the original. Recommended rebuild rule: up to
60 AI turns per battle-second (so time-based, not frame-based). Decision in 11.
The AI does not react to anything else: no defense, no retargeting by threat,
no saving of missiles, no use of alliance info.

## 6. Winning and losing

- A side is **defeated** the first time its population is 0 OR its
  remainingWeapons is 0 (checked every frame before advancing). The battle
  ends when either side is defeated (also if both at once). Note weapons are
  subtracted when missiles land, so a side with everything already fired and
  in the air is not yet defeated until its last warhead lands.
- If the human is defeated: Game Over screen shows "Defated" (original
  spelling) and Continue replays the same Escalation level with the same allies.
  Otherwise the human won: Game Over shows the victory result and Continue
  goes to Escalation + 1 (see 06).
- "Win by destroying all enemy cities" and "lose by running out of weapons"
  are both in the rules above; there is no draw handling beyond both flags
  being true at once (then the human counts as defeated).
- No time limit; no score formula beyond the Game Over rows in 01.

## 7. Quit and resume

Leaving a battle (Quit) or the app being closed writes the autosave only at
the points listed in 07; the battle itself (units in flight, positions, ammo)
is NOT saved. UNVERIFIED whether resume mid-battle exists; as built, a saved
game reloads at the Prep screen of the stored Escalation level (07).
