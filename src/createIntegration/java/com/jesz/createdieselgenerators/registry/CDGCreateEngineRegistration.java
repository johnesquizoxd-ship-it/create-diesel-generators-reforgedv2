package com.jesz.createdieselgenerators.registry;

import com.jesz.createdieselgenerators.CreateDieselGeneratorsFabric;
import com.jesz.createdieselgenerators.content.diesel_engine.normal.DieselEngineKineticBlock;
import com.jesz.createdieselgenerators.content.diesel_engine.normal.DieselEngineKineticBlockEntity;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.state.BlockBehaviour;

/** Call register() instead of the vanilla placeholder registration for diesel_engine. */
public final class CDGCreateEngineRegistration {
    public static DieselEngineKineticBlock DIESEL_ENGINE;
    public static BlockEntityType<DieselEngineKineticBlockEntity> DIESEL_ENGINE_BE;
    public static Item DIESEL_ENGINE_ITEM;

    private CDGCreateEngineRegistration() {}

    public static void register() {
        ResourceLocation blockId = ResourceLocation.fromNamespaceAndPath(CreateDieselGeneratorsFabric.MOD_ID, "diesel_engine");
        DIESEL_ENGINE = Registry.register(BuiltInRegistries.BLOCK, blockId,
                new DieselEngineKineticBlock(
                        BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(2.0F, 6.0F),
                        () -> DIESEL_ENGINE_BE));
        DIESEL_ENGINE_BE = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
                ResourceLocation.fromNamespaceAndPath(CreateDieselGeneratorsFabric.MOD_ID, "diesel_engine"),
                FabricBlockEntityTypeBuilder.<DieselEngineKineticBlockEntity>create(
                        (pos, state) -> new DieselEngineKineticBlockEntity(DIESEL_ENGINE_BE, pos, state),
                        DIESEL_ENGINE).build());
        DIESEL_ENGINE_ITEM = Registry.register(BuiltInRegistries.ITEM, blockId,
                new BlockItem(DIESEL_ENGINE, new Item.Properties()));
    }
}
