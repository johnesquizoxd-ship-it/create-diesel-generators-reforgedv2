
package com.jesz.createdieselgenerators.registry;

import com.jesz.createdieselgenerators.CreateDieselGeneratorsFabric;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.MapColor;

import java.util.ArrayList;
import java.util.List;

public final class CDGFluidsFabric {

    private static final List<Item> BUCKETS = new ArrayList<>();

    public static final FluidPair PLANT_OIL =
            register("plant_oil", 2, 25, 3, 1500.0F);

    public static final FluidPair CRUDE_OIL =
            register("crude_oil", 3, 25, 2, 1500.0F);

    public static final FluidPair BIODIESEL =
            register("biodiesel", 2, 25, 3, 1500.0F);

    public static final FluidPair DIESEL =
            register("diesel", 2, 25, 3, 1500.0F);

    public static final FluidPair GASOLINE =
            register("gasoline", 2, 25, 3, 1500.0F);

    public static final FluidPair ETHANOL =
            register("ethanol", 2, 25, 5, 1500.0F);

    private CDGFluidsFabric() {
    }

    public static void register() {
    }

    public static List<Item> buckets() {
        return List.copyOf(BUCKETS);
    }

    private static FluidPair register(
            String name,
            int dropOff,
            int tickDelay,
            int slopeDistance,
            float explosionResistance
    ) {
        FluidPair pair = new FluidPair(
                name,
                dropOff,
                tickDelay,
                slopeDistance,
                explosionResistance
        );

        pair.source = Registry.register(
                BuiltInRegistries.FLUID,
                id(name),
                new CustomFluid(pair, true)
        );

        pair.flowing = Registry.register(
                BuiltInRegistries.FLUID,
                id("flowing_" + name),
                new CustomFluid(pair, false)
        );

        pair.block = Registry.register(
                BuiltInRegistries.BLOCK,
                id(name),
                new LiquidBlock(
                        pair.source,
                        BlockBehaviour.Properties.of()
                                .mapColor(MapColor.COLOR_BLACK)
                                .replaceable()
                                .noCollission()
                                .strength(100.0F)
                                .noLootTable()
                )
        );

        pair.bucket = Registry.register(
                BuiltInRegistries.ITEM,
                id(name + "_bucket"),
                new BucketItem(
                        pair.source,
                        new Item.Properties().stacksTo(1)
                )
        );

        BUCKETS.add(pair.bucket);

        return pair;
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(
                CreateDieselGeneratorsFabric.MOD_ID,
                path
        );
    }

    public static final class FluidPair {

        public final String name;
        public final int dropOff;
        public final int tickDelay;
        public final int slopeDistance;
        public final float explosionResistance;

        public FlowingFluid source;
        public FlowingFluid flowing;
        public Block block;
        public Item bucket;

        private FluidPair(
                String name,
                int dropOff,
                int tickDelay,
                int slopeDistance,
                float explosionResistance
        ) {
            this.name = name;
            this.dropOff = dropOff;
            this.tickDelay = tickDelay;
            this.slopeDistance = slopeDistance;
            this.explosionResistance = explosionResistance;
        }
    }

    private static class CustomFluid extends FlowingFluid {

        private final FluidPair pair;
        private final boolean source;

        private CustomFluid(FluidPair pair, boolean source) {
            this.pair = pair;
            this.source = source;
        }

        @Override
        public Fluid getFlowing() {
            return pair.flowing;
        }

        @Override
        public Fluid getSource() {
            return pair.source;
        }

        @Override
        protected boolean canConvertToSource(Level level) {
            return false;
        }

        @Override
        protected void beforeDestroyingBlock(
                LevelAccessor level,
                BlockPos pos,
                net.minecraft.world.level.block.state.BlockState state
        ) {
        }

        @Override
        protected int getSlopeFindDistance(LevelReader level) {
            return pair.slopeDistance;
        }

        @Override
        protected int getDropOff(LevelReader level) {
            return pair.dropOff;
        }

        @Override
        public Item getBucket() {
            return pair.bucket;
        }

        @Override
        public int getTickDelay(LevelReader level) {
            return pair.tickDelay;
        }

        @Override
        protected float getExplosionResistance() {
            return pair.explosionResistance;
        }

        @Override
        protected net.minecraft.world.level.block.state.BlockState createLegacyBlock(
                FluidState state
        ) {
            return pair.block.defaultBlockState()
                    .setValue(
                            LiquidBlock.LEVEL,
                            getLegacyLevel(state)
                    );
        }

        @Override
        public boolean isSource(FluidState state) {
            return source;
        }

        @Override
        public int getAmount(FluidState state) {
            return source
                    ? 8
                    : state.getValue(FlowingFluid.LEVEL);
        }

        @Override
        public boolean canBeReplacedWith(
                FluidState state,
                BlockGetter level,
                BlockPos pos,
                Fluid fluid,
                Direction direction
        ) {
            return false;
        }
    }
}
