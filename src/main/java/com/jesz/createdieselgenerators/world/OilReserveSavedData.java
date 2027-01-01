package com.jesz.createdieselgenerators.world;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashMap;
import java.util.Map;

/**
 * Persistent per-chunk oil reserves. This is the Fabric/vanilla replacement
 * foundation for the upstream NeoForge OilChunksSavedData implementation.
 * Values are stored in millibuckets; Integer.MAX_VALUE represents infinity.
 */
public final class OilReserveSavedData extends SavedData {
    public static final String DATA_NAME = "createdieselgenerators_oil_reserves";
    public static final int INFINITE = Integer.MAX_VALUE;
    private static final String RESERVES_KEY = "OilReserves";

    private final Map<Long, Integer> reserves = new HashMap<>();

    private OilReserveSavedData() {}

    private static OilReserveSavedData load(CompoundTag tag, HolderLookup.Provider registries) {
        OilReserveSavedData data = new OilReserveSavedData();
        CompoundTag entries = tag.getCompound(RESERVES_KEY);
        for (String key : entries.getAllKeys()) {
            try {
                data.reserves.put(Long.parseLong(key), Math.max(0, entries.getInt(key)));
            } catch (NumberFormatException ignored) {
                // Ignore malformed entries rather than preventing the world from loading.
            }
        }
        return data;
    }

    public static OilReserveSavedData get(ServerLevel level) {
        SavedData.Factory<OilReserveSavedData> factory = new SavedData.Factory<>(
                OilReserveSavedData::new, OilReserveSavedData::load, null);
        return level.getDataStorage().computeIfAbsent(factory, DATA_NAME);
    }

    public int getOrCreate(ServerLevel level, ChunkPos chunkPos) {
        long key = chunkPos.toLong();
        Integer current = reserves.get(key);
        if (current != null)
            return current;

        int generated = generateReserve(level.getSeed(), chunkPos);
        reserves.put(key, generated);
        setDirty();
        return generated;
    }

    public int drain(ServerLevel level, ChunkPos chunkPos, int requestedMb) {
        if (requestedMb <= 0)
            return 0;
        int current = getOrCreate(level, chunkPos);
        if (current == INFINITE)
            return requestedMb;
        int extracted = Math.min(current, requestedMb);
        if (extracted > 0) {
            reserves.put(chunkPos.toLong(), current - extracted);
            setDirty();
        }
        return extracted;
    }

    public void set(ChunkPos chunkPos, int amountMb) {
        reserves.put(chunkPos.toLong(), Math.max(0, amountMb));
        setDirty();
    }

    private static int generateReserve(long worldSeed, ChunkPos pos) {
        long mixed = worldSeed
                ^ (pos.x * 341873128712L)
                ^ (pos.z * 132897987541L)
                ^ 0x5DEECE66DL;
        mixed ^= mixed >>> 33;
        mixed *= 0xff51afd7ed558ccdL;
        mixed ^= mixed >>> 33;
        // A deterministic 0–100,000 mB deposit. Biome weighting can be added
        // after the Fabric biome-generation hooks are wired in.
        return (int) Math.floorMod(mixed, 100_001L);
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        CompoundTag entries = new CompoundTag();
        reserves.forEach((key, amount) -> entries.putInt(Long.toString(key), amount));
        tag.put(RESERVES_KEY, entries);
        return tag;
    }
}
