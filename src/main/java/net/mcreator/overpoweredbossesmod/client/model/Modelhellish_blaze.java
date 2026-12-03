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

public class Modelhellish_blaze<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelhellish_blaze"), "main");
    public final ModelPart upperBodyParts0;
    public final ModelPart upperBodyParts1;
    public final ModelPart upperBodyParts2;
    public final ModelPart upperBodyParts3;
    public final ModelPart upperBodyParts4;
    public final ModelPart upperBodyParts5;
    public final ModelPart upperBodyParts6;
    public final ModelPart upperBodyParts7;
    public final ModelPart upperBodyParts8;
    public final ModelPart upperBodyParts9;
    public final ModelPart upperBodyParts10;
    public final ModelPart upperBodyParts11;
    public final ModelPart head;

    public Modelhellish_blaze(ModelPart root) {
        this.upperBodyParts0 = root.getChild("upperBodyParts0");
        this.upperBodyParts1 = root.getChild("upperBodyParts1");
        this.upperBodyParts2 = root.getChild("upperBodyParts2");
        this.upperBodyParts3 = root.getChild("upperBodyParts3");
        this.upperBodyParts4 = root.getChild("upperBodyParts4");
        this.upperBodyParts5 = root.getChild("upperBodyParts5");
        this.upperBodyParts6 = root.getChild("upperBodyParts6");
        this.upperBodyParts7 = root.getChild("upperBodyParts7");
        this.upperBodyParts8 = root.getChild("upperBodyParts8");
        this.upperBodyParts9 = root.getChild("upperBodyParts9");
        this.upperBodyParts10 = root.getChild("upperBodyParts10");
        this.upperBodyParts11 = root.getChild("upperBodyParts11");
        this.head = root.getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition upperBodyParts0 = partdefinition.addOrReplaceChild("upperBodyParts0", CubeListBuilder.create().texOffs(0, 16000).addBox(8000.0f, 0.0f, -3000.0f, 2000.0f, 8000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-25976.0f, (float)0.0f));
        PartDefinition upperBodyParts1 = partdefinition.addOrReplaceChild("upperBodyParts1", CubeListBuilder.create().texOffs(0, 16000).addBox(-10000.0f, 0.0f, 1000.0f, 2000.0f, 8000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-25976.0f, (float)0.0f));
        PartDefinition upperBodyParts2 = partdefinition.addOrReplaceChild("upperBodyParts2", CubeListBuilder.create().texOffs(0, 16000).addBox(1000.0f, 0.0f, 8000.0f, 2000.0f, 8000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-25976.0f, (float)0.0f));
        PartDefinition upperBodyParts3 = partdefinition.addOrReplaceChild("upperBodyParts3", CubeListBuilder.create().texOffs(0, 16000).addBox(-3000.0f, 0.0f, -10000.0f, 2000.0f, 8000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-25976.0f, (float)0.0f));
        PartDefinition upperBodyParts4 = partdefinition.addOrReplaceChild("upperBodyParts4", CubeListBuilder.create().texOffs(0, 16000).addBox(5000.0f, 0.0f, 0.0f, 2000.0f, 8000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-17976.0f, (float)0.0f));
        PartDefinition upperBodyParts5 = partdefinition.addOrReplaceChild("upperBodyParts5", CubeListBuilder.create().texOffs(0, 16000).addBox(-7000.0f, 0.0f, -1000.0f, 2000.0f, 8000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-17976.0f, (float)0.0f));
        PartDefinition upperBodyParts6 = partdefinition.addOrReplaceChild("upperBodyParts6", CubeListBuilder.create().texOffs(0, 16000).addBox(-1000.0f, 0.0f, 5000.0f, 2000.0f, 8000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-17976.0f, (float)0.0f));
        PartDefinition upperBodyParts7 = partdefinition.addOrReplaceChild("upperBodyParts7", CubeListBuilder.create().texOffs(0, 16000).addBox(998.0f, 7992.0f, -7000.0f, 2.0f, 8.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-17976.0f, (float)0.0f));
        PartDefinition upperBodyParts8 = partdefinition.addOrReplaceChild("upperBodyParts8", CubeListBuilder.create().texOffs(0, 16000).addBox(3000.0f, 0.0f, 2000.0f, 2000.0f, 8000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-7976.0f, (float)0.0f));
        PartDefinition upperBodyParts9 = partdefinition.addOrReplaceChild("upperBodyParts9", CubeListBuilder.create().texOffs(0, 16000).addBox(-5000.0f, 0.0f, -4000.0f, 2000.0f, 8000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-7976.0f, (float)0.0f));
        PartDefinition upperBodyParts10 = partdefinition.addOrReplaceChild("upperBodyParts10", CubeListBuilder.create().texOffs(0, 16000).addBox(-4000.0f, 0.0f, 3000.0f, 2000.0f, 8000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-7976.0f, (float)0.0f));
        PartDefinition upperBodyParts11 = partdefinition.addOrReplaceChild("upperBodyParts11", CubeListBuilder.create().texOffs(0, 16000).addBox(2000.0f, 0.0f, -5000.0f, 2000.0f, 8000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-7976.0f, (float)0.0f));
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4000.0f, -4000.0f, -4000.0f, 8000.0f, 8000.0f, 8000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-23976.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64000, (int)32000);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.upperBodyParts0.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.upperBodyParts1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.upperBodyParts2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.upperBodyParts3.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.upperBodyParts4.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.upperBodyParts5.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.upperBodyParts6.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.upperBodyParts7.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.upperBodyParts8.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.upperBodyParts9.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.upperBodyParts10.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.upperBodyParts11.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.upperBodyParts10.yRot = ageInTicks / 20.0f;
        this.head.yRot = netHeadYaw / 57.295776f;
        this.head.xRot = headPitch / 57.295776f;
        this.upperBodyParts3.yRot = ageInTicks;
        this.upperBodyParts2.yRot = ageInTicks / 20.0f;
        this.upperBodyParts1.yRot = ageInTicks;
        this.upperBodyParts0.yRot = ageInTicks / 20.0f;
        this.upperBodyParts11.yRot = ageInTicks;
        this.upperBodyParts7.yRot = ageInTicks;
        this.upperBodyParts6.yRot = ageInTicks / 20.0f;
        this.upperBodyParts5.yRot = ageInTicks;
        this.upperBodyParts4.yRot = ageInTicks / 20.0f;
        this.upperBodyParts9.yRot = ageInTicks;
        this.upperBodyParts8.yRot = ageInTicks / 20.0f;
    }
}

