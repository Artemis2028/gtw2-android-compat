# 11. Decisions for the owner, quirks, and UNVERIFIED items

## A. Decisions needed (D#)

- **D1 Kept typos.** Original text: "avaiable" (three places on Prep/Arsenal
  hints) and "Defated" (Game Over). Keep for authenticity, or fix to
  "available" / "Defeated"? (Spec text keeps them until you decide.)
- **D2 Help screen.** The Help button does nothing in the shipped build and
  the five tutorial pages are unused. Build a real Help (text must be
  rewritten in our words, 09 section 3) or drop the button?
- **D3 Interceptors / DEFCON stages.** The game has NO interceptors,
  interception odds, ranges, or DEFCON stages (06, 03). Add them as new
  features, or keep the rules as built? Spec assumes "keep".
- **D4 Reproduce or fix the quirks** (spec reproduces them for parity):
  1. Silo and bomber slot limits are not enforced when spending points (04).
  2. Auto-deploy counts base city MT twice, so population is larger than the
     points suggest (04 section 4, measured: Russia alone = 110, not 80).
  3. Silos and bombers placed = rounds x owned regions with spots, so allies
     multiply them (04 section 3).
  4. Casualty tally adds the full warhead even if the city had less left (05).
  5. Missiles dropped when their launcher dies are never subtracted from the
     owner's remaining weapons (05).
  6. Either side's defeat ends the match; both can be defeated at once and
     then the human loses (05).
  7. Game Over "Launches" shows missiles still in the air at the end
     (normally 0/budget), not launches made (01).
  8. Ireland is in the East Europe region; the India outline is Sri Lanka
     only (02).
  9. Dev-only "World map" screen exists but is unreachable (01) - drop it.
- **D5 AI cadence.** Make AI launches time-based (recommended: up to 60 turns
  per battle second, scaled by speed) instead of per rendered frame (05).
- **D6 Region -> country table** for the Natural Earth map (09): approve which
  countries belong to each of the 20 regions (starting point: 02 section 4);
  decide India, Ireland, Cuba/Caribbean and Greenland.
- **D7 Sounds.** Approve every new sound before it goes in; confirm the
  provenance/licence of the five sounds currently shipped (09). Until
  confirmed, treat them as replaceable.
- **D8 Save compatibility.** Should the Godot app read old Android saves
  (07 describes the keys), and should it ship as an update to the existing
  store listing (same application id) or as a new app?
- **D9 Naming.** "RUSSIA" vs "USSR/Soviet" given the Cold War setting; the
  six side names; whether Europe's named cities and "Bonn" stay.
- **D10 Bomber speed** 10 units/s is our port's choice (original value
  unknown, 05/03); keep?
- **D11 Mid-battle save.** None exists; add or not.
- **D12 Desktop monetization.** Ads/IAP on desktop, or paid premium app?
- **D13 iOS price/product id** and whether StoreKit uses the same `full_game`
  product id and price tier.
- **D14 Clean-room process.** The implementer builds from `docs/spec/` only
  and never opens the old source, decompiled tree or world.svg. Decide who
  implements and whether to run a short written attestation.

## B. UNVERIFIED items (U#)

- U1 (02) India region: drawn outline is a Sri Lanka-sized piece while 34
  unit spots exist; real intended area unknown.
- U2 (02) The geographic descriptions of every region come from hand-drawn
  outlines; they are not political definitions.
- U3 (02) Whether the original game named any USA/Russia/China cities (none
  are named in the port).
- U4 (03) Original bomber speed (port sets 10 units/s).
- U5 (05) Original AI cadence at other frame rates.
- U6 (06) Whether a maximum DEFCON exists (none in the rules found).
- U7 (04) Whether the double-counted city MT and the region-multiplied
  silo/bomber placement were intended by the original.
- U8 (07) Base loudness of the select click (assumed same as button, 0.45).
- U9 (07) Whether overwriting a used slot should ask for confirmation (the
  build does not).
- U10 (08) Store price of `full_game`; consistency of the store data-safety
  answers with the real SDK behavior.
- U11 (09) Provenance/licence of world.svg's source data and of the five
  sound files.
- U12 (09) Per-string authorship of strings other than the typo'd lines and
  the tutorial.
- U13 (05) Resume mid-battle: not present, original behavior unknown.
- U14 (06) Exact DEFCON/ally edge behavior for the AI when it already owns
  more regions than DEFCON (it simply gets none).

Count: see the `grep -c UNVERIFIED` totals in the final report; this list is
authoritative for the numbered items (14).

## C. How numbers were obtained

Direct read of rules and data tables; arithmetic cross-checked by running the
reference build's setup code for every side, both opponents, DEFCON 0 and 3
and all difficulties (`measure-reference-build.txt`, 120 lines). The battle
simulation itself (a full game) was not run; battle formulas are from
reading and unit-test intent.
