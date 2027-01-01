package com.jesz.createdieselgenerators.engine;

/**
 * Loader-independent diesel engine calculations ported from the upstream
 * IEngine/DieselEngineBlockEntity behaviour. This class deliberately has no
 * Minecraft/Create references so its formulas can be tested before wiring it
 * into a Fabric Create GeneratingKineticBlockEntity.
 */
public final class DieselEngineModel {
    public enum Upgrade { NONE, SILENCER, TURBOCHARGER }

    public record Fuel(float speed, float strength, float burnRate, float soundPitch) {
        public Fuel {
            if (!Float.isFinite(speed) || !Float.isFinite(strength)
                    || !Float.isFinite(burnRate) || !Float.isFinite(soundPitch)
                    || speed < 0 || strength < 0 || burnRate < 0 || soundPitch < 0) {
                throw new IllegalArgumentException("Fuel values must be finite and non-negative");
            }
        }
        public boolean isUsable() { return speed > 0 && strength > 0 && burnRate > 0; }
        public float capacityPerSpeed() { return speed == 0 ? 0 : strength / speed; }
    }

    public record Output(float speed, float stressCapacity, float fuelPerTick,
                         float soundPitch, float soundVolume) {}

    private final float turboSpeedMultiplier;
    private final float turboBurnMultiplier;
    private float fractionalFuelDebt;

    public DieselEngineModel() { this(2.0f, 1.0f); }

    public DieselEngineModel(float turboSpeedMultiplier, float turboBurnMultiplier) {
        if (!Float.isFinite(turboSpeedMultiplier) || turboSpeedMultiplier <= 0
                || !Float.isFinite(turboBurnMultiplier) || turboBurnMultiplier < 0)
            throw new IllegalArgumentException("Invalid turbo multipliers");
        this.turboSpeedMultiplier = turboSpeedMultiplier;
        this.turboBurnMultiplier = turboBurnMultiplier;
    }

    /** Analog signal follows the original Create addon convention: 0 = full, 15 = stopped. */
    public static float throttle(int analogSignal, boolean analogControlEnabled) {
        if (!analogControlEnabled) return 1.0f;
        int clamped = Math.max(0, Math.min(15, analogSignal));
        return (15 - clamped) / 15.0f;
    }

    public Output calculate(Fuel fuel, Upgrade upgrade, int analogSignal,
                            boolean analogControlEnabled, boolean redstoneDisabled) {
        if (fuel == null || !fuel.isUsable() || redstoneDisabled)
            return new Output(0, 0, 0, 0, 0);

        float throttle = throttle(analogSignal, analogControlEnabled);
        if (throttle <= 0)
            return new Output(0, 0, 0, fuel.soundPitch(), volume(upgrade));

        float speedMultiplier = upgrade == Upgrade.TURBOCHARGER ? turboSpeedMultiplier : 1.0f;
        float burnMultiplier = upgrade == Upgrade.TURBOCHARGER ? turboBurnMultiplier : 1.0f;
        float generatedSpeed = fuel.speed() * speedMultiplier * throttle;
        float rawCapacity = fuel.capacityPerSpeed() * fuel.speed() * throttle * speedMultiplier;
        float stressCapacity = rawCapacity / Math.max(0.01f, generatedSpeed);
        float fuelThrottle = 0.25f + throttle * 0.75f;
        float fuelPerTick = fuel.burnRate() * fuelThrottle * burnMultiplier;
        float pitchMultiplier = upgrade == Upgrade.TURBOCHARGER ? 1.5f : 1.0f;
        return new Output(generatedSpeed, stressCapacity, fuelPerTick,
                fuel.soundPitch() * pitchMultiplier * throttle, volume(upgrade));
    }

    /** Accumulates fractional millibucket debt and returns whole mB to drain this tick. */
    public int consumeThisTick(float fuelPerTick, boolean enabled, boolean overstressed) {
        if (!enabled || overstressed || !Float.isFinite(fuelPerTick) || fuelPerTick <= 0)
            return 0;
        fractionalFuelDebt += fuelPerTick;
        int whole = (int) Math.floor(fractionalFuelDebt);
        fractionalFuelDebt -= whole;
        return whole;
    }

    public float getFractionalFuelDebt() { return fractionalFuelDebt; }
    public void resetFuelDebt() { fractionalFuelDebt = 0; }
    public void restoreFuelDebt(float debt) {
        if (!Float.isFinite(debt) || debt < 0 || debt >= 1)
            throw new IllegalArgumentException("Fuel debt must be in [0, 1)");
        fractionalFuelDebt = debt;
    }

    private static float volume(Upgrade upgrade) {
        return upgrade == Upgrade.SILENCER ? 0.02f : 0.5f;
    }
}
