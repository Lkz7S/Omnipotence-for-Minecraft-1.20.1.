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

public class Modelwitherzilla<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelwitherzilla"), "main");
    public final ModelPart upperBodyPart1;

    public Modelwitherzilla(ModelPart root) {
        this.upperBodyPart1 = root.getChild("upperBodyPart1");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition upperBodyPart1 = partdefinition.addOrReplaceChild("upperBodyPart1", CubeListBuilder.create().texOffs(0, 16000).addBox(-10000.0f, -20100.0f, -500.0f, 20000.0f, 3000.0f, 3000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition upperBodyPart2 = upperBodyPart1.addOrReplaceChild("upperBodyPart2", CubeListBuilder.create().texOffs(0, 22000).addBox(-1998.0f, -17082.9f, -499.5f, 3000.0f, 10000.0f, 3000.0f, new CubeDeformation(0.0f)).texOffs(24000, 22000).addBox(-5998.0f, -15582.9f, 0.5f, 11000.0f, 2000.0f, 2000.0f, new CubeDeformation(0.0f)).texOffs(25000, 22000).addBox(-5998.0f, -13082.9f, 0.5f, 11000.0f, 2000.0f, 2000.0f, new CubeDeformation(0.0f)).texOffs(24000, 22000).addBox(-5998.0f, -10582.9f, 0.5f, 11000.0f, 2000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-2.0f, (float)-17.1f, (float)-0.5f));
        PartDefinition upperBodyPart3 = upperBodyPart2.addOrReplaceChild("upperBodyPart3", CubeListBuilder.create().texOffs(12000, 22000).addBox(-2000.0f, 0.0f, 0.0f, 3000.0f, 6000.0f, 3000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)2.0f, (float)-6982.9f, (float)0.5f, (float)0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition head1 = upperBodyPart1.addOrReplaceChild("head1", CubeListBuilder.create().texOffs(0, 0).addBox(-4000.0f, -8000.0f, -4000.0f, 8000.0f, 8000.0f, 8000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-20000.0f, (float)0.0f, (float)0.5672f, (float)0.0f, (float)0.0f));
        PartDefinition head2 = upperBodyPart1.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(32000, 0).addBox(-3000.0f, -6000.0f, -3000.0f, 6000.0f, 6000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-9000.0f, (float)-18000.0f, (float)-1000.0f, (float)0.5672f, (float)0.0f, (float)0.0f));
        PartDefinition head3 = upperBodyPart1.addOrReplaceChild("head3", CubeListBuilder.create().texOffs(32000, 0).addBox(-3000.0f, -6000.0f, -3000.0f, 6000.0f, 6000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)9000.0f, (float)-18000.0f, (float)-1000.0f, (float)0.5672f, (float)0.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64000, (int)64000);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.upperBodyPart1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

