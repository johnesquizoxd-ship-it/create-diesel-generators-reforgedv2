# Porting status — Phase 2

## Implemented in this phase

- Added a Fabric-native fluid registration layer for plant oil, crude oil, biodiesel, diesel, gasoline, and ethanol.
- Replaced the upstream NeoForge `BaseFlowingFluid` registration approach with vanilla `FlowableFluid` source/flowing implementations.
- Registered source fluids, flowing fluids, liquid blocks, and bucket items.
- Added a runtime dependency declaration for Create (`create`) in `fabric.mod.json`.

## Not implemented yet

- Create fluid tank/pipe transfer integration and Create recipe types.
- Upstream fluid tint/render hooks and full resource validation.
- Pumpjack world-generation/oil-reserve behaviour.
- Diesel engine kinetic source behaviour.
- Distillation and fermentation processing.
- Sable/Aeronautics/Simulated integration and moving contraption behaviour.

## Verification

This source phase has **not been compiled or launched** in this environment. The build requires Gradle dependency resolution and a matching Fabric/Create development environment. Treat it as an implementation checkpoint, not a playable JAR.

## Compatibility note

The six fluid pairs use vanilla fluid mechanics as a first step. They are not yet connected to Create's fluid transport or the upstream addon recipes. Do not use this phase as a replacement for the NeoForge addon in an existing survival world.
