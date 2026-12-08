# 09. Asset inventory and replacement plan

Legend: ORIGINAL = authored by the original developers; must be replaced (or
re-licensed) for a clean rewrite. OURS = created in our port work. THIRD-PARTY
= open licence, may stay with attribution. UNVERIFIED = provenance not
established. Sizes are of the reference files.

## 1. Inventory

| Asset | Role | Status | Plan |
|---|---|---|---|
| world.svg (365 KB; 73 outline paths, 165 rectangles: region outlines, unit-spot rectangles, label rectangles) | World map, region membership, unit spots | ORIGINAL (authored in a vector editor by the original developers). Whether the outlines were traced from public data: UNVERIFIED | **Replace.** Build outlines from Natural Earth (public domain) country polygons, grouped into the 20 regions of 02 (owner approves the table in 11). Author new unit spots (counts in 02 section 5 are minimums). Use the projection in 02 section 1 so named-city coordinates stay valid. |
| objects.svg (5.9 KB; glyph outlines: city triangle, silo (3-silo glyph), 3 bomber silhouettes (USA, Russia, China), submarine) | Unit icons | ORIGINAL | **Replace** with new glyphs drawn by us: same six kinds, outline style, drawn in the owner's side color. |
| test.svg (2.6 KB) and 8 shader programs (background, blur, border, mapobject, pointer, rocketobject, test) | Original renderer, not used by the port at runtime | ORIGINAL | Do not carry over. The rebuild's look (dark terminal-style map, white impact discs, glowing outlines) is specified in 01/03; write fresh shaders if wanted. |
| fonts/VT323-Regular.ttf (153 KB) + VT323-OFL.txt | The only font drawn in the port (all UI text) | THIRD-PARTY, SIL Open Font License 1.1 (licence text shipped) | **Keep.** Ship the OFL text and credit in About/store listing. |
| fonts/Michroma.ttf (65 KB) | Used only by the original build; not used by the port | ORIGINAL choice (third-party font, licence UNVERIFIED in repo) | Drop. |
| sounds/impact.ogg (23 KB) | Missile impact | ORIGINAL | **Replace** (new sound, needs owner approval before use) |
| sounds/button.ogg (6.7 KB) | Original click, no longer played | ORIGINAL | Drop |
| sounds/select.ogg (5 KB) | Button/selection click | OURS (an approved candidate "mouse_v5b" added in port milestone 12). Provenance of the audio itself (synth/generation tool and its licence): UNVERIFIED | Confirm provenance with owner; otherwise replace. |
| sounds/launch_silo.ogg (17 KB), launch_sub.ogg (18 KB) | Launch cues | OURS (approved candidates, port M12). Provenance UNVERIFIED as above | Same |
| sounds/launch_bomber.ogg (38 KB) | Bomber launch cue ("bomber_drone", port M15) | OURS; provenance UNVERIFIED | Same |
| Launcher icon (port-20: text GLOBAL / NUCLEAR / WAR, 4 densities) | App icon | OURS | Keep design; re-export at store sizes (1024 px iOS, 512 px Play, adaptive foreground) |
| Original launcher icon (src tree) | Old icon | ORIGINAL | Drop |
| tutorial.properties (5 pages) | Help text | ORIGINAL text (with typos "Lanuch", "destory", "ballisctic", "populatinos", "anihilates", "avaiable"-style) | Not shown in the port (Help does nothing). If Help is built, **rewrite the text in our words** (list of facts in section 3). |
| libGDX default bitmap font (arial-15) | Fallback only | THIRD-PARTY, engine | Not needed in Godot |

## 2. Replacement map outlines (Natural Earth plan)

- Source: Natural Earth admin-0 countries, 1:50m or 1:110m (public domain, no
  attribution needed; credit is still polite). Dissolve countries into the 20
  region ids; draw coastlines + region borders. Keep the dateline handling:
  Russia's Chukotka piece must wrap (appear at the left edge) and the map
  repeats horizontally.
- The region -> country table is a **decision** (11, D6). The reference
  regions are hand-drawn blobs; do not copy their shapes.
- Taiwan must belong to Pacific, Japan spots must be on land, Cold War Europe:
  NATO countries in `europe`, Warsaw-pact style countries in `easteurope`,
  per 02.
- Per-region spot minimum counts: 02 section 5.

## 3. Text strings

Every on-screen string is listed in 01 (labels, hint lines, status line
formats, messages) and in 05 (ticker) and 08 (Unlock). Strings written by the
original developers (typos kept in the port): the Prep hints that contain
"avaiable" (`There're points avaiable for nuclear arsenal or cities.`,
`Slots avaiable: n/m`, `(No alliances avaiable at DEFCON 0)`-style note) and
"Defated" on Game Over. All other strings in 01 were written in our port
work (OURS) except possibly the nation names and DEFCON wording (UNVERIFIED
per-string provenance). Kept-typo decision: 11 D1.

Help-text facts to re-express in new words if Help is built: win a DEFCON by
destroying all enemy cities; city shown as a triangle; select your silo then
a target; silos fire 5/10/15 MT, small = fast, big = slow; cities are 5 MT or
more and each 5 MT removes 5 mln; subs are hidden until their first launch
and only then can be attacked, 5 MT only; bombers cannot be attacked, are slow
and carry 5 MT; after each DEFCON you may join one more alliance and each
alliance adds weapons.

## 4. Sounds the rebuild needs (list only, nothing added yet)

Required: (1) UI click/select, (2) silo launch, (3) submarine launch,
(4) bomber launch, (5) impact. Optional: (6) opening countdown tick/beep,
(7) win sting, (8) loss sting, (9) city destroyed, (10) pause/resume.
Rules to keep: every sound honors Sound on/off and Volume% (07); launch cues
are throttled to one per 150 ms of real time; the impact cue plays once per
resolved strike. **New audio files are added only after the owner approves
each one.**

## 5. Other branding

App name "Global Nuclear War" (formerly GTW II). Developer: Apollo
Developments LLC. Store listings, privacy policy text and screenshots are
outside this spec.
