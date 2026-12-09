# 07. Saves and settings

Reference storage: a single key-value preference file named "GTWGame". All
keys below carry a prefix (shown as `<p>`). The rebuild is free to choose any
storage; only the **content** and the rules matter. See 11 for the
compatibility decision (whether players of the Android build must keep saves).

## 1. Global settings (prefix `v1_`)

| Key | Meaning | Values | Default |
|---|---|---|---|
| sound | Sound on/off | true/false | true |
| volume | Volume percent | 25, 50, 75, 100 | 100 |
| speed | Default battle speed stored x100 | 25, 50, 100, 200, 400 (older saves: 1, 2, 4 = raw multiplier) | 100 (1x) |
| level | Global difficulty | EASY, NORMAL, HARD | EASY (stored name; the Settings button cycles EASY -> NORMAL -> HARD) |

Loudness: the effective volume of any sound = base loudness x (volume% / 100),
and 0 when sound is off. Base: button click 0.45, impact 1.0, launches 1.0
(UNVERIFIED for the select sound: it uses the button base).

The Settings screen writes a key as soon as its button is pressed (01).
Difficulty of a **game in progress** is the level stored with that save
(below), not the global value; the global level is the default for new
games and the value shown on the New-game slot screen cycle.

## 2. Saved game (per slot)

Slots: Autosave (prefix `v1_auto_`), Slot 1 (prefix `v1_`, the original
single-save keys), Slots 2-4 (prefixes `v1_s2_`, `v1_s3_`, `v1_s4_`).
A slot "exists" if it has the human side name.

Contents:
- `<p>player.0` = human side name, `<p>player.1` = AI side name (enum names:
  USA, RUSSIA, CHINA, EUROPE, AFRICA, SOUTH_AMERICA).
- `<p>player.N.country` = comma-separated region ids owned by side N (home
  first, then extra homes, then allies in pick order), trailing comma kept.
- `<p>defcon` = round counter (shown to players as "Escalation", D14; the key name is kept so old saves load).
- `<p>save.time` = epoch milliseconds (string); `<p>save.level` = difficulty
  name. Missing both = "older save".
- Arsenal sheet per side, keys `<p>N.<SIDE>.AB.<ROW>.m5|m10|m15` for ROW in
  CITY, SILO, BOMBER, SUBMARINE; plus `<p>N.<SIDE>.populationCount`,
  `siloCount`, `submarineCount`, `maxPoints`, `points`.

**What is NOT saved**: units on the map, battle progress, missiles in
flight, ticker, speed override. A saved game is always a Prep-screen state.

When saved:
1. On Start in the Prep screen: into the game's own slot and the autosave
   (the sheet as the player left it, before units are generated).
2. After pressing Continue on the Game Over screen (Escalation updated, sheets
   reset to fresh), into the slot and the autosave, then the Prep screen.
A new game picks its slot first (Slots screen, 01); picking a used slot
overwrites it at the next save (UNVERIFIED whether overwriting asks for
confirmation: the reference build does not ask).

Loading: rebuild the match from the two sides, Escalation and the region lists,
then replace the sheet rows and `points` with the saved ones (the counters
come from regions). Difficulty = the save's level. Go to Prep (01).

Free tier: a save is locked ("[FULL GAME]" in its description, not
continuable) unless both sides are USA/RUSSIA and neither side has any ally
(08). Locked saves are never altered and open again after the purchase.
