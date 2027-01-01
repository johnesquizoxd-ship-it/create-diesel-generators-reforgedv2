# Phase 5 — normal diesel engine / Create kinetic bridge

## What is new

- `DieselFuelCatalog` now contains the upstream 1.21.1 **normal engine** values for diesel, biodiesel, gasoline, ethanol and plant oil. Crude oil is intentionally not accepted as engine fuel.
- Added a Create-Fabric integration source layer under `src/createIntegration/java`:
  - `DieselEngineKineticBlockEntity` extends Create's `GeneratingKineticBlockEntity`.
  - It uses Create's `SmartFluidTankBehaviour` and Fabric Transfer transactions.
  - It maps engine speed and stress capacity into Create's kinetic generator hooks.
  - It persists fractional millibucket fuel debt.
  - `DieselEngineKineticBlock` exposes a directional shaft and a block entity.
  - `CDGCreateEngineRegistration` demonstrates the block + block-entity registration order.
- Added fuel catalog and fuel-debt persistence regression checks.

## Important: integration source is not enabled in the default build

The supplied Create Reforged project is a source tree with separate Fabric support modules. It is not a published compile dependency in this project, and the Create jar's nested Fabric modules are not automatically exposed to Gradle's compile classpath. Therefore the integration sources are intentionally outside `src/main/java` and are not compiled by the default Fabric Loom build. This avoids shipping a falsely successful or non-resolvable build.

To enable this layer, the build needs the exact Create Reforged 6.0.10.4 Fabric development classpath, including Create, Porting Lib UFO and Fabric Transfer API types. Once the exact installed Create Reforged jar and its nested dependency jars are supplied, wire them into a dedicated `createIntegration` source set and then move/merge the engine registration into `CreateDieselGeneratorsFabric` instead of registering the vanilla `diesel_engine` placeholder.

## Not complete yet

- The Create integration source has not been compiled against the user's exact Create Reforged jar.
- The integration class is the **normal engine only**; turbocharger/silencer item interactions, sound, renderer, engine piston animation, modular engine, huge engine, contraption movement and original UI are not ported.
- The block registration helper is an integration draft and is not called by the default entrypoint.
- The pumpjack still has no Create bearing/contraption integration.

Do not install this source project as a playable mod. It is a source checkpoint pending dependency wiring, compilation and in-game tests.
