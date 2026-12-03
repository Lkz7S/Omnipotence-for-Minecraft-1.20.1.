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

public class Modeltheordinal<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modeltheordinal"), "main");
    public final ModelPart Head;
    public final ModelPart Body;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart RightLeg;
    public final ModelPart LeftLeg;
    public final ModelPart GiantCubes;

    public Modeltheordinal(ModelPart root) {
        this.Head = root.getChild("Head");
        this.Body = root.getChild("Body");
        this.RightArm = root.getChild("RightArm");
        this.LeftArm = root.getChild("LeftArm");
        this.RightLeg = root.getChild("RightLeg");
        this.LeftLeg = root.getChild("LeftLeg");
        this.GiantCubes = root.getChild("GiantCubes");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-4000.0f, -8000.0f, -4000.0f, 8000.0f, 8000.0f, 8000.0f, new CubeDeformation(0.0f)).texOffs(32000, 0).addBox(-4000.0f, -8000.0f, -4000.0f, 8000.0f, 8000.0f, 8000.0f, new CubeDeformation(500.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-23976.0f, (float)0.0f, (float)0.5236f, (float)0.0f, (float)0.0f));
        PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(16000, 16000).addBox(-4000.0f, 0.0f, -2000.0f, 8000.0f, 12000.0f, 4000.0f, new CubeDeformation(0.0f)).texOffs(16000, 32000).addBox(-4000.0f, 0.0f, -2000.0f, 8000.0f, 12000.0f, 4000.0f, new CubeDeformation(250.0f)), PartPose.offset((float)0.0f, (float)-23976.0f, (float)0.0f));
        PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(40000, 16000).addBox(-3000.0f, -2000.0f, -2000.0f, 4000.0f, 12000.0f, 4000.0f, new CubeDeformation(0.0f)).texOffs(40000, 32000).addBox(-3000.0f, -2000.0f, -2000.0f, 4000.0f, 12000.0f, 4000.0f, new CubeDeformation(250.0f)), PartPose.offsetAndRotation((float)-5000.0f, (float)-21976.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0873f));
        PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(32000, 48000).addBox(-1000.0f, -2000.0f, -2000.0f, 4000.0f, 12000.0f, 4000.0f, new CubeDeformation(0.0f)).texOffs(45800, 46900).addBox(-1300.25f, -2300.25f, -2249.75f, 4550.0f, 12550.0f, 4550.0f, new CubeDeformation(0.25f)), PartPose.offsetAndRotation((float)5000.0f, (float)-21976.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.1309f));
        PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(0, 16000).addBox(-2000.0f, 0.0f, -2000.0f, 4000.0f, 12000.0f, 4000.0f, new CubeDeformation(0.0f)).texOffs(0, 32000).addBox(-2000.0f, 0.0f, -2000.0f, 4000.0f, 12000.0f, 4000.0f, new CubeDeformation(250.0f)), PartPose.offsetAndRotation((float)-1900.0f, (float)-11976.0f, (float)0.0f, (float)-0.0053f, (float)0.0087f, (float)0.1305f));
        PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(16000, 48000).addBox(-2000.0f, 0.0f, -2000.0f, 4000.0f, 12000.0f, 4000.0f, new CubeDeformation(0.0f)).texOffs(0, 46900).addBox(-2000.0f, 0.0f, -2000.0f, 4000.0f, 12000.0f, 4000.0f, new CubeDeformation(250.0f)), PartPose.offsetAndRotation((float)1900.0f, (float)-11976.0f, (float)0.0f, (float)0.0063f, (float)-0.0079f, (float)-0.1305f));
        PartDefinition GiantCubes = partdefinition.addOrReplaceChild("GiantCubes", CubeListBuilder.create().texOffs(0, 0).addBox(-1000.0f, -1000.0f, -1000.0f, 2000.0f, 2000.0f, 2000.0f, new CubeDeformation(1.0E7f)).texOffs(0, 0).addBox(-1000.0f, -1000.0f, -1000.0f, 2000.0f, 2000.0f, 2000.0f, new CubeDeformation(1.0E8f)).texOffs(0, 0).addBox(-1000.0f, -1000.0f, -1000.0f, 2000.0f, 2000.0f, 2000.0f, new CubeDeformation(1.0E8f)).texOffs(0, 0).addBox(-1000.0f, -1000.0f, -1000.0f, 2000.0f, 2000.0f, 2000.0f, new CubeDeformation(1000000.0f)).texOffs(0, 0).addBox(-1000.0f, -1000.0f, -1000.0f, 2000.0f, 2000.0f, 2000.0f, new CubeDeformation(100000.0f)).texOffs(0, 0).addBox(-1000.0f, -1000.0f, -1000.0f, 2000.0f, 2000.0f, 2000.0f, new CubeDeformation(50000.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64000, (int)64000);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.RightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.LeftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.GiantCubes.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.RightArm.xRot = Mth.cos((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
        this.LeftLeg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * -1.0f * limbSwingAmount;
        this.GiantCubes.yRot = ageInTicks / 20.0f;
        this.Head.yRot = netHeadYaw / 57.295776f;
        this.Head.xRot = headPitch / 57.295776f;
        this.LeftArm.xRot = Mth.cos((float)(limbSwing * 0.6662f)) * limbSwingAmount;
        this.RightLeg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * 1.0f * limbSwingAmount;
    }
}

