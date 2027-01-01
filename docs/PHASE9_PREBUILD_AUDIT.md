# Phase 9 — pre-build audit and targeted integration fixes

## Changes in this checkpoint

- Kept the exact Minecraft 1.21.1 / Create Reforged 6.0.10.4 development dependencies supplied for this project.
- Kept Fabric Loader `0.18.4` and Fabric API `0.115.1+1.21.1`, matching the supplied Aeronautics Reforged metadata requirements.
- Kept mod version `2.1.4+reforged.1`. Create Reforged declares `createdieselgenerators <=2.1.3` as incompatible; this version is above that declared range. This only clears the metadata version predicate and does not prove runtime compatibility.
- Made the BlockEntity builder's generic type explicit to avoid ambiguous constructor/factory inference.
- Added a tank validator so the normal engine accepts only the five fuels present in `DieselFuelCatalog` (diesel, biodiesel, gasoline, ethanol and plant oil); crude oil remains excluded.
- Kept the Fabric-native `FlowingFluid` implementation and corrected 1.21.1 package/type references already present in this Phase 8 working tree.

## Checks actually performed

- Inspected the supplied Create Reforged 6.0.10.4 jar with `javap`; confirmed `GeneratingKineticBlockEntity`, `SmartFluidTankBehaviour.single`, `getPrimaryTank`, `TankSegment.getTank`, and Porting Lib `FluidTank.setValidator` exist with the expected public signatures.
- Inspected `fabric.mod.json` from the supplied Create and Aeronautics jars.
- Compiled and ran the loader-independent regression tests for `DieselEngineModel` and `DieselFuelCatalog`; both passed.

## Not verified

- Full Gradle compilation was not possible in this environment. The Gradle wrapper attempted to download Gradle 8.14.3 from `services.gradle.org` and failed with `UnknownHostException`.
- No GitHub Actions run was initiated from this environment.
- No Minecraft launch, mod loading test, fluid transfer test, kinetic stress test, or Aeronautics contraption test has been performed.

## Important compatibility boundary

The mod id remains `createdieselgenerators`, and its version is `2.1.4+reforged.1` to pass Create Reforged's explicit `breaks` predicate for versions `<=2.1.3`. That does not mean the upstream Fabric 1.20.1 Restitched jar is binary-compatible with Create Reforged 1.21.1; it is not being shipped or loaded as a dependency. The port is compiled from this project's own sources against the supplied 1.21.1 Create jar.

The engine remains a minimal normal-engine kinetic adapter. Original upgrades, modular/huge engines, pumpjack contraption behaviour, renderers, sounds, recipes and full fluid-processing integration are not complete. Do not treat this checkpoint as a playable release until CI and in-game tests pass.
