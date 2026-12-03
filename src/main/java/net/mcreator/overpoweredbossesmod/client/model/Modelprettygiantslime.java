package net.mcreator.overpoweredbossesmod.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;

public class Modelprettygiantslime<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelprettygiantslime"), "main");
    public final ModelPart inner;
    public final ModelPart outer;

    public Modelprettygiantslime(ModelPart root) {
        this.inner = root.getChild("inner");
        this.outer = root.getChild("outer");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition inner = partdefinition.addOrReplaceChild("inner", CubeListBuilder.create().texOffs(0, 8000).addBox(-1500.0f, -3476.0f, -1500.0f, 3000.0f, 3000.0f, 3000.0f, new CubeDeformation(0.0f)).texOffs(16000, 0).addBox(-1650.0f, -2976.0f, -1750.0f, 1000.0f, 1000.0f, 1000.0f, new CubeDeformation(0.0f)).texOffs(16000, 2000).addBox(650.0f, -2976.0f, -1750.0f, 1000.0f, 1000.0f, 1000.0f, new CubeDeformation(0.0f)).texOffs(16000, 4000).addBox(0.0f, -1476.0f, -1750.0f, 500.0f, 500.0f, 500.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition outer = partdefinition.addOrReplaceChild("outer", CubeListBuilder.create().texOffs(0, 0).addBox(-2000.0f, -3976.0f, -2000.0f, 4000.0f, 4000.0f, 4000.0f, new CubeDeformation(0.0f)).texOffs(16000, 0).addBox(-1650.0f, -2976.0f, -1750.0f, 1000.0f, 1000.0f, 1000.0f, new CubeDeformation(0.0f)).texOffs(16000, 2000).addBox(650.0f, -2976.0f, -650.0f, 1000.0f, 1000.0f, 1000.0f, new CubeDeformation(0.0f)).texOffs(16000, 4000).addBox(0.0f, -1476.0f, -1750.0f, 500.0f, 500.0f, 500.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)32000, (int)16000);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.inner.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.outer.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

