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
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;

public class Modelthe_box_entity<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelthe_box_entity"), "main");
    public final ModelPart Head;
    public final ModelPart Body;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart RightLeg;
    public final ModelPart LeftLeg;
    public final ModelPart InnerBox;
    public final ModelPart OuterBox;

    public Modelthe_box_entity(ModelPart root) {
        this.Head = root.getChild("Head");
        this.Body = root.getChild("Body");
        this.RightArm = root.getChild("RightArm");
        this.LeftArm = root.getChild("LeftArm");
        this.RightLeg = root.getChild("RightLeg");
        this.LeftLeg = root.getChild("LeftLeg");
        this.InnerBox = root.getChild("InnerBox");
        this.OuterBox = root.getChild("OuterBox");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(32, 0).addBox(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-4.0f, -8.0f, -4.0f, 8.0f, 8.0f, 8.0f, new CubeDeformation(0.5f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(16, 16).addBox(-4.0f, 0.0f, -2.0f, 8.0f, 12.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(0, 32).addBox(-4.0f, 0.0f, -2.0f, 8.0f, 12.0f, 4.0f, new CubeDeformation(0.25f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(0, 16).addBox(-3.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(0, 48).addBox(-3.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.25f)), PartPose.offset((float)-5.0f, (float)2.0f, (float)0.0f));
        PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(16, 48).addBox(-1.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(48, 48).addBox(-1.0f, -2.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.25f)), PartPose.offset((float)5.0f, (float)2.0f, (float)0.0f));
        PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(16, 48).addBox(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(13, 67).addBox(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.25f)), PartPose.offset((float)-1.9f, (float)12.0f, (float)0.0f));
        PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(32, 48).addBox(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(48, 70).addBox(-2.0f, 0.0f, -2.0f, 4.0f, 12.0f, 4.0f, new CubeDeformation(0.25f)), PartPose.offset((float)1.9f, (float)12.0f, (float)0.0f));
        PartDefinition InnerBox = partdefinition.addOrReplaceChild("InnerBox", CubeListBuilder.create().texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(10.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(20.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(40.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(80.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(160.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(320.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(640.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(1280.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(2560.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(5120.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(10240.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(20480.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(40960.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(81920.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(163840.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(327680.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(655360.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(1310720.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(2621440.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(5342880.0f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(1.068576E7f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition OuterBox = partdefinition.addOrReplaceChild("OuterBox", CubeListBuilder.create().texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(1.0E13f)).texOffs(0, 96).addBox(-8.0f, -25.0f, -8.0f, 16.0f, 16.0f, 16.0f, new CubeDeformation(2.1267E38f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64, (int)128);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.InnerBox.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.OuterBox.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.RightArm.xRot = Mth.cos((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
        this.LeftLeg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * -1.0f * limbSwingAmount;
        this.Head.yRot = netHeadYaw / 57.295776f;
        this.Head.xRot = headPitch / 57.295776f;
        this.LeftArm.xRot = Mth.cos((float)(limbSwing * 0.6662f)) * limbSwingAmount;
        this.RightLeg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * 1.0f * limbSwingAmount;
        this.InnerBox.yRot = ageInTicks / 20.0f;
    }
}

