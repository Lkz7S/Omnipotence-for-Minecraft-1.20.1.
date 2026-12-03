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

public class Modelelemental_god<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelelemental_god"), "main");
    public final ModelPart Head;
    public final ModelPart Body;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart RightLeg;
    public final ModelPart LeftLeg;
    public final ModelPart ElementalCubes;
    public final ModelPart ElementalCubes2;

    public Modelelemental_god(ModelPart root) {
        this.Head = root.getChild("Head");
        this.Body = root.getChild("Body");
        this.RightArm = root.getChild("RightArm");
        this.LeftArm = root.getChild("LeftArm");
        this.RightLeg = root.getChild("RightLeg");
        this.LeftLeg = root.getChild("LeftLeg");
        this.ElementalCubes = root.getChild("ElementalCubes");
        this.ElementalCubes2 = root.getChild("ElementalCubes2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition Head = partdefinition.addOrReplaceChild("Head", CubeListBuilder.create().texOffs(0, 0).addBox(-40.0f, -80.0f, -40.0f, 80.0f, 80.0f, 80.0f, new CubeDeformation(0.0f)).texOffs(320, 0).addBox(-40.0f, -80.0f, -40.0f, 80.0f, 80.0f, 80.0f, new CubeDeformation(0.5f)), PartPose.offset((float)0.0f, (float)-216.0f, (float)0.0f));
        PartDefinition Body = partdefinition.addOrReplaceChild("Body", CubeListBuilder.create().texOffs(160, 160).addBox(-40.0f, 0.0f, -20.0f, 80.0f, 120.0f, 40.0f, new CubeDeformation(0.0f)).texOffs(160, 320).addBox(-40.0f, 0.0f, -20.0f, 80.0f, 120.0f, 40.0f, new CubeDeformation(0.25f)), PartPose.offset((float)0.0f, (float)-216.0f, (float)0.0f));
        PartDefinition RightArm = partdefinition.addOrReplaceChild("RightArm", CubeListBuilder.create().texOffs(400, 160).addBox(-30.0f, -20.0f, -20.0f, 40.0f, 120.0f, 40.0f, new CubeDeformation(0.0f)).texOffs(400, 320).addBox(-30.0f, -20.0f, -20.0f, 40.0f, 120.0f, 40.0f, new CubeDeformation(0.25f)), PartPose.offset((float)-50.0f, (float)-196.0f, (float)0.0f));
        PartDefinition LeftArm = partdefinition.addOrReplaceChild("LeftArm", CubeListBuilder.create().texOffs(320, 480).addBox(-10.0f, -20.0f, -20.0f, 40.0f, 120.0f, 40.0f, new CubeDeformation(0.0f)).texOffs(480, 480).addBox(-10.0f, -20.0f, -20.0f, 40.0f, 120.0f, 40.0f, new CubeDeformation(0.25f)), PartPose.offset((float)50.0f, (float)-196.0f, (float)0.0f));
        PartDefinition RightLeg = partdefinition.addOrReplaceChild("RightLeg", CubeListBuilder.create().texOffs(0, 160).addBox(-20.0f, 0.0f, -20.0f, 40.0f, 120.0f, 40.0f, new CubeDeformation(0.0f)).texOffs(0, 320).addBox(-20.0f, 0.0f, -20.0f, 40.0f, 120.0f, 40.0f, new CubeDeformation(0.25f)), PartPose.offset((float)-19.0f, (float)-96.0f, (float)0.0f));
        PartDefinition LeftLeg = partdefinition.addOrReplaceChild("LeftLeg", CubeListBuilder.create().texOffs(16, 48).addBox(-20.0f, 0.0f, -20.0f, 40.0f, 120.0f, 40.0f, new CubeDeformation(0.0f)).texOffs(0, 48).addBox(-20.0f, 0.0f, -20.0f, 40.0f, 120.0f, 40.0f, new CubeDeformation(0.25f)), PartPose.offset((float)19.0f, (float)-96.0f, (float)0.0f));
        PartDefinition ElementalCubes = partdefinition.addOrReplaceChild("ElementalCubes", CubeListBuilder.create().texOffs(0, 697).addBox(-25.0f, -250.0f, 300.0f, 50.0f, 50.0f, 50.0f, new CubeDeformation(30.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition WaterCube = ElementalCubes.addOrReplaceChild("WaterCube", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition WaterCube_r1 = WaterCube.addOrReplaceChild("WaterCube_r1", CubeListBuilder.create().texOffs(440, 697).addBox(-25.0f, -250.0f, 300.0f, 50.0f, 50.0f, 50.0f, new CubeDeformation(30.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.2654f, (float)0.0f));
        PartDefinition LightningCube = ElementalCubes.addOrReplaceChild("LightningCube", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition LightningCube_r1 = LightningCube.addOrReplaceChild("LightningCube_r1", CubeListBuilder.create().texOffs(0, 862).addBox(-25.0f, -250.0f, 300.0f, 50.0f, 50.0f, 50.0f, new CubeDeformation(30.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.5307f, (float)0.0f));
        PartDefinition EarthCube = ElementalCubes.addOrReplaceChild("EarthCube", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition EarthCube_r1 = EarthCube.addOrReplaceChild("EarthCube_r1", CubeListBuilder.create().texOffs(440, 869).addBox(-25.0f, -250.0f, 300.0f, 50.0f, 50.0f, 50.0f, new CubeDeformation(30.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.5307f, (float)0.0f));
        PartDefinition WindCube = ElementalCubes.addOrReplaceChild("WindCube", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition WindCube_r1 = WindCube.addOrReplaceChild("WindCube_r1", CubeListBuilder.create().texOffs(0, 1052).addBox(-25.0f, -250.0f, 300.0f, 50.0f, 50.0f, 50.0f, new CubeDeformation(30.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.2654f, (float)0.0f));
        PartDefinition ElementalCubes2 = partdefinition.addOrReplaceChild("ElementalCubes2", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition FireCube_r1 = ElementalCubes2.addOrReplaceChild("FireCube_r1", CubeListBuilder.create().texOffs(0, 697).addBox(-25.0f, -200.0f, 150.0f, 50.0f, 50.0f, 50.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-1.2654f, (float)0.0f));
        PartDefinition WaterCube2 = ElementalCubes2.addOrReplaceChild("WaterCube2", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition WaterCube_r2 = WaterCube2.addOrReplaceChild("WaterCube_r2", CubeListBuilder.create().texOffs(440, 697).addBox(-25.0f, -200.0f, 150.0f, 50.0f, 50.0f, 50.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.5307f, (float)0.0f));
        PartDefinition LightningCube2 = ElementalCubes2.addOrReplaceChild("LightningCube2", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition LightningCube_r2 = LightningCube2.addOrReplaceChild("LightningCube_r2", CubeListBuilder.create().texOffs(0, 862).addBox(-25.0f, -200.0f, 150.0f, 50.0f, 50.0f, 50.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.5307f, (float)0.0f));
        PartDefinition EarthCube2 = ElementalCubes2.addOrReplaceChild("EarthCube2", CubeListBuilder.create(), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition EarthCube_r2 = EarthCube2.addOrReplaceChild("EarthCube_r2", CubeListBuilder.create().texOffs(440, 869).addBox(-25.0f, -200.0f, 150.0f, 50.0f, 50.0f, 50.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)1.2654f, (float)0.0f));
        PartDefinition WindCube2 = ElementalCubes2.addOrReplaceChild("WindCube2", CubeListBuilder.create().texOffs(0, 1052).addBox(-25.0f, -200.0f, 150.0f, 50.0f, 50.0f, 50.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)640, (int)1280);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, buffer, packedLight, packedOverlay);
        this.Body.render(poseStack, buffer, packedLight, packedOverlay);
        this.RightArm.render(poseStack, buffer, packedLight, packedOverlay);
        this.LeftArm.render(poseStack, buffer, packedLight, packedOverlay);
        this.RightLeg.render(poseStack, buffer, packedLight, packedOverlay);
        this.LeftLeg.render(poseStack, buffer, packedLight, packedOverlay);
        this.ElementalCubes.render(poseStack, buffer, packedLight, packedOverlay);
        this.ElementalCubes2.render(poseStack, buffer, packedLight, packedOverlay);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.ElementalCubes2.yRot = ageInTicks / 20.0f;
        this.RightArm.xRot = Mth.cos((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
        this.LeftLeg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * -1.0f * limbSwingAmount;
        this.Head.yRot = netHeadYaw / 57.295776f;
        this.Head.xRot = headPitch / 57.295776f;
        this.LeftArm.xRot = Mth.cos((float)(limbSwing * 0.6662f)) * limbSwingAmount;
        this.RightLeg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * 1.0f * limbSwingAmount;
        this.ElementalCubes.yRot = ageInTicks / 20.0f;
    }
}

