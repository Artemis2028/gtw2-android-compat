# 06. Escalation and alliances

## 1. What Escalation is
Owner decision D14 (Dec 9, 2026): players see this counter as **Escalation**, not DEFCON, because real DEFCON only runs 5 to 1. The rules below are unchanged. The internal name and the save key stay `defcon`.

Escalation is a round counter that starts at 0 and goes up by 1 every time the
human **wins** a battle (never down; a loss repeats the same number). The Prep
Start button reads "ESCALATION n". It has **no stages, named levels, timers or
triggers** and no effect other than: (a) how many alliance picks are open and
how many allies the AI gets (both equal n), (b) at n >= 9 the other
superpowers become available as allies. No maximum is enforced (UNVERIFIED
whether the original ever stopped at some value; none found).
The brief's "DEFCON stages/triggers" do not exist in the game; if the owner
wants real DEFCON stages that is a new feature (11).

## 2. Who can be an ally

Pools (regions that can ever be picked), by the human's side:
- USA / RUSSIA / CHINA: every non-superpower region (17): alaska, canada,
  mexico, greenland, europe, easteurope, brazil, chile, sahara, egypt,
  africa, middleeast, india, indonesia, australia, cuba, pacific. From DEFCON
  >= 9 also the two other superpower homes (USA: china, russia; RUSSIA: china,
  usa; CHINA: usa, russia).
- EUROPE / AFRICA / SOUTH AMERICA: the same 17 minus the side's own home
  region(s) (EUROPE: europe; AFRICA: africa; SOUTH AMERICA: brazil, chile).
  From DEFCON >= 9: all three superpower homes (usa, russia, china).
Never pickable: a region already owned by either side, and the opponent's home
regions.

## 3. Human picks

- Open picks: the human may own at most DEFCON allied regions in total.
  Counting: owned regions minus the extra homes (alaska for USA, chile for
  SOUTH AMERICA), minus 1 for the primary home = allies picked. Pick allowed
  while allies picked < DEFCON. Allies persist across rounds (not lost on a
  defeat or victory) and accumulate: DEFCON 3 -> up to 3 allies in total.
- Alliance screen (01) shows a marker on each region still pickable; tapping
  adds that region as an ally (marker placed at the visual middle of the
  region's largest landmass). The sheet is rebuilt with the added region's
  slots (04).
- The human's arsenal edits are reset every round: the sheet is rebuilt from
  the owned regions at the start of each round and is auto-generated if
  untouched.

## 4. AI allies

At the start of every round the AI side fills its alliance slots up to
DEFCON allies: it takes pool regions in random order (not already owned by
anyone) until it owns DEFCON allies (measured: DEFCON 3 gives exactly 3
allies; DEFCON 0 gives none). It never takes the human's allies, nor the
human's home regions. Which regions it picks is random each time it needs
more; it keeps previous allies.

Effects of allies: each ally adds its region's slots to the sheet (more cities,
silos, subs, so more weapons and population), +2 to the launch budget, and its
spots for placing units (04).

Free tier: no alliances at all for either side (08).
