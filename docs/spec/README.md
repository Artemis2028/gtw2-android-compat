# Global Nuclear War: behavior spec (engine-neutral)

Purpose: a written description of what the game does, so it can be rebuilt from
scratch (target: Godot 4) without translating the existing Java code.

Clean-room rule for the implementer: build from these files only. Do not open
the old source tree, the decompiled build, or `world.svg`. Anything this spec
marks UNVERIFIED must be decided by the owner or measured from the running
reference build, not guessed.

Conventions
- "Map units" are the units of the reference world map, 2880 wide.
- "UI units" are a fixed 1920 x 1080 canvas stretched to the screen.
- Numbers come from reading the shipped behavior and its tests; each section
  says where a number came from. UNVERIFIED = not confirmed, do not rely on it.

Sections (this file is the index; sections are added as they are finished)

- [01-screens-and-flow.md](01-screens-and-flow.md): every screen, button and the screen order
- [02-world-and-nations.md](02-world-and-nations.md): map space, six sides, region table, geography, spots, named cities
- [03-weapons-and-units.md](03-weapons-and-units.md): city/silo/sub/bomber/missile rules, flight times, impact, tap/launch rules
- [04-arsenal-and-deployment.md](04-arsenal-and-deployment.md): points, picker, auto-deploy formulas, measured setups
- [05-battle.md](05-battle.md): countdown, speeds, budget, impact math, AI, win/lose
- [06-alliances-and-defcon.md](06-alliances-and-defcon.md): DEFCON counter, ally pools and picks
- [07-saves-and-settings.md](07-saves-and-settings.md): settings keys, save contents and timing
- [08-monetization.md](08-monetization.md): free tier, banner/interstitial rules, consent, IAP
- [09-assets.md](09-assets.md): asset inventory, original vs ours, replacement plan
- [10-godot-plan-and-parity.md](10-godot-plan-and-parity.md): Godot 4 notes, plugins, iOS needs, parity test plan
- [11-decisions-and-unverified.md](11-decisions-and-unverified.md): owner decisions, quirks, UNVERIFIED list
- [measure-reference-build.txt](measure-reference-build.txt): raw measured setup output cited by 04
