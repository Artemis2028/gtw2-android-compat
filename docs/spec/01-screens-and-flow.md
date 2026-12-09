# 01. Screens and flow

Source of truth for this section: reading the shipped behavior of port-22
(screen by screen) plus the on-screen text. Layout numbers are in UI units on a
1920 x 1080 canvas that is stretched to the real screen (non-uniform stretch,
no letterboxing) unless stated.

Common to every screen
- Black background (the Arsenal picker uses a very dark navy, about 5% blue).
- Terminal-style bitmap look: white text, buttons are dark teal-navy
  rectangles (about RGB 17,36,46) with a lighter teal when pressed/hovered.
  Exact colors are cosmetic, not behavior.
- Every button press plays the short "select" click (see 09-assets).
- Android BACK key: on the Game Over screen it goes to the Menu; in Battle it
  pauses first and a second BACK quits to the Menu; on the Unlock screen it
  acts like its Back button; on other screens it does nothing special (the OS
  default applies, which may close the app).
- Screens never show an ad except where 08-monetization says so.

## 1. Screen graph

```
Menu --New game--> Slots(new) --pick slot--> Choose player --pick--> Choose opponent --pick--> Prep
Menu --Continue--> Slots(continue) --pick used slot--> Prep
Menu --Settings--> Settings --Back--> Menu
Menu --Help--> (does nothing; see below)
Prep --Start--> Battle --(a side is defeated)--> Game Over --continue--> Prep
Prep --Arsenal--> Arsenal picker --card--> Yield editor --"<"--> Arsenal picker --"<"--> Prep
Prep --Alliances--> Alliance map --"<"--> Prep
Prep --Back--> Menu
Battle --Pause--> Pause overlay --Resume--> Battle ; --Quit to menu--> Menu
Any locked item (free tier) --tap--> Unlock screen --Back/Continue--> the screen that sent you
```

## 2. Menu

- Title "Global Nuclear War" (large). Under it a 2x2 grid of large buttons
  (each 620 x 200): New game, Continue game, Settings, Help.
- If the debug "AI off" switch is on, a yellow "AI OFF" note appears under the
  grid (debug only, see 10-godot-plan-and-parity).
- New game -> Slots screen in "new game" mode.
- Continue game -> Slots screen in "continue" mode.
- Settings -> Settings screen.
- Help -> currently does nothing (the original game had a five-page
  tutorial; its text exists as an asset but is not wired up). DECISION NEEDED
  (see 11-decisions-and-unverified): build a Help screen or drop the button.
- Free-tier banner ad strip at the bottom (see 08).

## 3. Settings

Title "Settings". Four stacked buttons (720 x 110), each toggles/cycles when
tapped and its caption shows the new value:
1. Sound: "Sound on" / "Sound off". Toggles sound effects globally.
2. Volume: "Volume: 100%" -> 25% -> 50% -> 75% -> 100% (cycle order starts
   100 then goes to 25).
3. Default battle speed: "Speed: 1x". Cycle order 0.25x -> 0.5x -> 1x -> 2x ->
   4x -> back to 0.25x. This is the speed every battle starts at.
4. Difficulty: "Level: EASY" -> NORMAL -> HARD -> EASY. (This is the global
   default offered for new games; the level of a game in progress is stored in
   its save and set on the Slots screen when starting a new game.)
Below them one row of up to three smaller buttons (500 x 110 each):
- "Unlock full game" (only for free players) -> Unlock screen.
- "Restore purchase" -> asks the store for existing purchases; the result text
  appears in a line under the buttons.
- "Privacy options" (only when the consent platform says it is required, and
  never for full-game owners) -> reopens the consent form.
Then "Back" (420 x 110) -> Menu. Each change is saved immediately
(see 07-saves-and-settings).

## 4. Slots screen

Shared layout: a title, a column of slot buttons (1400 x 90), a Back button
(420 x 110) -> Menu, and a status line for errors.

New game mode
- Title "New game: choose a save slot".
- "Difficulty: <LEVEL>" label with a "Cycle difficulty" button (520 x 80)
  that cycles EASY -> NORMAL -> HARD -> EASY. The initial value is the global
  difficulty from Settings.
- Hint line: "A used slot is overwritten when the first ESCALATION starts."
- Four buttons, one per slot 1..4. Caption is the slot description (below).
- Tapping a slot: remembers it as the current slot, stores the chosen
  difficulty as the global difficulty and as the difficulty of the game in
  progress, then goes to Choose player. Nothing is written to the slot yet.

Continue mode
- Title "Continue game". If no slot (including the autosave) holds a game,
  the line "No saved games" is shown.
- One button per slot that holds a game: Autosave first, then slots 1..4.
  Empty slots are not listed.
- Tapping loads that game: restores both sides, Escalation number and difficulty,
  and goes to Prep. Loading failure shows "Load failed: <reason>" in the
  status line.
- A save that needs the full game (free tier) is listed with the suffix
  "  [FULL GAME]" and opens the Unlock screen instead (see 08).

Slot description text
- Empty: "Slot 2: empty".
- Used: "Slot 2: USA vs RUSSIA  ESCALATION 3  HARD  2026-10-17 14:05" i.e. slot
  name ("Autosave" or "Slot N"), the two side names (underscores shown as
  spaces), two spaces, "ESCALATION <n>", two spaces, the difficulty, two spaces,
  save time as year-month-day hour:minute (24h, local time).
- A save without a time stamp (written by the original game) ends with
  "(older save)" instead of a time and uses the global difficulty.

## 5. Choose player / Choose opponent

- Title "CHOOSE PLAYER" or "CHOOSE YOUR OPPONENT".
- Top part: six outline silhouettes of the six sides' home territories in a
  3 x 2 grid, each scaled and centered in its cell, drawn in that side's color.
- Bottom part: six name buttons (620 x 140) in the same grid order:
  row 1: USA, EUROPE, CHINA; row 2: AFRICA, RUSSIA, SOUTH AMERICA.
  The label is the side name in capitals, tinted in the side's color.
- On the opponent screen the already chosen player side has no button (an
  empty gap) and its silhouette is drawn gray.
- Picking on the player screen creates a new game with that side (Escalation 0)
  and opens the opponent screen. Picking the opponent adds the second side and
  opens Prep. The player's side can never be picked as opponent.
- "Back" (280 x 90): from opponent -> player screen; from player -> Menu.
- Free tier: only USA and RUSSIA are pickable (both screens, either role);
  the other four buttons are visible but dimmed to 40% brightness and carry a
  small yellow "FULL GAME" tag in their top-right corner; tapping one opens
  the Unlock screen (its Back returns to the same pick screen). Their
  silhouettes are also dimmed to 40%.

## 6. Prep screen (before every Escalation round)

- Title "<PLAYER> VS <OPPONENT>" in capitals (e.g. "USA VS RUSSIA").
- Big button "Start" / second line "ESCALATION <n>" (520 x 180).
- Two buttons (420 x 160): "Arsenal" and "Alliances". In the free tier the
  second reads "Alliances" / "(full game)" and opens the Unlock screen.
- A hint paragraph (wrapped, 1400 wide). Lines, in this order, when they apply:
  - "Nuclear arsenal is not defined. It'll be deployed automatically." (no
    points spent yet)
  - "Nuclear arsenal is defined but your population is 0. Add at least one city"
  - "At least one city is added but there're no silos. Add at least on silo/bomber/submarine"
    (original wording, typo "on" kept)
  - "There're points avaiable for nuclear arsenal or cities." (some but not
    all points spent; "avaiable" is an original typo, see 11-decisions-and-unverified)
  - "You can choose new alliance." (alliances open and not free tier)
  - "You cannot start a new ESCALATION." (the arsenal is invalid, see 04)
- "Back" (280 x 110) -> Menu (nothing is saved by Back).
- Start: if the arsenal is invalid the hint refreshes and nothing happens.
  Otherwise the game is saved (current slot plus autosave), the round is set
  up (see 05) and Battle opens. If setup fails an error line "Deploy failed:
  ..." replaces the hint.

## 7. Arsenal picker and yield editor

Arsenal picker: four cards (520 x 340) in a 2x2 grid: Population, ICBM silos,
Bombers, Submarines. Each card shows its title, the unit's outline icon in the
player's color, and a caption:
- Population: "Slots avaiable: <cities>/<city slots>" where cities is the
  number of city units currently planned and the denominator the free
  population slots from owned regions.
- ICBM silos and Bombers (both show the same numbers): "Slots avaiable:
  <silos + bombers planned>/<silo slots>".
- Submarines: "Slots avaiable: <subs planned>/<sub slots>".
A "<" button (150 x 120, bottom-left) returns to Prep. Tapping a card opens
the yield editor for that kind.

Yield editor (see 04 for the exact spend/refund rules)
- Title: Population / "Intercontinental ballistic missiles" / "Strategic
  nuclear bombers" / "Tactical nuclear submarines".
- Icon, then "Points: <spent>/<max>" and a slots line (same numbers as the
  card).
- One row for 5 (cities: "5mln x", weapons "5MT x") with "+" and "-" buttons
  and the current total ("<n> mln" or "<n> MT"). Silos additionally have rows
  for 10 and 15 MT. Bombers, submarines and cities have only the 5 row.
- "<" returns to the picker.

## 8. Alliance map

- Full-world outline map, each region tinted with its owner's color (gray when
  unowned). Header: "<" (to Prep) and a title: "CHOOSE ALLIANCE" when a pick
  is available, else "ALLIANCES MAP" with the note "(No alliances avaiable at
  this escalation level)".
- Candidate regions show a marker. Tapping within 50 map units of a marker
  picks that region as an ally: the region becomes yours, markers refresh, and
  the click plays. Rules for who is offered and how many picks: 06-alliances.
- Free tier: this screen is unreachable (the Prep button opens Unlock).

## 9. Battle

Full spec in 05-battle. Screen elements:
- Map filling the screen (fit, with 80 map units of padding), regions drawn as
  outlines in the owner's color, units drawn as small outline icons.
- Top bar: Speed button (left) "Speed 1x" etc. (yellow text), a centered status
  line, and a Pause button (right).
- Status line text (verbatim format): "<YOU> pop <n> wpn <n>   vs   <THEM> pop
  <n> wpn <n>   [<in-flight>/<budget>]" followed by "  START IN <s.s>s" while
  the opening countdown runs and "  GAME OVER" when finished.
- Bottom ticker: shows the oldest of up to 5 recent messages (e.g. "CITY
  DESTROYED", "SILO DESTROYED", "Cannot fire at that target").
- Pause overlay (replaces the HUD): "PAUSED", Resume (480 x 130), the Speed
  button (480 x 130), "Quit to menu" (480 x 130).
- No ads during Battle, ever.

## 10. Game Over

- Title "ESCALATION <n>", the line "Losses:", then for each side (player first):
  - side name, and in yellow the word "Defated" (original typo, kept) when that
    side is defeated;
  - rows: Launches "<a>/<b>", Casualties "<n> mln", Cities "<n>" (destroyed),
    Silos "<n> MT", Submarines "<n> MT", Bombers "<n> MT" (megatons lost).
- Continue button: ">" when the player is not defeated, "<" when defeated
  (150 x 120). Both do the same thing: advance (Escalation +1 only if the player
  was not defeated), reset both sides, save, open Prep.
- Free tier: next to continue a yellow "Unlock the full war" button (640 x 120)
  opens the Unlock screen; its Back returns to this results screen.
- After continue (free tier only, when the cap allows) an interstitial ad may
  play over the next screen. See 08.
- Android BACK -> Menu.

## 11. Unlock screen

- Title "Unlock the full war". Three yellow bullet lines: "+ Every nation, as
  player and as opponent", "+ Alliances for you and for the enemy", "+ No ads".
- Line "One-time purchase. Restore it any time from Settings."
- Big button (900 x 130): "Unlock full game - <price>" (price from the store,
  or just "Unlock full game" when unknown). After purchase it reads "Full game
  unlocked" and is disabled, and the Back button reads "Continue".
- Row: "Restore purchase" (520 x 110) and "Back" (420 x 110).
- A status line shows store messages (see 08).
- No ads on this screen.
