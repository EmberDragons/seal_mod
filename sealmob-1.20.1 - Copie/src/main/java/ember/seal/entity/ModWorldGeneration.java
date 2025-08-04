package ember.seal.entity;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.mob.WaterCreatureEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.world.Heightmap;
import net.minecraft.world.biome.BiomeKeys;

public class ModWorldGeneration {
    public static void generateModWorldGeneration() {
        BiomeModifications.addSpawn(
                BiomeSelectors.includeByKey(BiomeKeys.OCEAN, BiomeKeys.COLD_OCEAN, BiomeKeys.LUKEWARM_OCEAN, BiomeKeys.RIVER, BiomeKeys.FROZEN_RIVER),
                SpawnGroup.WATER_CREATURE,
                ModEnties.SEAL,
                8, // weight
                3, // min group size
                8  // max group size
        );


    }
}