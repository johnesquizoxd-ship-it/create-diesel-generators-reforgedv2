package com.jesz.createdieselgenerators;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import com.jesz.createdieselgenerators.registry.CDGFluidsFabric;
import com.jesz.createdieselgenerators.registry.CDGCreateEngineRegistration;
import net.minecraft.core.Registry;

import java.util.ArrayList;
import java.util.List;

/**
 * First Fabric-native milestone. These entries intentionally use vanilla
 * implementations while the original Create/NeoForge behaviours are ported.
 */
public final class CreateDieselGeneratorsFabric implements ModInitializer {
    public static final String MOD_ID = "createdieselgenerators";
    private static final List<Item> CONTENT = new ArrayList<>();

    @Override
    public void onInitialize() {
        registerBaseItems();
        registerBaseBlocks();
        CDGCreateEngineRegistration.register();
        CONTENT.add(CDGCreateEngineRegistration.DIESEL_ENGINE_ITEM);
        CDGFluidsFabric.register();
        CONTENT.addAll(CDGFluidsFabric.buckets());
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
                .register(entries -> CONTENT.forEach(entries::accept));
        System.out.println("[Create Diesel Generators Reforged] Fabric bootstrap loaded; alpha registry active.");
    }

    private static void registerBaseItems() {
        item("kelp_handle");
        item("wood_chip");
        item("engine_piston");
        item("engine_silencer");
        item("engine_turbocharger");
        item("distillation_controller");
        item("lighter");
        item("chemical_sprayer");
        item("chemical_sprayer_lighter");
        item("oil_scanner");
        item("track_layers_bag");
        item("mold");
        item("hammer");
        item("wire_cutters");
        item("entity_filter");
    }

    private static void registerBaseBlocks() {
        block("andesite_girder");
        block("andesite_girder_encased_shaft");
        block("asphalt_block");
        block("asphalt_slab");
        block("asphalt_stairs");
        block("basin_lid");
        block("bulk_fermenter");
        block("burner");
        block("canister");
        block("chemical_turret");
        block("chip_wood_beam");
        block("chip_wood_block");
        block("chip_wood_slab");
        block("chip_wood_stairs");
        block("distillation_tank");
        block("huge_diesel_engine");
        block("large_diesel_engine");
        block("oil_barrel");
        block("powered_engine_shaft");
        block("pumpjack_bearing");
        block("pumpjack_bearing_b");
        block("pumpjack_crank");
        block("pumpjack_head");
        block("pumpjack_hole");
        block("sheet_metal_panel");
    }

    private static void item(String path) {
        Item value = Registry.register(BuiltInRegistries.ITEM, id(path), new Item(new Item.Properties()));
        CONTENT.add(value);
    }

    private static void block(String path) {
        Block value = Registry.register(BuiltInRegistries.BLOCK, id(path),
                new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK).strength(2.0F, 6.0F)));
        Item blockItem = Registry.register(BuiltInRegistries.ITEM, id(path), new BlockItem(value, new Item.Properties()));
        CONTENT.add(blockItem);
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
