# Create Reforged API audit

Audited against the exact user-supplied file:
`create-fabric-6.0.10.4-1.21.1.jar`

## Confirmed metadata
- Mod id: `create`
- Version: `6.0.10.4+1.21.1`
- Minecraft: `1.21.1`
- Loader: Fabric
- Java target for the port: 21
- The jar bundles Create Flywheel, Milk, Porting Lib UFO and Registrate Fabric nested jars.

## Confirmed kinetic API
The jar contains:
`com.simibubi.create.content.kinetics.base.GeneratingKineticBlockEntity`

Its inspected public/protected API includes:
- constructor `(BlockEntityType, BlockPos, BlockState)`
- `getGeneratedSpeed()`
- `calculateAddedStressCapacity()`
- `initialize()`
- `tick()`
- `updateGeneratedRotation()`
- `reActivateSource` field
- `lastCapacityProvided` is inherited/protected (verify against compile mappings before relying on it).

## Build integration change
The local Create jar is added as a `modImplementation` file dependency, and
`src/createIntegration/java` is explicitly included in the main Java source set.

## Important limitation
This audit confirms the API class exists in the supplied jar. It does NOT certify
that the complete addon compiles or that the diesel engine works in-game.
Gradle dependency resolution and a full Java compilation are still required.
