package ember.seal.entity;

import ember.seal.SealMob;
import ember.seal.entity.custom.SealEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;


public class ModEnties {
    public static final EntityType<SealEntity> SEAL = Registry.register(Registries.ENTITY_TYPE,
            new Identifier(SealMob.MOD_ID, "seal"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, SealEntity::new)
                    .dimensions(EntityDimensions.fixed(1f,1f)).build());

}

