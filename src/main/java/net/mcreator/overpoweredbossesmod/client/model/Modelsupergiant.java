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

public class Modelsupergiant<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelsupergiant"), "main");
    public final ModelPart Head;
    public final ModelPart Body;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart RightLeg;
    public final ModelPart LeftLeg;

    public Modelsupergiant(ModelPart root) {
        this.Head = root.getChild("Head");
        this.Body = root.getChild("Body");
        this.RightArm = root.getChild("RightArm");
        this.LeftArm = root.getChild("LeftArm");
        this.RightLeg = root.getChild("RightLeg");
        this.LeftLeg = root.getChild("LeftLeg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-400.0f, -800.0f, -400.0f, 800.0f, 800.0f, 800.0f, new CubeDeformation(0.0f)).texOffs(3200, 0).addBox(-400.0f, -800.0f, -400.0f, 800.0f, 800.0f, 800.0f, new CubeDeformation(50.0f)), PartPose.offset((float)0.0f, (float)-2376.0f, (float)0.0f));
        PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(1600, 1600).addBox(-400.0f, 0.0f, -200.0f, 800.0f, 1200.0f, 400.0f, new CubeDeformation(0.0f)).texOffs(1600, 3200).addBox(-400.0f, 0.0f, -200.0f, 800.0f, 1200.0f, 400.0f, new CubeDeformation(25.0f)), PartPose.offset((float)0.0f, (float)-2376.0f, (float)0.0f));
        PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(1600, 4800).addBox(900.0f, -200.0f, -200.0f, 400.0f, 1200.0f, 400.0f, new CubeDeformation(0.0f)).texOffs(1600, 3200).addBox(900.0f, -200.0f, -200.0f, 400.0f, 1200.0f, 400.0f, new CubeDeformation(25.0f)), PartPose.offset((float)-500.0f, (float)-2176.0f, (float)0.0f));
        PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(4000, 1600).addBox(-1300.0f, -200.0f, -200.0f, 400.0f, 1200.0f, 400.0f, new CubeDeformation(0.0f)).texOffs(4000, 3200).addBox(-1300.0f, -200.0f, -200.0f, 400.0f, 1200.0f, 400.0f, new CubeDeformation(25.0f)), PartPose.offset((float)500.0f, (float)-2176.0f, (float)0.0f));
        PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(0, 1600).addBox(-220.0f, 0.0f, -200.0f, 400.0f, 1200.0f, 400.0f, new CubeDeformation(0.0f)).texOffs(0, 3200).addBox(-199.0f, 0.0f, -200.0f, 400.0f, 1200.0f, 400.0f, new CubeDeformation(25.0f)), PartPose.offset((float)-190.0f, (float)-1176.0f, (float)0.0f));
        PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(1600, 4800).addBox(-210.0f, 0.0f, -200.0f, 400.0f, 1200.0f, 400.0f, new CubeDeformation(0.0f)).texOffs(0, 4800).addBox(-190.0f, 0.0f, -200.0f, 400.0f, 1200.0f, 400.0f, new CubeDeformation(0.25f)), PartPose.offset((float)190.0f, (float)-1176.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)6400, (int)6400);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, buffer, packedLight, packedOverlay);
        this.Body.render(poseStack, buffer, packedLight, packedOverlay);
        this.RightArm.render(poseStack, buffer, packedLight, packedOverlay);
        this.LeftArm.render(poseStack, buffer, packedLight, packedOverlay);
        this.RightLeg.render(poseStack, buffer, packedLight, packedOverlay);
        this.LeftLeg.render(poseStack, buffer, packedLight, packedOverlay);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.RightArm.xRot = Mth.cos((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
        this.LeftLeg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * -1.0f * limbSwingAmount;
        this.Head.yRot = netHeadYaw / 57.295776f;
        this.Head.xRot = headPitch / 57.295776f;
        this.LeftArm.xRot = Mth.cos((float)(limbSwing * 0.6662f)) * limbSwingAmount;
        this.RightLeg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * 1.0f * limbSwingAmount;
    }
}

