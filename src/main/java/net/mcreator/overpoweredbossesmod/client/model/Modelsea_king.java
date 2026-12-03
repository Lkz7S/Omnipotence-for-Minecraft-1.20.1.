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

public class Modelsea_king<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelsea_king"), "main");
    public final ModelPart Body;
    public final ModelPart Head;
    public final ModelPart BottomTentacle1;
    public final ModelPart BottomTentacle2;
    public final ModelPart BottomTentacle3;
    public final ModelPart BottomTentacle4;
    public final ModelPart BottomTentacle5;
    public final ModelPart BottomTentacle6;
    public final ModelPart BottomTentacle7;
    public final ModelPart BottomTentacle8;
    public final ModelPart MiddleTentacle1;
    public final ModelPart MiddleTentacle2;
    public final ModelPart MiddleTentacle3;
    public final ModelPart MiddleTentacle4;

    public Modelsea_king(ModelPart root) {
        this.Body = root.getChild("Body");
        this.Head = root.getChild("Head");
        this.BottomTentacle1 = root.getChild("BottomTentacle1");
        this.BottomTentacle2 = root.getChild("BottomTentacle2");
        this.BottomTentacle3 = root.getChild("BottomTentacle3");
        this.BottomTentacle4 = root.getChild("BottomTentacle4");
        this.BottomTentacle5 = root.getChild("BottomTentacle5");
        this.BottomTentacle6 = root.getChild("BottomTentacle6");
        this.BottomTentacle7 = root.getChild("BottomTentacle7");
        this.BottomTentacle8 = root.getChild("BottomTentacle8");
        this.MiddleTentacle1 = root.getChild("MiddleTentacle1");
        this.MiddleTentacle2 = root.getChild("MiddleTentacle2");
        this.MiddleTentacle3 = root.getChild("MiddleTentacle3");
        this.MiddleTentacle4 = root.getChild("MiddleTentacle4");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(0, 0).addBox(-32.0f, -80.0f, -32.0f, 64.0f, 80.0f, 64.0f, new CubeDeformation(0.0f)).texOffs(0, 144).addBox(-25.0f, -120.0f, -25.0f, 50.0f, 40.0f, 50.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 454).addBox(-20.0f, -40.0f, -20.0f, 40.0f, 40.0f, 40.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-96.0f, (float)0.0f));
        PartDefinition BottomTentacle1 = partdefinition.addOrReplaceChild("BottomTentacle1", CubeListBuilder.create().texOffs(400, 444).addBox(-72.0f, -40.0f, -20.0f, 40.0f, 40.0f, 40.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition TentaclePart4_r1 = BottomTentacle1.addOrReplaceChild("TentaclePart4_r1", CubeListBuilder.create().texOffs(400, 284).addBox(-260.0f, 85.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.7854f));
        PartDefinition TentaclePart3_r1 = BottomTentacle1.addOrReplaceChild("TentaclePart3_r1", CubeListBuilder.create().texOffs(412, 0).addBox(-184.0f, 12.0f, -10.0f, 80.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.3927f));
        PartDefinition TentaclePart2_r1 = BottomTentacle1.addOrReplaceChild("TentaclePart2_r1", CubeListBuilder.create().texOffs(240, 554).addBox(-112.0f, -28.0f, -15.0f, 40.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0873f));
        PartDefinition BottomTentacle2 = partdefinition.addOrReplaceChild("BottomTentacle2", CubeListBuilder.create().texOffs(120, 414).addBox(-72.0f, -40.0f, -20.0f, 40.0f, 40.0f, 40.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)24.0f, (float)0.0f, (float)0.0f, (float)-1.5708f, (float)0.0f));
        PartDefinition TentaclePart5_r1 = BottomTentacle2.addOrReplaceChild("TentaclePart5_r1", CubeListBuilder.create().texOffs(400, 264).addBox(-260.0f, 85.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.7854f));
        PartDefinition TentaclePart4_r2 = BottomTentacle2.addOrReplaceChild("TentaclePart4_r2", CubeListBuilder.create().texOffs(400, 404).addBox(-184.0f, 12.0f, -10.0f, 80.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.3927f));
        PartDefinition TentaclePart3_r2 = BottomTentacle2.addOrReplaceChild("TentaclePart3_r2", CubeListBuilder.create().texOffs(0, 544).addBox(-112.0f, -28.0f, -15.0f, 40.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0873f));
        PartDefinition BottomTentacle3 = partdefinition.addOrReplaceChild("BottomTentacle3", CubeListBuilder.create().texOffs(280, 404).addBox(-72.0f, -40.0f, -20.0f, 40.0f, 40.0f, 40.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)24.0f, (float)0.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition TentaclePart6_r1 = BottomTentacle3.addOrReplaceChild("TentaclePart6_r1", CubeListBuilder.create().texOffs(360, 154).addBox(-260.0f, 85.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.7854f));
        PartDefinition TentaclePart5_r2 = BottomTentacle3.addOrReplaceChild("TentaclePart5_r2", CubeListBuilder.create().texOffs(400, 174).addBox(-184.0f, 12.0f, -10.0f, 80.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.3927f));
        PartDefinition TentaclePart4_r3 = BottomTentacle3.addOrReplaceChild("TentaclePart4_r3", CubeListBuilder.create().texOffs(500, 524).addBox(-112.0f, -28.0f, -15.0f, 40.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0873f));
        PartDefinition BottomTentacle4 = partdefinition.addOrReplaceChild("BottomTentacle4", CubeListBuilder.create().texOffs(0, 374).addBox(-72.0f, -40.0f, -20.0f, 40.0f, 40.0f, 40.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)24.0f, (float)0.0f, (float)0.0f, (float)-2.3562f, (float)0.0f));
        PartDefinition TentaclePart7_r1 = BottomTentacle4.addOrReplaceChild("TentaclePart7_r1", CubeListBuilder.create().texOffs(280, 344).addBox(-260.0f, 85.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.7854f));
        PartDefinition TentaclePart6_r2 = BottomTentacle4.addOrReplaceChild("TentaclePart6_r2", CubeListBuilder.create().texOffs(320, 364).addBox(-184.0f, 12.0f, -10.0f, 80.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.3927f));
        PartDefinition TentaclePart5_r3 = BottomTentacle4.addOrReplaceChild("TentaclePart5_r3", CubeListBuilder.create().texOffs(360, 524).addBox(-112.0f, -28.0f, -15.0f, 40.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0873f));
        PartDefinition BottomTentacle5 = partdefinition.addOrReplaceChild("BottomTentacle5", CubeListBuilder.create().texOffs(160, 334).addBox(-72.0f, -40.0f, -20.0f, 40.0f, 40.0f, 40.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)24.0f, (float)0.0f, (float)0.0f, (float)3.1416f, (float)0.0f));
        PartDefinition TentaclePart8_r1 = BottomTentacle5.addOrReplaceChild("TentaclePart8_r1", CubeListBuilder.create().texOffs(0, 314).addBox(-260.0f, 85.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.7854f));
        PartDefinition TentaclePart7_r2 = BottomTentacle5.addOrReplaceChild("TentaclePart7_r2", CubeListBuilder.create().texOffs(0, 334).addBox(-184.0f, 12.0f, -10.0f, 80.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.3927f));
        PartDefinition TentaclePart6_r3 = BottomTentacle5.addOrReplaceChild("TentaclePart6_r3", CubeListBuilder.create().texOffs(130, 514).addBox(-112.0f, -28.0f, -15.0f, 40.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0873f));
        PartDefinition BottomTentacle6 = partdefinition.addOrReplaceChild("BottomTentacle6", CubeListBuilder.create().texOffs(280, 264).addBox(-72.0f, -40.0f, -20.0f, 40.0f, 40.0f, 40.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)24.0f, (float)0.0f, (float)0.0f, (float)2.3562f, (float)0.0f));
        PartDefinition TentaclePart9_r1 = BottomTentacle6.addOrReplaceChild("TentaclePart9_r1", CubeListBuilder.create().texOffs(256, 120).addBox(-260.0f, 85.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.7854f));
        PartDefinition TentaclePart8_r2 = BottomTentacle6.addOrReplaceChild("TentaclePart8_r2", CubeListBuilder.create().texOffs(280, 224).addBox(-184.0f, 12.0f, -10.0f, 80.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.3927f));
        PartDefinition TentaclePart7_r3 = BottomTentacle6.addOrReplaceChild("TentaclePart7_r3", CubeListBuilder.create().texOffs(500, 304).addBox(-112.0f, -28.0f, -15.0f, 40.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0873f));
        PartDefinition BottomTentacle7 = partdefinition.addOrReplaceChild("BottomTentacle7", CubeListBuilder.create().texOffs(0, 234).addBox(-72.0f, -40.0f, -20.0f, 40.0f, 40.0f, 40.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)24.0f, (float)0.0f, (float)0.0f, (float)1.5708f, (float)0.0f));
        PartDefinition TentaclePart10_r1 = BottomTentacle7.addOrReplaceChild("TentaclePart10_r1", CubeListBuilder.create().texOffs(256, 60).addBox(-260.0f, 85.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.7854f));
        PartDefinition TentaclePart9_r2 = BottomTentacle7.addOrReplaceChild("TentaclePart9_r2", CubeListBuilder.create().texOffs(256, 80).addBox(-184.0f, 12.0f, -10.0f, 80.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.3927f));
        PartDefinition TentaclePart8_r3 = BottomTentacle7.addOrReplaceChild("TentaclePart8_r3", CubeListBuilder.create().texOffs(250, 484).addBox(-112.0f, -28.0f, -15.0f, 40.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0873f));
        PartDefinition BottomTentacle8 = partdefinition.addOrReplaceChild("BottomTentacle8", CubeListBuilder.create().texOffs(160, 224).addBox(-72.0f, -40.0f, -20.0f, 40.0f, 40.0f, 40.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)24.0f, (float)0.0f, (float)0.0f, (float)0.7854f, (float)0.0f));
        PartDefinition TentaclePart11_r1 = BottomTentacle8.addOrReplaceChild("TentaclePart11_r1", CubeListBuilder.create().texOffs(192, 40).addBox(-260.0f, 85.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.7854f));
        PartDefinition TentaclePart10_r2 = BottomTentacle8.addOrReplaceChild("TentaclePart10_r2", CubeListBuilder.create().texOffs(200, 184).addBox(-184.0f, 12.0f, -10.0f, 80.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.3927f));
        PartDefinition TentaclePart9_r3 = BottomTentacle8.addOrReplaceChild("TentaclePart9_r3", CubeListBuilder.create().texOffs(456, 50).addBox(-112.0f, -28.0f, -15.0f, 40.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0873f));
        PartDefinition MiddleTentacle1 = partdefinition.addOrReplaceChild("MiddleTentacle1", CubeListBuilder.create().texOffs(520, 444).addBox(-65.0f, -110.0f, -10.0f, 40.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition TentaclePart2_r2 = MiddleTentacle1.addOrReplaceChild("TentaclePart2_r2", CubeListBuilder.create().texOffs(192, 20).addBox(-186.0f, -84.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.2618f));
        PartDefinition MiddleTentacle2 = partdefinition.addOrReplaceChild("MiddleTentacle2", CubeListBuilder.create().texOffs(520, 364).addBox(-65.0f, -110.0f, -10.0f, 40.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)24.0f, (float)0.0f, (float)0.0f, (float)-1.5708f, (float)0.0f));
        PartDefinition TentaclePart3_r3 = MiddleTentacle2.addOrReplaceChild("TentaclePart3_r3", CubeListBuilder.create().texOffs(192, 0).addBox(-186.0f, -84.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.2618f));
        PartDefinition MiddleTentacle3 = partdefinition.addOrReplaceChild("MiddleTentacle3", CubeListBuilder.create().texOffs(480, 214).addBox(-65.0f, -110.0f, -10.0f, 40.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)24.0f, (float)0.0f, (float)0.0f, (float)3.1416f, (float)0.0f));
        PartDefinition TentaclePart4_r4 = MiddleTentacle3.addOrReplaceChild("TentaclePart4_r4", CubeListBuilder.create().texOffs(150, 164).addBox(-186.0f, -84.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.2618f));
        PartDefinition MiddleTentacle4 = partdefinition.addOrReplaceChild("MiddleTentacle4", CubeListBuilder.create().texOffs(476, 110).addBox(-65.0f, -110.0f, -10.0f, 40.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)24.0f, (float)0.0f, (float)0.0f, (float)1.5708f, (float)0.0f));
        PartDefinition TentaclePart5_r4 = MiddleTentacle4.addOrReplaceChild("TentaclePart5_r4", CubeListBuilder.create().texOffs(150, 144).addBox(-186.0f, -84.0f, -5.0f, 100.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.2618f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)640, (int)640);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.BottomTentacle1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.BottomTentacle2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.BottomTentacle3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.BottomTentacle4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.BottomTentacle5.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.BottomTentacle6.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.BottomTentacle7.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.BottomTentacle8.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.MiddleTentacle1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.MiddleTentacle2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.MiddleTentacle3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.MiddleTentacle4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.BottomTentacle5.yRot = Mth.cos((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
        this.BottomTentacle6.yRot = Mth.cos((float)(limbSwing * 0.6662f)) * limbSwingAmount;
        this.Head.yRot = netHeadYaw / 57.295776f;
        this.Head.xRot = headPitch / 57.295776f;
        this.BottomTentacle7.yRot = Mth.cos((float)(limbSwing * 1.0f)) * -1.0f * limbSwingAmount;
        this.MiddleTentacle4.zRot = Mth.cos((float)(limbSwing * 1.0f)) * -1.0f * limbSwingAmount;
        this.BottomTentacle8.yRot = Mth.cos((float)(limbSwing * 1.0f)) * 1.0f * limbSwingAmount;
        this.MiddleTentacle3.zRot = Mth.cos((float)(limbSwing * 0.6662f)) * limbSwingAmount;
        this.MiddleTentacle2.zRot = Mth.cos((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
        this.MiddleTentacle1.zRot = Mth.cos((float)(limbSwing * 1.0f)) * 1.0f * limbSwingAmount;
        this.BottomTentacle1.xRot = Mth.cos((float)(limbSwing * 0.6662f)) * limbSwingAmount;
        this.BottomTentacle2.xRot = Mth.cos((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
        this.BottomTentacle3.xRot = Mth.cos((float)(limbSwing * 1.0f)) * 1.0f * limbSwingAmount;
        this.BottomTentacle4.xRot = Mth.cos((float)(limbSwing * 1.0f)) * -1.0f * limbSwingAmount;
    }
}

