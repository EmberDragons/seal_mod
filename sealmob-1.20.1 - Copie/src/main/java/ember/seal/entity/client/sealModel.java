
package ember.seal.entity.client;

import ember.seal.entity.animation.ModAnimations;
import ember.seal.entity.custom.SealEntity;
import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;

public class sealModel<T extends SealEntity> extends SinglePartEntityModel<T> {
	private final ModelPart bone;
	private final ModelPart head;

	public sealModel(ModelPart root) {
		this.bone = root.getChild("bone");
		this.head = root.getChild("bone").getChild("body").getChild("head");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData bone = modelPartData.addChild("bone", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 24.0F, 0.0F));

		ModelPartData body = bone.addChild("body", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -4.0F, 0.0F));

		ModelPartData fl_paw = body.addChild("fl_paw", ModelPartBuilder.create(), ModelTransform.pivot(4.0F, -2.0F, -2.0F));

		ModelPartData cube_r1 = fl_paw.addChild("cube_r1", ModelPartBuilder.create().uv(32, 28).cuboid(-1.2F, -3.5F, -1.8F, 1.0F, 7.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(3.0F, 0.0F, 2.0F, -1.9199F, 0.5236F, -0.5411F));

		ModelPartData fr_paw = body.addChild("fr_paw", ModelPartBuilder.create(), ModelTransform.pivot(-4.0F, -2.0F, -2.0F));

		ModelPartData cube_r2 = fr_paw.addChild("cube_r2", ModelPartBuilder.create().uv(24, 28).cuboid(-0.7577F, -3.9797F, -1.4488F, 1.0F, 7.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(-2.0F, 0.0F, 2.0F, -1.9199F, -0.5236F, 0.5411F));

		ModelPartData tail = body.addChild("tail", ModelPartBuilder.create().uv(14, 28).cuboid(-0.1569F, -3.1572F, 5.9959F, 0.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 2.0F));

		ModelPartData fins = tail.addChild("fins", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -1.0F, 7.0F));

		ModelPartData r_fin_r1 = fins.addChild("r_fin_r1", ModelPartBuilder.create().uv(20, 18).cuboid(0.0F, -1.4019F, 1.2321F, 0.0F, 3.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(-0.1569F, -0.1572F, -1.0041F, 0.6109F, 0.0F, -1.5708F));

		ModelPartData l_fin_r1 = fins.addChild("l_fin_r1", ModelPartBuilder.create().uv(0, 26).cuboid(0.0F, -3.0F, -2.0F, 0.0F, 3.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(2.8431F, -0.1572F, 0.9959F, -0.5236F, 0.0F, -1.5708F));

		ModelPartData head = body.addChild("head", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, -1.0F, -5.0F));

		ModelPartData l_teeth_r1 = head.addChild("l_teeth_r1", ModelPartBuilder.create().uv(34, 14).cuboid(-1.0F, 0.3F, -0.05F, 1.0F, 1.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -1.0F, -4.0F, 0.2608F, -0.0226F, 0.0843F));

		ModelPartData r_teeth_r1 = head.addChild("r_teeth_r1", ModelPartBuilder.create().uv(35, 14).cuboid(-1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 0.0F, new Dilation(0.0F)), ModelTransform.of(1.1095F, 0.1797F, -3.7357F, 0.2608F, 0.0226F, -0.0843F));

		ModelPartData muse_r1 = head.addChild("muse_r1", ModelPartBuilder.create().uv(34, 18).cuboid(-1.0F, -2.0F, -4.0F, 2.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(22, 11).cuboid(-2.0F, -3.0F, -3.0F, 4.0F, 3.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -1.0F, 0.0F, 0.0873F, 0.0F, 0.0F));

		ModelPartData back = body.addChild("back", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData bone1 = back.addChild("bone1", ModelPartBuilder.create().uv(0, 11).cuboid(-4.0F, -4.1309F, -0.0029F, 8.0F, 4.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 1.0F, 1.0F));

		ModelPartData bone2 = back.addChild("bone2", ModelPartBuilder.create().uv(0, 18).cuboid(-3.0F, -2.1309F, 2.9971F, 6.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, -1.0F, 1.0F));

		ModelPartData bone3 = back.addChild("bone3", ModelPartBuilder.create().uv(28, 6).cuboid(-2.0F, -1.0F, 6.0F, 4.0F, 1.0F, 3.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 2.0F));

		ModelPartData body_center = body.addChild("body_center", ModelPartBuilder.create().uv(0, 0).cuboid(-4.0F, -4.0F, -5.0F, 8.0F, 5.0F, 6.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 0.0F, 0.0F));

		ModelPartData neck_r1 = body_center.addChild("neck_r1", ModelPartBuilder.create().uv(28, 0).cuboid(-2.0F, -2.0F, -1.0F, 4.0F, 3.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -2.0F, -5.0F, -0.829F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 64, 64);
	}


	@Override
	public void setAngles(SealEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.getPart().traverse().forEach(ModelPart::resetTransform);
		this.setHeadAngles(netHeadYaw, headPitch);

		this.animateMovement(ModAnimations.SWIM, limbSwing, limbSwingAmount, 2f, 2f);
		this.updateAnimation(entity.idleAnimationState, ModAnimations.IDLE, ageInTicks, 1f);
	}

	private void setHeadAngles(float headYaw, float headPitch) {
		headYaw = MathHelper.clamp(headYaw, -30.0F, 30.0F);
		headPitch = MathHelper.clamp(headPitch, -30.0F, 50.0F);

		this.head.yaw = headYaw*0.017453292F;
		this.head.pitch = headPitch*0.017453292F;
	}


	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		bone.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart getPart() {
		return bone;
	}
}