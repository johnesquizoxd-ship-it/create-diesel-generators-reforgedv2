package com.jesz.createdieselgenerators.engine;

public final class DieselFuelCatalogTest {
    public static void main(String[] args) {
        check(DieselFuelCatalog.all().size() == 5, "five upstream normal-engine fuels");
        check(close(DieselFuelCatalog.find("createdieselgenerators:diesel").orElseThrow().strength(), 6144), "diesel strength");
        check(close(DieselFuelCatalog.find("createdieselgenerators:plant_oil").orElseThrow().speed(), 74), "plant oil speed");
        check(close(DieselFuelCatalog.find("createdieselgenerators:ethanol").orElseThrow().soundPitch(), .7f), "ethanol pitch");
        check(DieselFuelCatalog.find("createdieselgenerators:crude_oil").isEmpty(), "crude oil is not engine fuel");
        DieselEngineModel model = new DieselEngineModel();
        model.restoreFuelDebt(.75f);
        check(close(model.getFractionalFuelDebt(), .75f), "fractional fuel debt restore");
        System.out.println("DieselFuelCatalogTest: all checks passed");
    }
    private static boolean close(float a, float b) { return Math.abs(a - b) < .0001f; }
    private static void check(boolean condition, String message) { if (!condition) throw new AssertionError(message); }
}
