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

public class Modelstorm_creeper<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelstorm_creeper"), "main");
    public final ModelPart body;

    public Modelstorm_creeper(ModelPart root) {
        this.body = root.getChild("body");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(16000, 16000).addBox(-4000.0f, -18000.0f, -2000.0f, 8000.0f, 12000.0f, 4000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4000.0f, -8000.0f, -4000.0f, 8000.0f, 8000.0f, 8000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-18000.0f, (float)0.0f));
        PartDefinition leg0 = body.addOrReplaceChild("leg0", CubeListBuilder.create().texOffs(0, 16000).addBox(-3998.0f, -5994.0f, 1996.0f, 4000.0f, 6000.0f, 4000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-2.0f, (float)-6.0f, (float)4.0f));
        PartDefinition leg1 = body.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(0, 16000).addBox(-2.0f, -5994.0f, 1996.0f, 4000.0f, 6000.0f, 4000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)2.0f, (float)-6.0f, (float)4.0f));
        PartDefinition leg2 = body.addOrReplaceChild("leg2", CubeListBuilder.create().texOffs(0, 16000).addBox(-3998.0f, -5994.0f, -5996.0f, 4000.0f, 6000.0f, 4000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-2.0f, (float)-6.0f, (float)-4.0f));
        PartDefinition leg3 = body.addOrReplaceChild("leg3", CubeListBuilder.create().texOffs(0, 16000).addBox(-2.0f, -5994.0f, -5996.0f, 4000.0f, 6000.0f, 4000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)2.0f, (float)-6.0f, (float)-4.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64000, (int)32000);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }
}

