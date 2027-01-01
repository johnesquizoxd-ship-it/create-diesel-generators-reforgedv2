package com.jesz.createdieselgenerators.engine;

/** Lightweight executable regression tests; run with the Java command shown in PORT_STATUS.md. */
public final class DieselEngineModelTest {
    public static void main(String[] args) {
        DieselEngineModel model = new DieselEngineModel();
        DieselEngineModel.Fuel diesel = new DieselEngineModel.Fuel(128, 512, 0.4f, 1.0f);

        check(close(DieselEngineModel.throttle(0, true), 1), "signal 0 is full throttle");
        check(close(DieselEngineModel.throttle(15, true), 0), "signal 15 stops engine");
        check(close(DieselEngineModel.throttle(15, false), 1), "disabled analog control ignores signal");

        var normal = model.calculate(diesel, DieselEngineModel.Upgrade.NONE, 0, true, false);
        check(close(normal.speed(), 128), "normal speed");
        check(close(normal.stressCapacity(), 4), "normal stress capacity");
        check(close(normal.fuelPerTick(), 0.4f), "full-throttle fuel burn");

        var turbo = model.calculate(diesel, DieselEngineModel.Upgrade.TURBOCHARGER, 0, true, false);
        check(close(turbo.speed(), 256), "turbo doubles speed by default");
        check(close(turbo.stressCapacity(), 4), "turbo preserves stress capacity ratio");

        var silent = model.calculate(diesel, DieselEngineModel.Upgrade.SILENCER, 0, true, false);
        check(close(silent.soundVolume(), 0.02f), "silencer reduces volume");
        check(close(model.calculate(diesel, DieselEngineModel.Upgrade.NONE, 0, true, true).speed(), 0), "redstone stop");

        model.resetFuelDebt();
        check(model.consumeThisTick(0.4f, true, false) == 0, "fractional burn first tick");
        check(model.consumeThisTick(0.4f, true, false) == 0, "fractional burn second tick");
        check(model.consumeThisTick(0.4f, true, false) == 1, "fractional burn third tick drains 1 mB");
        check(model.consumeThisTick(9, false, false) == 0, "disabled engine does not consume fuel");
        System.out.println("DieselEngineModelTest: all checks passed");
    }

    private static boolean close(float a, float b) { return Math.abs(a - b) < 0.0001f; }
    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
