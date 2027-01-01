package com.jesz.createdieselgenerators.content.diesel_engine.normal;

import com.simibubi.create.content.kinetics.base.DirectionalKineticBlock;
import com.simibubi.create.content.kinetics.base.IRotate;
import com.simibubi.create.foundation.block.IBE;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import java.util.function.Supplier;

/** Minimal Create kinetic block shell; original shape, upgrades and wrench interactions remain to port. */
public final class DieselEngineKineticBlock extends DirectionalKineticBlock implements IBE<DieselEngineKineticBlockEntity> {
    private final Supplier<BlockEntityType<? extends DieselEngineKineticBlockEntity>> type;

    public DieselEngineKineticBlock(Properties properties,
            Supplier<BlockEntityType<? extends DieselEngineKineticBlockEntity>> type) {
        super(properties);
        this.type = type;
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
    }

    @Override
    public boolean hasShaftTowards(LevelReader level, BlockPos pos, BlockState state, Direction face) {
        return state.getValue(FACING).getAxis() == face.getAxis();
    }

    @Override
    public Direction.Axis getRotationAxis(BlockState state) {
        return state.getValue(FACING).getAxis();
    }

    @Override
    public Class<DieselEngineKineticBlockEntity> getBlockEntityClass() {
        return DieselEngineKineticBlockEntity.class;
    }

    @Override
    public BlockEntityType<? extends DieselEngineKineticBlockEntity> getBlockEntityType() {
        return type.get();
    }
}
