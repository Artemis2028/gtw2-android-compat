# 03. Units and weapons

All numbers in this file were read from the reference build's rules (direct
read) unless flagged. Population and warhead size share one unit: **MT**
("megatons" for warheads, "mln" of people for cities). One MT of warhead
destroys one mln of population.

## 1. Unit kinds

| Unit | Warhead sizes | Shots | Position | Can be attacked? |
|---|---|---|---|---|
| City | none | none | land spot (or named fixed point) | yes |
| Silo (launcher on land) | 5, 10 or 15 MT (one size per silo) | 10 missiles | land spot | yes |
| Submarine | 5 MT in generated arsenals; the manual picker also offers 5 MT only (see 04) | 10 missiles | sea spot | only after it has fired once ("surfaced") |
| Bomber | 5 MT in generated arsenals (the data model also allows 10/15) | 1 sortie | land spot (shares the spots silos use) | **never** |

Not in the game (verified by reading all rules): interceptors, anti-missile
defence, interception odds, radar, missile range limits (every launcher can
reach every target on the wrapped map), fuel, accuracy rolls (every missile
that reaches its target hits), ally support units, upgrades or research. If
the owner wants any of these they are NEW features (see 11).

## 2. City

A city has a population in MT, always a multiple of 5 at start (at least 5).
A hit of Y MT removes min(Y, population) from the city and from its owner's
total population; population never goes below 0. At 0 the city is destroyed
(shows the ticker line "CITY DESTROYED"). A destroyed city ignores later hits
but the missile still counts as spent (see 05).

## 3. Silo

Starts with 10 missiles of one yield. Each launch uses one missile. A silo
with 0 missiles cannot be told to fire. A silo is destroyed by any hit (one
missile of any size destroys it, regardless of yield). Destroying a silo also
removes every missile of that silo that is currently still flying (they vanish,
no impact). Ticker line "SILO DESTROYED" (also used for submarines).

## 4. Submarine

Same as a silo (10 missiles) but placed on a **sea** spot and **hidden** from
the other side until it fires its first missile. While hidden: the opponent
cannot see it, cannot select it, and the AI cannot target it. Its owner
always sees it. After its first launch it stays visible for the rest of the
round. One hit destroys it.

## 5. Bomber

One sortie. When fired, the bomber itself flies in a straight line to the
target at **10 map units per second** (at 1x; a 1000-unit trip takes 100 s),
then strikes the target as a warhead of its yield (5 MT) and leaves the map.
It is visible while parked and while flying, and cannot be targeted at any
time. Bomber icon heading follows its direction of travel (nose points along
the path; north = up when parked). Flying path takes the short way around the
wrap. A bomber counts as "in flight" for nothing (it does NOT count against
the launch budget, see 05). Note: the original game's bomber speed is
UNVERIFIED here; the reference port deliberately slowed bombers to 10 units/s
so they stay slower than every missile class. Port decision, keep.

## 6. Missiles (silo and submarine)

- Flight time at 1x speed: `seconds = distance * (yield / 2) / 100`, where
  distance is the straight distance in map units (wrapped short way) and yield
  is 5, 10 or 15. Equivalent speed: 5 MT = 40 units/s, 10 MT = 20 units/s,
  15 MT = 13.33 units/s. Examples: 1000 units: 25 s / 50 s / 75 s. Minimum
  flight time 0.05 s.
- Bigger warhead = slower missile (the central trade-off of the game).
- Path (visual only; hit time is the formula above): an arc from launcher to
  target. Control point = (midpoint x, target z - |dx|/2) where dx is the
  wrapped horizontal difference; if that is negative use z = 10. The path is a
  cubic Bezier with both control points at that same point (so it rises to
  the north, "lobs" over). Position at progress t (0..1) = standard cubic
  Bezier. Missile drawn as a bright dot with a trail.
- Every missile that completes its flight resolves; none can be shot down.
- A missile aimed at a unit that was destroyed meanwhile still completes,
  creates a flash, and spends its warhead (see 05), but changes nothing.

## 7. Impact flash

Each resolved strike (including strikes on already-destroyed targets) spawns
a white disc at the target. Radius = 16 * 3 * (age / 5) map units with age
starting at 2 s and growing 1 s per battle second, removed at age 5 (so the
disc grows linearly from radius 19.2 to 48 over 3 battle seconds). Brightness
is white 0.935 at the centre falling to black at the rim; drawn opaque. Each
strike also plays the impact sound (see 09).

## 8. Selection and aiming (human)

Tap radius is 48 map units around a finger point (the nearest visible unit
within that radius is chosen). Tap own launcher = select it (ticker shows
"Selected <KIND> <yield> MT"). Tap another own launcher = switch selection.
Tap anything else with a launcher selected = attempt a launch at that unit:
- during the opening countdown: refused with "N sec to start";
- over budget: "Too many ICBMs in the air (n)";
- target not allowed (same side, a bomber, a hidden submarine, or no
  missiles): "Cannot fire at that target".
Selection clears after a bomber launches or when the launcher runs out of
missiles; otherwise it stays selected for rapid fire. Tapping empty ground
with nothing selected does nothing.
Silo, submarine and bomber each play their own launch sound (09).
