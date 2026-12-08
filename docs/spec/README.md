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
