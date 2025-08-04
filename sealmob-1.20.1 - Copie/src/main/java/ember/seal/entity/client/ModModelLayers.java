package ember.seal.entity.client;

import ember.seal.SealMob;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class ModModelLayers {
    public static final EntityModelLayer SEAL =
            new EntityModelLayer(new Identifier(SealMob.MOD_ID, "seal"), "main");
}
