package ember.seal.entity.client;


import ember.seal.SealMob;
import ember.seal.entity.custom.SealEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class SealRenderer extends MobEntityRenderer<SealEntity,sealModel<SealEntity>> {
    private static final Identifier TEXTURE = new Identifier(SealMob.MOD_ID, "textures/entity/seal_texture.png");


    public SealRenderer(EntityRendererFactory.Context context) {
        super(context, new sealModel<>(context.getPart(ModModelLayers.SEAL)), 0.6F);
    }

    @Override
    public Identifier getTexture(SealEntity entity) {
        return TEXTURE;
    }

    @Override
    public void render(SealEntity mobEntity, float f, float g, MatrixStack matrixStack,
                       VertexConsumerProvider vertexConsumerProvider, int i) {
        if (mobEntity.isBaby()) {
            matrixStack.scale(0.7F, 0.7F, 0.7F);
        }
        else {
            matrixStack.scale(mobEntity.size.x, mobEntity.size.y, mobEntity.size.z);
        }

        super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }
}
