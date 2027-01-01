# Create Diesel Generators Reforged — Fabric 1.21.1

Early source port based on the upstream MIT-licensed Create: Diesel Generators 1.21.1 code and the user-supplied Create Reforged 6.0.10.4 Fabric jar.

## Requirements
- Minecraft 1.21.1
- Java 21
- Fabric Loader 0.16+
- Fabric API matching Minecraft 1.21.1
- Create Reforged 6.0.10.4+1.21.1

## Build
Run `./gradlew build` (Linux/macOS) or `gradlew.bat build` (Windows) with network access so Gradle can download its wrapper distribution and Minecraft/Fabric build dependencies.

The exact Create Reforged jar is in `libs/`; the nested libraries declared by its `fabric.mod.json` are in `libs/nested/` for compilation.

## Current state
This is a development source archive, **not a playable release JAR**. The normal diesel engine has a first Create kinetic BlockEntity adapter and fuel tank draft, but it has not yet passed a full Gradle compile or in-game test. Most original blocks remain placeholders. Pumpjack visuals/contraption behaviour, the other engine sizes, recipes, processing machines, renderers, sounds, upgrades, and compatibility integrations are still incomplete.

See `PORT_STATUS.md` and `docs/` for the port status and limitations.
