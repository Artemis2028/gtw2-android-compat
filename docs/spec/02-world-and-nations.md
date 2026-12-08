# 02. World, sides and regions

Where numbers come from: the shipped region/side tables (read directly), the
map data extents (measured by projecting the shipped outlines), and the unit
tests that pin Taiwan/Japan/dateline behavior. "Measured" = produced by running
the reference build's setup code (see 04 for the measurement table).

## 1. Map space

- World canvas is 2880 x 1920 map units. x runs west to east and **wraps**:
  the left and right edges are the same meridian (the date line). z runs
  top to bottom.
- Projection of the reference data: x = 1440.5 + 8.069 * longitude(deg);
  z = 963.7 - 10.854 * latitude(deg). So x = 1440.5 is the prime meridian and
  z = 963.7 is the equator. (Equirectangular with a different vertical scale.)
- Distances between units are straight-line in map units, taken the short way
  around the wrap (if the straight difference is more than 1440 in x, add or
  subtract 2880 first).
- The battle view fits the outer bounds of all outlines plus 80 map units of
  padding on every side, keeping aspect ratio.

## 2. The six sides

There are six playable sides. Order used in pick screens:
USA, EUROPE, CHINA, AFRICA, RUSSIA, SOUTH AMERICA.
(The code's internal order is USA, RUSSIA, CHINA, EUROPE, AFRICA, SOUTH AMERICA;
it matters only for saves, see 07.) "RUSSIA" is the Soviet side in Cold War
terms; the label stays "RUSSIA" in the shipped game (DECISION: keep or rename,
see 11).

| Side | Home region(s) | Color (R,G,B 0-1) | Bomber model |
|---|---|---|---|
| USA | usa + alaska | 0.00, 0.52, 1.00 (blue) | USA bomber |
| RUSSIA | russia | 1.00, 0.37, 0.00 (orange) | Russia bomber |
| CHINA | china | 0.00, 1.00, 0.50 (green) | China bomber |
| EUROPE | europe | 0.65, 0.45, 1.00 (violet) | USA bomber |
| AFRICA | africa | 1.00, 0.85, 0.10 (yellow) | Russia bomber |
| SOUTH AMERICA | brazil + chile | 1.00, 0.30, 0.65 (pink) | China bomber |

Unowned or out-of-match regions are drawn gray (0.35, 0.38, 0.42). A region is
drawn in the color of whoever owns it in the current match (homes and chosen
allies). A home region whose side is not in the match stays gray (e.g. USA and
Alaska are gray in SOUTH AMERICA vs RUSSIA).

Setting: Europe is the Cold War NATO side (named cities below include Bonn, the
West German capital). The game is real-time.

## 3. Region list and stats

20 land regions plus one sea region ("submarine", only for placing subs).
Per region: S = silo slots, B = submarine slots, C = city slots. These feed the
arsenal budget (see 04).

| Region id | Shown as | S | B | C |
|---|---|---|---|---|
| usa | USA | 30 | 26 | 6 |
| russia | Russia | 30 | 26 | 6 |
| china | China | 30 | 26 | 6 |
| alaska | Alaska | 8 | 11 | 1 |
| canada | Canada | 30 | 37 | 5 |
| mexico | Mexico | 15 | 14 | 4 |
| greenland | Greenland | 0 | 27 | 0 |
| europe | Europe | 30 | 25 | 5 |
| easteurope | East Europe | 25 | 22 | 5 |
| brazil | Brazil | 20 | 24 | 5 |
| chile | Chile | 15 | 20 | 3 |
| sahara | Sahara | 20 | 24 | 3 |
| egypt | Egypt | 20 | 24 | 4 |
| africa | Africa | 30 | 40 | 3 |
| middleeast | Middle East | 10 | 13 | 3 |
| india | India | 30 | 29 | 5 |
| indonesia | Indonesia | 15 | 14 | 3 |
| australia | Australia | 15 | 24 | 3 |
| cuba | Cuba | 2 | 1 | 1 |
| pacific | Pacific | 15 | 14 | 3 |

Source: shipped table (direct read). Exception verified by measurement: when
EUROPE, AFRICA or SOUTH AMERICA is a player's **own primary home** (europe,
africa, brazil) it uses the superpower profile 30 / 26 / 6 instead of its row
(measured: EUROPE alone = 30/26/6 slots). Extra homes (alaska for USA, chile for
SOUTH AMERICA) and every allied region use their own row.

## 4. What each region covers (geography)

Derived by projecting the shipped outlines back to lat/lon. UNVERIFIED as
political definitions: the shipped outlines are hand-drawn and coarse. A
rebuild from public-domain country polygons must assign real countries to these
region ids; the owner should approve the table in 11.

| Region | Approx. coverage (outline extent) |
|---|---|
| usa | Contiguous US (lon -128..-66, lat 25..50) |
| alaska | Alaska (lon -167..-139, lat 54..70) |
| canada | Canada (+ Newfoundland) |
| mexico | Mexico, Central America, northern South America lobe (to lat -2) |
| greenland | Greenland (+ Iceland-sized area to its east is not included) |
| cuba | Cuba / Caribbean (outline spans lon -83..-64, lat 17..23) |
| brazil | Brazil (lon -73..-35, lat -33..5) |
| chile | Southern South America: Chile, Argentina and surroundings; has 4 small extra pieces (Tierra del Fuego, Falklands-sized, island) |
| europe | NATO Europe: Iberia, France, Italy and Benelux/Germany west, UK (outline lon -6..2 lat 49.5..58), Scandinavia (lon 5..31, lat 57..70), Greece/Turkey strip (lon 20..45 lat 36..42) |
| easteurope | Warsaw-pact-style East Europe: Poland/Baltic/Finland-latitude block (lon 11..31, lat 55..69), Balkans/Romania block (lon 9..29, lat 39..55). Quirk: a piece west of the UK (lon -10..-6, lat 51..55, i.e. Ireland) and a tiny Baltic island piece are also in this region |
| sahara | North/West Africa: Morocco to Nigeria band (lon -17..17, lat 2..37) |
| egypt | Libya/Egypt/Sudan/East Africa to the Horn (lon 10..52, lat -1..33) |
| africa | Central and southern Africa (lon 9..43, lat -34..5) + Madagascar (lon 43..51, lat -25..-12) |
| middleeast | Middle East (lon 34..63, lat 12..39) |
| russia | USSR/Russia (lon 20..179, lat 38..77) + a small Baltic (Estonia-area) piece + the Chukotka dateline piece |
| china | China + Mongolia (lon 74..134, lat 20..53) + Hainan (lon 108..110, lat 18..20) |
| india | The drawn outline is only the Sri Lanka-sized piece (lon 80..82, lat 5..9.5); unit-placement areas, however, cover a large block (34 cells). UNVERIFIED which real area it should stand for; probably the Indian subcontinent. |
| indonesia | Indonesia and New Guinea (4 pieces) |
| australia | Australia + Tasmania |
| pacific | Japan, Korea, Philippines, Taiwan (11 outline pieces) |

Special pieces called out by the owner (must be reproduced):
- **Taiwan is part of the Pacific region.** It is drawn like the Philippines
  pieces, is the Pacific outline covering lon ~120-122, lat ~22-25, and has
  exactly one deployment spot (lon 121.0, lat 23.7).
- **Japan's deployment spots are on land.** Pacific has exactly five
  deployment spots in total, all on Pacific land and none inside another
  region (lon/lat): (140.8, 44.4) Hokkaido; (139.7, 40.1) northern Honshu;
  (139.2, 36.9) central Honshu; (133.2, 34.9) western Honshu/Korea strait
  area; (121.0, 23.7) Taiwan. They were moved inland on request; each must be
  inside a Pacific outline and at least 40 map units from any other region's
  spot.
- **Chukotka dateline piece:** Russia has a small outline piece on the far
  east/west edge across the date line (lon -178..-168, lat 63..68, i.e. near
  the left edge of the map). It stays part of Russia and is drawn. In the
  choose-player silhouette it is dropped when it would shrink the fitted
  silhouette (scale cutoff below), but Alaska is kept for USA.

## 5. Deployment grid ("spots")

Each land region has rectangles marking where units may stand; each rectangle
yields a lattice of spots. Spots are what limit how many units of a region can
be placed. Spot counts per region (measured from the data):

canada 42, alaska 12, mexico 18, brazil 29, chile 23, greenland 27, cuba 2,
sahara 27, egypt 28, africa 43, middleeast 16, china 42, russia 117,
indonesia 17, australia 27, pacific 5, europe 17, easteurope 13, india 34,
usa 32, sea ("submarine") 759.

Spot lattice rule: for a rectangle of width w and height h with top-left at
(x, y): columns = floor((w - 32) / 48) + 1, rows = floor((h - 32) / 48) + 1
(never fewer than 1 each). Spot (i, j) is at (x + 48 * i, y + 48 * j). (The
shipped code produces x + i*32 + i*32/2 which is the same 48 step.) A rebuild
may author spots differently as long as counts per region are not smaller than
above (otherwise placement caps change, see 04) and every spot is on land (or,
for the sea region, in open sea).

## 6. Named cities (new sides only)

When EUROPE, AFRICA or SOUTH AMERICA is the side whose own primary home is the
region, its first cities are real named places (positions in map units; the
rest are placed on random spots). The cities are fixed points, and spots within
40 map units are removed so units don't overlap them.

- EUROPE (6): London, Paris, Madrid, Lisbon, Rome, Bonn.
- AFRICA (6): Kinshasa, Lubumbashi, Nairobi, Dar es Salaam, Johannesburg,
  Cape Town.
- SOUTH AMERICA (6): Sao Paulo, Buenos Aires, Santiago, Lima, Manaus, Brasilia.
  (Bogota and Caracas were deliberately left out: they are in Mexico's
  northern-SA lobe and could be drawn on another side's land.)
- USA, RUSSIA and CHINA have no named cities: all their cities are on random
  spots. UNVERIFIED whether the original game names any city (no names are
  shown on screen in the shipped build).

Lat/lon of the named cities: London 51.507,-0.128; Paris 48.857,2.352;
Madrid 40.417,-3.704; Lisbon 38.722,-9.139; Rome 41.903,12.496; Bonn
50.737,7.098; Kinshasa -4.441,15.266; Lubumbashi -11.665,27.479; Nairobi
-1.286,36.817; Dar es Salaam -6.792,39.208; Johannesburg -26.204,28.047; Cape
Town -33.925,18.424; Sao Paulo -23.551,-46.633; Buenos Aires -34.603,-58.382;
Santiago -33.449,-70.669; Lima -12.046,-77.043; Manaus -3.119,-60.022;
Brasilia -15.794,-47.882. Map position uses the projection in 1.

## 7. Choose-player silhouettes

A 3 x 2 grid (cells = pick order). Each cell shows that side's home outlines
scaled uniformly to fit its cell with 22 UI units of padding. If keeping every
extra home piece would shrink the scale below 50% of the scale of the largest
piece alone, the extra piece is dropped (this drops the Chukotka piece for
RUSSIA but keeps Alaska for USA).
