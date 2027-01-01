# Phase 7 — Create dependency wiring and engine registration

## Changes made
- Added the exact user-supplied `create-fabric-6.0.10.4-1.21.1.jar` as a Gradle `modImplementation` dependency.
- Extracted the Create jar's declared nested jars into `libs/nested/` and added them as compile dependencies. This is needed for Java compilation against types such as Porting Lib's `FluidStack`.
- Corrected the 1.21.1 BlockEntity NBT read override to include `HolderLookup.Provider`.
- Replaced the vanilla placeholder registration for `diesel_engine` with the Create kinetic block and its BlockEntity registration.
- Added a BlockItem for the kinetic engine to the addon creative tab.

## API facts checked against the supplied Create jar
- `GeneratingKineticBlockEntity` exists.
- It inherits `getGeneratedSpeed()` and `calculateAddedStressCapacity()` from `KineticBlockEntity` and exposes `updateGeneratedRotation()`.
- `SmartFluidTankBehaviour.single(SmartBlockEntity, long)` exists.
- Its `getCapability()` returns Fabric Transfer `Storage<FluidVariant>`.
- The Porting Lib nested jar contains the `FluidStack` and `FluidTank` classes used by the adapter.

## Not yet verified
- No full Gradle compile has been completed in this environment because the Gradle distribution and Minecraft/Fabric dependencies are not cached and network access to their repositories is unavailable.
- No Minecraft launch or in-world test has been performed.
- The normal diesel engine still uses a minimal kinetic block shell. Original engine casing geometry, upgrade slots, sounds, animations, tooltip, and contraption support remain to be ported.
- The fluid tank currently has no filter restricting it to the five normal-engine fuels; this must be added before release.

## Next test
Run `./gradlew build` with Java 21 and internet access. Fix compiler errors against the exact Create jar before adding more mechanics. Do not treat this source archive as a playable mod jar.
