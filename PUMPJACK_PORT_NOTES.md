# Pumpjack port — Phase 3

## Implemented in source

- `OilReserveSavedData`: per-chunk oil reserves persisted in the world save using the vanilla `SavedData` API.
- Deterministic reserve generation from world seed and chunk coordinates. This is a temporary baseline; upstream biome-weighted generation and KubeJS hooks are not ported yet.
- `PumpjackExtractionService`: server-side extraction helper with the upstream travel-ratio extraction formula and large-crank multiplier; output is capped by free tank capacity.
- Oil is stored in millibuckets and `Integer.MAX_VALUE` is reserved for infinite deposits.

## Still required before a playable pumpjack

- Port the upstream pumpjack bearing/contraption classes onto Create's Fabric kinetic and contraption APIs.
- Register the pumpjack block entity and connect its completed stroke to `PumpjackExtractionService.pump`.
- Add a fluid output capability using Create's Fabric fluid API and connect it to tanks/pipes.
- Port biome-weighted reserve generation, commands, display source, renderers and movement behaviour.
- Compile and test against the exact installed Create Reforged build.

This phase is a gameplay-system foundation, not a complete pumpjack block and not a compiled mod JAR.
