package ember.seal;

import ember.seal.entity.ModEnties;
import ember.seal.entity.client.ModModelLayers;
import ember.seal.entity.client.SealRenderer;
import ember.seal.entity.client.sealModel;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class SealMobClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        EntityRendererRegistry.register(ModEnties.SEAL, SealRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.SEAL, sealModel::getTexturedModelData);
    }
}
