# 10. Godot 4 plan notes and parity tests

Notes only; no Godot code is part of phase 1.

## 1. Engine choices

- Godot 4.5 or newer (current AdMob plugin requires 4.5+). Language:
  **GDScript** recommended: .NET export to iOS is still marked experimental in
  the engine docs.
- Render the UI on a fixed 1920 x 1080 canvas stretched ("canvas_items" +
  "keep" or "expand" aspect; the reference letterboxes as described in 01).
- Keep the simulation in plain classes with **no node access** (Match, Player,
  Arsenal, Battle, AI, Save) so the parity tests below run headless
  (gdUnit4 or GUT, command-line).
- Battle time: drive from `_process(delta)` with delta x speed and carry
  fractions (05 section 2); never frame-count anything gameplay-related.
- Map: a custom `_draw()` of polygons (or Line2D/Polygon2D) over a looped
  camera; wrap by drawing the world 3 times or shifting by 2880.

## 2. Scene list (proposed)

Boot (autoloads + consent), Menu, Settings, Slots, ChoosePlayer,
ChooseOpponent (one scene, two modes), Prep, ArsenalPicker, YieldEditor,
AllianceMap, Battle (+ HUD, PauseOverlay), GameOver, Unlock, Help (optional,
see 11 D2). Autoloads: Settings, SaveStore, Entitlements, Ads, SoundBus.

## 3. Plugins and platform needs

| Need | Android | iOS |
|---|---|---|
| Ads (banner, interstitial) + UMP consent + privacy-options entry | Poing Studios "Godot AdMob Plugin" (Godot 4.5+, Android minSdk 24, UMP built in; verify the current version at build time) | Same plugin (iOS 15+, Xcode 15+) |
| One in-app purchase `full_game` (non-consumable), restore, entitlement re-check at launch/resume | Official GodotGooglePlayBilling plugin (Godot 4.2+, needs Gradle build, release keystore, matching package name) | StoreKit through the engine's built-in/official iOS plugin singleton or a community StoreKit-2 plugin (verify at implementation). Needs an App Store Connect product with the same id and a restore button (App Review requires one) |
| Export | Android SDK, Gradle build | **A Mac with Xcode is required** to export and sign; Apple Developer account; Team ID + bundle id; real device or Apple-silicon Mac for tests (simulator only supports the Compatibility renderer) |
| Later desktop | Windows/Mac/Linux export (no ads/IAP; decide model in 11 D12) | |

Store-side items to redo for iOS: App Store Connect listing, App Privacy
answers, ATT prompt decision (UMP consent flow still applies), IAP product,
age rating (war theme).

## 4. Parity test plan

Run each as a scripted scenario against the rebuilt simulation. "Expected" is
what the spec says; a failure means a spec or build bug. IDs are for the
test report.

Geometry and time
- P1 Flight time: 1000 units: 5 MT 25 s, 10 MT 50 s, 15 MT 75 s; bomber 100 s.
- P2 Wrap: A at (100, 500), B at (2800, 500): distance 180 (not 2700).
  Missile 5 MT from A to B lasts 4.5 s and travels left across the edge.
- P3 Arc: start (0,500), end (400,500): control point (200,300); at t = 0.5
  position = (200, 350).
- P4 Minimum duration 0.05 s for coincident points.
- P5 Speed carry: at 0.25x, four 16 ms frames advance the clock exactly 16 ms;
  at 4x each frame advances 64 ms.
- P6 Countdown: no launch (human or AI) for the first 5.000 battle seconds;
  human tap shows "N sec to start".

Arsenal and deployment (04)
- P7 Auto-deploy RUSSIA alone: cities 6, population 110, remaining weapons
  1455, bombers 1, silos 2/2/1 (5/10/15 MT), subs 20; same for CHINA, EUROPE,
  AFRICA alone (30/26/6 profile).
- P8 USA (+alaska): population 140, remaining 3010, bombers 2, silos 6/6/4,
  subs 30. SOUTH AMERICA (brazil+chile): population 175, remaining 3360,
  bombers 2, silos 6/6/4, subs 37.
- P9 Budgets: human EASY 8 / NORMAL 6 / HARD 5; AI 4; +2 per ally.
- P10 Round-robin: with two owned regions and a sheet of m5 = 15, five silos
  of 5 MT are NOT placed; 3 rounds x 2 regions = 6 are.
- P11 Pacific has exactly 5 spots, all on Pacific land; one on Taiwan; spots
  of different regions are >= 40 units apart.
- P12 Named cities appear only for the new side's own home (EUROPE: London,
  Paris, Madrid, Lisbon, Rome, Bonn).

Battle (05)
- P13 City 15 MT hit by 10 MT: population 5, owner total -10; hit by 10 MT
  again: city 0 and destroyed, owner total -15 in all; loss tally city +20.
- P14 Launcher with 7 missiles destroyed: owner's remaining weapons falls by
  yield x 7; its flying missiles vanish (no impact flash from them).
- P15 Bomber: untargetable; attack refused with "Cannot fire at that target".
- P16 Hidden sub: enemy cannot select it, AI does not target it; after its
  first launch it becomes targetable and visible.
- P17 Budget: at the budget no further human launch is accepted ("Too many
  ICBMs in the air (n)"); a landing frees one.
- P18 AI HARD with fixed launcher/target positions picks the globally nearest
  valid pair first; never two missiles with one source or one target in
  flight; fills the budget; bombers do not count toward it.
- P19 Defeat: population 0 -> defeated; remaining weapons 0 -> defeated (also
  when enemy cities remain); both at once -> human treated as defeated.
- P20 Impact on already-destroyed target spends the warhead and shows a flash
  but changes nothing else.

Escalation and alliances (06)
- P21 Win -> Escalation +1 and sheets reset; loss -> same Escalation, allies kept.
- P22 At Escalation n the human may own n allies (not n+1); AI owns exactly n
  (after assignment) and never a human-owned region or the human's home.
- P23 Pools: at Escalation 8 no superpower home is offered; at 9 the other
  superpowers appear.
- P24 Free tier: no alliance pick offered; AI gets no allies.

Saves and settings (07)
- P25 Save at Prep Start and at Game Over Continue; load restores sides,
  DEFCON, regions, sheet rows/points and the level; battle state not restored.
- P26 Free tier: a save with an ally or a locked side is shown "[FULL GAME]"
  and cannot be continued until unlocked; it is not modified.
- P27 Settings cycles: volume 100 -> 25 -> 50 -> 75 -> 100; speed
  0.25 -> 0.5 -> 1 -> 2 -> 4 -> 0.25; level EASY -> NORMAL -> HARD -> EASY.

Monetization (08)
- P28 Banner only on Menu, Settings, Slots, Prep; never elsewhere; never for
  owners; collapses to 0 height when not loaded.
- P29 Interstitial: not before 150 s after app start; after one is shown,
  not again for 150 s; only at Game Over Continue; never for owners.
- P30 Refund path: store says "not owned" at resume -> game relocks, saves
  kept.

Manual playtest checklist (visual): map wraps seamlessly; Chukotka piece on
the left edge; side colors per 02; flash growth 19.2 -> 48 over 3 s; subs
appear after first shot; ticker lines rotate every 5 s.
