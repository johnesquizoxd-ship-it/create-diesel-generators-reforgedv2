# Port status — Phase 1 alpha bootstrap

## Implemented in this phase
- Standalone Fabric Loom project targeting Minecraft 1.21.1 / Java 21.
- Fabric `ModInitializer` entrypoint and `fabric.mod.json` metadata.
- Fabric-native registry bootstrap for 15 original item IDs and 26 original block IDs.
- Original addon resource tree copied from the supplied MIT-licensed upstream source for use during the port.
- Original 200 Java files retained under `upstream-reference/java`; they are deliberately excluded from compilation because they still target NeoForge and Create's NeoForge runtime.

## Important limitations
- Registered items and blocks currently use vanilla placeholder implementations. They are not yet the original custom behaviours, block entities, fluid handlers, kinetic engines, pumpjack logic, recipes, renderers, or contraption movement.
- Create is not yet a declared runtime dependency in this alpha bootstrap. The next stage must bind against the exact Create Reforged Fabric build and its Registrate/Porting Lib/Flywheel modules.
- This is a source project, not a tested in-game release. A successful Gradle build and in-game smoke test are still required before installing it in a world.

## Next port tasks
1. Replace placeholder item/block registration with Create Reforged's Fabric-compatible Registrate API.
2. Port custom item classes and block state/model generation.
3. Implement Fabric fluid storage/transfer and item inventory adapters for the 1.21.1 APIs.
4. Port block entities, recipes, kinetics, pumpjack and diesel engine systems.
5. Add optional integrations only after the core addon runs without them.

## Phase 4 — engine calculation core
- Added a loader-independent `DieselEngineModel` with upstream-derived throttle, speed, stress-capacity, fuel burn, turbocharger and silencer calculations.
- Added executable Java regression checks.
- This is calculation logic only; it is not connected to a placed engine block or Create's kinetic network yet. See `ENGINE_PORT_NOTES.md`.

## Phase 5 — normal engine kinetic integration draft
- Added upstream-derived normal-engine fuel values for diesel, biodiesel, gasoline, ethanol and plant oil.
- Added a Create Fabric integration source layer extending `GeneratingKineticBlockEntity`, using Create's SmartFluidTankBehaviour and Fabric Transfer transactions.
- Added a directional kinetic block and block-entity registration draft.
- Added regression checks for fuel catalog values and fractional fuel-debt restoration.
- **Not compiled:** Create Reforged's exact Fabric API and nested support jars are not available as Gradle compile dependencies in this workspace. Integration code is kept outside the default source set and is not active in-game. See `docs/PHASE5_ENGINE_INTEGRATION.md`.


## Phase 6 — Create API audit
The exact Create Reforged 6.0.10.4+1.21.1 jar supplied by the user is included under `libs/`. The Create integration source directory is now explicitly included in the main source set and the local jar is declared as a development dependency. API audit: `docs/CREATE_6_0_10_4_API_AUDIT.md`. Full compile/runtime verification remains pending.

## Phase 7 — dependency wiring and engine registration
- Added the exact supplied Create Reforged jar and all its declared nested jars as local Gradle mod dependencies.
- Fixed the 1.21.1 BlockEntity `read` override to include `HolderLookup.Provider`.
- Wired the Create kinetic diesel engine block/BlockEntity registration into the Fabric initializer and removed the duplicate vanilla placeholder block registration.
- Added the engine BlockItem to the creative tab.
- Full Gradle compilation and in-game verification are still pending; see `docs/PHASE7_BUILD_WIRING_AND_ENGINE_REGISTRATION.md`.
