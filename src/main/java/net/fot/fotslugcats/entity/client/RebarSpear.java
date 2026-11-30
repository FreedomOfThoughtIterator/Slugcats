package net.fot.fotslugcats.entity.client;// Made with Blockbench 5.2.2
// Exported for Minecraft version 1.17 or later with Mojang mappings
// Paste this class into your mod and generate all required imports

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.fot.fotslugcats.FoTSlugcats;
import net.fot.fotslugcats.entity.custom.SpearProjectileEntity;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;

public class RebarSpear extends EntityModel<SpearProjectileEntity> {
	// This layer location should be baked with EntityRendererProvider.Context in the entity renderer and passed into this model's constructor
	public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(FoTSlugcats.MOD_ID, "rebarspear"), "main");
	private final ModelPart group;
	private final ModelPart group2;

	public RebarSpear(ModelPart root) {
		this.group = root.getChild("group");
		this.group2 = this.group.getChild("group2");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition group = partdefinition.addOrReplaceChild("group", CubeListBuilder.create().texOffs(12, 0).addBox(-1.0F, -9.0F, 0.0F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(8, 0).addBox(-1.0F, -11.0F, 1.0F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-2.0F, -13.0F, 1.0F, 1.0F, 15.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(4, 0).addBox(-2.0F, -12.0F, 0.0F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.0F, 3.0F, 1.0F, 0.0F, -1.5708F, -1.5708F));

		PartDefinition group2 = group.addOrReplaceChild("group2", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition cube_r1 = group2.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(4, 15).addBox(-1.0F, -7.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(12, 0).addBox(-1.0F, -15.0F, 1.0F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(12, 12).addBox(0.0F, -12.0F, 1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(8, 14).addBox(0.0F, -9.0F, 0.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -2.0F, 0.0F, 0.0F, 0.0F, -3.1416F));

		return LayerDefinition.create(meshdefinition, 32, 32);
	}

	@Override
	public void setupAnim(SpearProjectileEntity spearProjectileEntity, float v, float v1, float v2, float v3, float v4) {

	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, int color) {
		group.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
	}
}