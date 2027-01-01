# Diesel engine port — Phase 4

## Implemented in this phase

- Added `DieselEngineModel`, a loader-independent implementation of the core fuel/engine math found in the upstream `IEngine` and normal `DieselEngineBlockEntity`.
- Preserves the upstream analog throttle convention (redstone 0 = full output, 15 = stopped), fuel-throttle floor, turbo speed multiplier default (2x), turbo pitch multiplier (1.5x), silencer volume (0.02), and fractional millibucket fuel debt.
- Added executable regression checks for throttle, output, upgrades, redstone stop, and fractional fuel consumption.

## Not implemented / not to be mistaken for a working engine block

- This model is not yet connected to a `BlockEntity`, Create's kinetic network, Create's stress system, Fabric fluid storage, sounds, renderer, upgrades inventory, or engine block registration.
- The original engine's actual Create integration still needs a Fabric port against the exact Create Reforged API. The current Gradle project still does not declare Create/Registrate/Porting Lib dependencies and the registered `diesel_engine` block remains a vanilla placeholder.
- Modular and huge engine multi-block logic is not ported.

## Local regression test

With Java 21 installed:

```sh
mkdir -p build/model-test
javac -d build/model-test src/main/java/com/jesz/createdieselgenerators/engine/DieselEngineModel.java src/test/java/com/jesz/createdieselgenerators/engine/DieselEngineModelTest.java
java -cp build/model-test com.jesz.createdieselgenerators.engine.DieselEngineModelTest
```

Expected output: `DieselEngineModelTest: all checks passed`.

## Next integration work

1. Pin the exact Fabric Create Reforged artifact and its transitive API versions.
2. Replace the placeholder diesel engine block with a Create `GeneratingKineticBlockEntity` implementation using the model above.
3. Add Fabric fluid storage input/output and persist fuel/debt/upgrade state in block entity NBT.
4. Port the modular and huge engine controllers after the normal engine is working.
