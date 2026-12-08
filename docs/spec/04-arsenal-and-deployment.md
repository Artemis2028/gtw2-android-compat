# 04. Arsenal, points and deployment

Each round, before the battle, every side's units are generated from an
"arsenal sheet". The human may edit theirs (Arsenal screen, see 01); if they do
not, it is generated automatically. The AI side is always generated.

## 1. The sheet

- Region counters: city slots (C), silo slots (S), submarine slots (B), summed
  over all regions the side owns this round (homes + allies), from the table
  in 02.
- **Budget** `maxPoints = 5 * (S + B)` MT (silos and subs; city slots do not
  count toward it).
- Four rows (city, silo, bomber, submarine), each holding MT totals by warhead
  size (m5, m10, m15). A row's unit count = m5/5 + m10/10 + m15/15.
- Starting contents: the city row starts with `5 * C` MT in m5 (every city
  slot is a 5 MT city); other rows start empty. `points` (spent) starts at 0.

## 2. Manual picker

- Spend: add a 5/10/15 MT unit to a row costs that many points. Allowed only
  while `points + mt <= maxPoints`. Submarine rows are limited to at most B
  units total; **silo and bomber slot limits are NOT enforced** (the shipped
  check can never fail), only the point total limits them. City row has no
  limit but the points total.
- Refund: removes a unit of that size from the row if there is one; city row
  cannot drop below C units (its free base).
- The picker offers 5 MT or 10 MT buttons per row; the yield editor screen
  (01) shows the totals. A row's MT in the "city" row grows population: extra
  city MT does not create new cities, it makes existing cities larger (see 3).
- Start is allowed if the sheet is empty (points = 0: auto-deploy), or it has
  at least one city MT and at least one weapon MT.

## 3. Deployment (what actually appears on the map)

1. **Cities.** Number of cities = C. Each starts at 5 MT. Remaining city MT
   (`row total - 5*C`) is handed out in 5 MT steps to randomly chosen cities
   (a leftover smaller than 5 still gives a full 5 step). Cities are placed
   region by region in the order the side owns them (home first, then allies
   in pick order); each region gets as many cities as its own city slots, on
   random spots of that region. The first cities of a new side's own primary
   home go to the named city positions (02, section 6) in list order, and any
   spot within 40 units of a named city is removed from that region's spots.
2. **Silos.** For each warhead size in order 5, 10, 15: rounds = row MT / size.
   For each round, place one silo of that size on the next free spot of
   **each owned region that still has free spots** (round-robin). Hence the
   number of silos actually placed = rounds x (number of owned regions with
   spots left), usually more than the sheet's count when allies are owned.
   (Reproduced behavior; flagged in 11 as a likely original quirk.) Regions
   run out of spots: placement just stops for that region.
3. **Bombers.** Same round-robin rule as silos on spots left after silos.
4. **Submarines.** For each size: count = row MT / size; place one per round
   on the next free **sea** spot from a shuffled list shared by both sides.
   Not multiplied by region count.
5. Each launcher is created with 10 missiles (bombers 1). The side's
   `remainingWeapons` = sum over launchers of (yield x missiles; bombers:
   yield x 1). The side's population = sum of its cities.
6. A side's units are drawn in its color. Own submarines are visible, enemy
   ones are not (03).

## 4. Auto-deploy formula (used for the AI always, for the human when the
   sheet is empty at Start)

Let `leftover = maxPoints - 5*C`. The split ratio is always 2 : 4 : 4
(cities : silos+bombers : subs); there is only one ratio in the data.

- `cities = (2*leftover)/10 + 5*C` (integer division) added to the city row
  (as 5 MT units). Note: the city row already holds 5*C, so base city MT is
  counted twice: UNVERIFIED whether intended; reproduced in the measurements
  below.
- `mid = min( (4*leftover)/10 , 5*S - cities )`; bombers = mid/10 (5 MT units);
  silos = mid - bombers.
- Silo MT is split 2 : 4 : 4 across 5/10/15 MT: m5 = 2*silos/10, m10 =
  4*silos/10, m15 = 4*silos/10, remainder r = silos - sum; if r = 5 add it to
  m10, if r = 10 add to m5, otherwise add to m15. (All in integer division.)
- Sub share = `(4*leftover)/10`, plus whatever points remain unspent
  (`leftover - cities - silos - bombers - subshare`): all as 5 MT subs.
- If any of these values is not a multiple of the unit size the later
  `row/size` division truncates it.

Worked example, Russia alone: C=6, S=30, B=26, maxPoints=280, leftover=250,
cities = (2*250)/10 + 30 = 80. mid = min(100, 150
- 80 = 70) = 70. bombers 7, silos 63 -> m5 12, m10 25, m15 26 (rem 1 -> m15).
Subs = 100 + (250 - 80 - 63 - 7 - 100 = 0) = 100 MT = 20 subs. City row =
30 + 80 = 110 MT over 6 cities.

## 5. Measured results (reference build, run by the spec author)

Run: scripted setup of each side vs USA and RUSSIA, DEFCON 0 and 3, all three
difficulties, human arsenal untouched (so auto-deployed). Source: a throwaway
test in the reference build (not part of the product), output file
`measure.txt`. d0 results are deterministic apart from random spot choice.
Allied sets at DEFCON 3 are random; use them only to check formulas.

| Side (no allies, DEFCON 0) | C / S / B | maxPoints | cities | population | remainingWeapons | bombers (5MT) | silos 5 / 10 / 15 MT | subs |
|---|---|---|---|---|---|---|---|---|
| RUSSIA, CHINA, EUROPE, AFRICA (30/26/6 profile) | 6 / 30 / 26 | 280 | 6 | 110 | 1455 | 1 | 2 / 2 / 1 | 20 |
| USA (usa+alaska) | 7 / 38 / 37 | 375 | 7 | 140 | 3010 | 2 | 6 / 6 / 4 | 30 |
| SOUTH AMERICA (brazil+chile) | 9 / 45 / 46 | 455 | 9 | 175 | 3360 | 2 | 6 / 6 / 4 | 37 |

(USA 2 regions double the silo and bomber counts by the round-robin rule: the
sheet says 3/3/2 silos and 1 bomber; two regions give 6/6/4 and 2.)

Launch budgets (max missiles in the air): human EASY 8, NORMAL 6, HARD 5; AI
always 4 (no difficulty effect); +2 for each owned region that is not a home.
Measured at DEFCON 3 (3 allies): human NORMAL 6+6 = 12; AI 4+6 = 10.

DEFCON 3 sample (NORMAL, random allies): USA + sahara, middleeast, cuba:
C14 S70 B75, maxPoints 725, pop 275, remaining 7620; RUSSIA + indonesia,
europe, india: C19 S105 B94, maxPoints 995, pop 370, remaining 10000.
