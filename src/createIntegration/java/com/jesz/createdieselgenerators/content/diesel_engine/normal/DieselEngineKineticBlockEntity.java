package com.jesz.createdieselgenerators.content.diesel_engine.normal;

import java.util.List;

import com.jesz.createdieselgenerators.engine.DieselEngineModel;
import com.jesz.createdieselgenerators.engine.DieselFuelCatalog;
import com.simibubi.create.content.kinetics.base.GeneratingKineticBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.blockEntity.behaviour.fluid.SmartFluidTankBehaviour;
import io.github.fabricators_of_create.porting_lib_ufo.fluids.FluidStack;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Create Fabric kinetic adapter for the normal diesel engine.
 * Compiled against the exact Create Reforged 6.0.10.4+1.21.1 jar and its nested API jars.
 */
public final class DieselEngineKineticBlockEntity extends GeneratingKineticBlockEntity {
    private static final long TANK_CAPACITY = 1_000;
    private final DieselEngineModel engine = new DieselEngineModel();
    private SmartFluidTankBehaviour tank;
    private float lastGeneratedSpeed;
    private float lastStressCapacity;

    public DieselEngineKineticBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
        super.addBehaviours(behaviours);
        tank = SmartFluidTankBehaviour.single(this, TANK_CAPACITY)
                .whenFluidUpdates(() -> {
                    engine.resetFuelDebt();
                    reActivateSource = true;
                    setChanged();
                    sendData();
                });
        // The upstream normal engine accepts only the five processed fuels.
        // Keep crude oil out of this tank, matching DieselFuelCatalog.
        tank.getPrimaryTank().getTank().setValidator(stack -> {
            if (stack == null || stack.isEmpty())
                return true;
            ResourceLocation fluidId = BuiltInRegistries.FLUID.getKey(stack.getFluid());
            return fluidId != null && DieselFuelCatalog.find(fluidId.toString()).isPresent();
        });
        behaviours.add(tank);
    }

    private DieselEngineModel.Fuel currentFuel() {
        if (tank == null)
            return null;
        FluidStack stack = tank.getPrimaryHandler().getFluid();
        if (stack == null || stack.isEmpty())
            return null;
        ResourceLocation id = BuiltInRegistries.FLUID.getKey(stack.getFluid());
        return id == null ? null : DieselFuelCatalog.find(id.toString()).orElse(null);
    }

    private DieselEngineModel.Output currentOutput() {
        DieselEngineModel.Fuel fuel = currentFuel();
        if (fuel == null || tank.getPrimaryHandler().getFluidAmount() <= 0)
            return new DieselEngineModel.Output(0, 0, 0, 0, 0);
        int signal = level == null ? 0 : level.getBestNeighborSignal(worldPosition);
        return engine.calculate(fuel, DieselEngineModel.Upgrade.NONE, signal, true, false);
    }

    @Override
    public float getGeneratedSpeed() {
        if (level == null || !getBlockState().hasProperty(com.simibubi.create.content.kinetics.base.DirectionalKineticBlock.FACING))
            return 0;
        return convertToDirection(currentOutput().speed(), getBlockState().getValue(
                com.simibubi.create.content.kinetics.base.DirectionalKineticBlock.FACING));
    }

    @Override
    public float calculateAddedStressCapacity() {
        float capacity = currentOutput().stressCapacity();
        lastCapacityProvided = capacity;
        return capacity;
    }

    @Override
    public void initialize() {
        super.initialize();
        if (!hasSource() || Math.abs(getGeneratedSpeed()) > Math.abs(getTheoreticalSpeed()))
            updateGeneratedRotation();
    }

    @Override
    public void tick() {
        super.tick();
        if (level == null || level.isClientSide)
            return;

        DieselEngineModel.Output output = currentOutput();
        if (Float.compare(lastGeneratedSpeed, output.speed()) != 0
                || Float.compare(lastStressCapacity, output.stressCapacity()) != 0) {
            lastGeneratedSpeed = output.speed();
            lastStressCapacity = output.stressCapacity();
            reActivateSource = true;
        }

        int wholeMillibuckets = engine.consumeThisTick(output.fuelPerTick(), output.speed() != 0, isOverStressed());
        if (wholeMillibuckets > 0 && tank != null) {
            FluidStack contents = tank.getPrimaryHandler().getFluid();
            if (contents != null && !contents.isEmpty()) {
                try (Transaction transaction = Transaction.openOuter()) {
                    long extracted = tank.getCapability().extract(FluidVariant.of(contents.getFluid()), wholeMillibuckets, transaction);
                    if (extracted > 0)
                        transaction.commit();
                }
            }
        }
    }

    @Override
    protected void write(CompoundTag tag, boolean clientPacket) {
        super.write(tag, clientPacket);
        tag.putFloat("FuelDebt", engine.getFractionalFuelDebt());
    }

    @Override
    protected void read(CompoundTag tag, HolderLookup.Provider registries, boolean clientPacket) {
        super.read(tag, registries, clientPacket);
        if (tag.contains("FuelDebt"))
            engine.restoreFuelDebt(tag.getFloat("FuelDebt"));
        else
            engine.resetFuelDebt();
    }
}
