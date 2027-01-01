package com.jesz.createdieselgenerators.engine;

import java.util.Map;
import java.util.Optional;

/** Normal-engine fuel values copied from the upstream 1.21.1 data definitions. */
public final class DieselFuelCatalog {
    private DieselFuelCatalog() {}

    private static final Map<String, DieselEngineModel.Fuel> FUELS = Map.of(
            "createdieselgenerators:diesel", new DieselEngineModel.Fuel(96.0f, 6144.0f, 0.05f, 0.9f),
            "createdieselgenerators:biodiesel", new DieselEngineModel.Fuel(96.0f, 4096.0f, 0.05f, 1.0f),
            "createdieselgenerators:gasoline", new DieselEngineModel.Fuel(96.0f, 4096.0f, 0.05f, 1.0f),
            "createdieselgenerators:ethanol", new DieselEngineModel.Fuel(96.0f, 2048.0f, 0.05f, 0.7f),
            "createdieselgenerators:plant_oil", new DieselEngineModel.Fuel(74.0f, 2048.0f, 0.05f, 0.7f)
    );

    public static Optional<DieselEngineModel.Fuel> find(String fluidId) {
        return Optional.ofNullable(FUELS.get(fluidId));
    }

    public static Map<String, DieselEngineModel.Fuel> all() {
        return FUELS;
    }
}
