package com.jesz.createdieselgenerators.content.pumpjack;

import com.jesz.createdieselgenerators.world.OilReserveSavedData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;

/** Server-side oil extraction rules for the future pumpjack block entity. */
public final class PumpjackExtractionService {
    private PumpjackExtractionService() {}

    /**
     * Performs one completed pump stroke. The ratio is the absolute travel
     * ratio used by the upstream pumpjack (head position / bearing position).
     * The result is capped by the free space in the output tank.
     * Must only be called on the logical server.
     *
     * @return millibuckets actually extracted and available to insert
     */
    public static int pump(ServerLevel level, ChunkPos oilChunk, float headToBearingRatio,
                           boolean largeCrank, int freeTankSpaceMb) {
        if (freeTankSpaceMb <= 0 || !Float.isFinite(headToBearingRatio))
            return 0;
        float ratio = Math.max(0.0F, Math.min(1.0F, Math.abs(headToBearingRatio)));
        int requestedMb = (int) (1000.0F * ratio * (largeCrank ? 2.0F : 1.0F));
        requestedMb = Math.min(requestedMb, freeTankSpaceMb);
        if (requestedMb <= 0)
            return 0;
        return OilReserveSavedData.get(level).drain(level, oilChunk, requestedMb);
    }
}
