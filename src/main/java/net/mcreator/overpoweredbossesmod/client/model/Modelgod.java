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

public class Modelgod<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelgod"), "main");
    public final ModelPart Head;
    public final ModelPart Body;
    public final ModelPart RightArm;
    public final ModelPart LeftArm;
    public final ModelPart RightLeg;
    public final ModelPart LeftLeg;
    public final ModelPart FloatingCubes1;
    public final ModelPart FloatingCubes2;
    public final ModelPart FloatingCubes3;
    public final ModelPart FloatingCubes4;
    public final ModelPart FloatingCubes5;
    public final ModelPart FloatingCubes6;
    public final ModelPart FloatingCubes7;
    public final ModelPart FloatingCubes8;
    public final ModelPart FloatingCubes9;
    public final ModelPart FloatingCubes10;
    public final ModelPart FloatingCubes11;
    public final ModelPart FloatingCubes12;

    public Modelgod(ModelPart root) {
        this.Head = root.getChild("Head");
        this.Body = root.getChild("Body");
        this.RightArm = root.getChild("RightArm");
        this.LeftArm = root.getChild("LeftArm");
        this.RightLeg = root.getChild("RightLeg");
        this.LeftLeg = root.getChild("LeftLeg");
        this.FloatingCubes1 = root.getChild("FloatingCubes1");
        this.FloatingCubes2 = root.getChild("FloatingCubes2");
        this.FloatingCubes3 = root.getChild("FloatingCubes3");
        this.FloatingCubes4 = root.getChild("FloatingCubes4");
        this.FloatingCubes5 = root.getChild("FloatingCubes5");
        this.FloatingCubes6 = root.getChild("FloatingCubes6");
        this.FloatingCubes7 = root.getChild("FloatingCubes7");
        this.FloatingCubes8 = root.getChild("FloatingCubes8");
        this.FloatingCubes9 = root.getChild("FloatingCubes9");
        this.FloatingCubes10 = root.getChild("FloatingCubes10");
        this.FloatingCubes11 = root.getChild("FloatingCubes11");
        this.FloatingCubes12 = root.getChild("FloatingCubes12");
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
        PartDefinition FloatingCubes1 = partdefinition.addOrReplaceChild("FloatingCubes1", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, 200.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-230.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)24.0f, (float)0.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition cube_r1 = FloatingCubes1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, -230.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r2 = FloatingCubes1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 0).addBox(200.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition FloatingCubes2 = partdefinition.addOrReplaceChild("FloatingCubes2", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, 400.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)).texOffs(0, 0).addBox(-430.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)), PartPose.offset((float)0.0f, (float)-160.0f, (float)0.0f));
        PartDefinition cube_r3 = FloatingCubes2.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, -430.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r4 = FloatingCubes2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 0).addBox(400.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition FloatingCubes3 = partdefinition.addOrReplaceChild("FloatingCubes3", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, 200.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-230.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-109.0f, (float)0.0f, (float)0.0f, (float)-0.3927f, (float)0.0f));
        PartDefinition cube_r5 = FloatingCubes3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, -230.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r6 = FloatingCubes3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 0).addBox(200.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition FloatingCubes4 = partdefinition.addOrReplaceChild("FloatingCubes4", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, 200.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-230.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)166.0f, (float)0.0f));
        PartDefinition cube_r7 = FloatingCubes4.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, -230.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r8 = FloatingCubes4.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(0, 0).addBox(200.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition FloatingCubes5 = partdefinition.addOrReplaceChild("FloatingCubes5", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, 200.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-230.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)369.0f, (float)0.0f, (float)0.0f, (float)-1.1781f, (float)0.0f));
        PartDefinition cube_r9 = FloatingCubes5.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, -230.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r10 = FloatingCubes5.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(0, 0).addBox(200.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition FloatingCubes6 = partdefinition.addOrReplaceChild("FloatingCubes6", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, 200.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-230.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-277.0f, (float)0.0f, (float)0.0f, (float)-0.7854f, (float)0.0f));
        PartDefinition cube_r11 = FloatingCubes6.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, -230.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r12 = FloatingCubes6.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(0, 0).addBox(200.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition FloatingCubes7 = partdefinition.addOrReplaceChild("FloatingCubes7", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, 200.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-230.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-459.0f, (float)0.0f, (float)0.0f, (float)-0.3927f, (float)0.0f));
        PartDefinition cube_r13 = FloatingCubes7.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, -230.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r14 = FloatingCubes7.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 0).addBox(200.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition FloatingCubes8 = partdefinition.addOrReplaceChild("FloatingCubes8", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, 400.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)).texOffs(0, 0).addBox(-430.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)), PartPose.offset((float)0.0f, (float)-577.0f, (float)0.0f));
        PartDefinition cube_r15 = FloatingCubes8.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, -430.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r16 = FloatingCubes8.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(0, 0).addBox(400.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition FloatingCubes9 = partdefinition.addOrReplaceChild("FloatingCubes9", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, 400.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)).texOffs(0, 0).addBox(-430.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)), PartPose.offset((float)0.0f, (float)314.0f, (float)0.0f));
        PartDefinition cube_r17 = FloatingCubes9.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(0, 0).addBox(-15.0f, -130.0f, -430.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r18 = FloatingCubes9.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(0, 0).addBox(400.0f, -130.0f, -15.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(20.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition FloatingCubes10 = partdefinition.addOrReplaceChild("FloatingCubes10", CubeListBuilder.create().texOffs(0, 0).addBox(120.0f, 1580.0f, 4000.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)).texOffs(0, 0).addBox(-4030.0f, 1580.0f, -150.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)), PartPose.offset((float)0.0f, (float)314.0f, (float)0.0f));
        PartDefinition cube_r19 = FloatingCubes10.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(0, 0).addBox(120.0f, 1580.0f, -4300.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r20 = FloatingCubes10.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(0, 0).addBox(4270.0f, 1580.0f, -150.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition FloatingCubes11 = partdefinition.addOrReplaceChild("FloatingCubes11", CubeListBuilder.create().texOffs(0, 0).addBox(120.0f, 1580.0f, 4000.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)).texOffs(0, 0).addBox(-4030.0f, 1580.0f, -150.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)), PartPose.offset((float)0.0f, (float)-1665.0f, (float)0.0f));
        PartDefinition cube_r21 = FloatingCubes11.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(0, 0).addBox(120.0f, 1580.0f, -4300.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r22 = FloatingCubes11.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(0, 0).addBox(4270.0f, 1580.0f, -150.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition FloatingCubes12 = partdefinition.addOrReplaceChild("FloatingCubes12", CubeListBuilder.create().texOffs(0, 0).addBox(120.0f, 1580.0f, 4000.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)).texOffs(0, 0).addBox(-4030.0f, 1580.0f, -150.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)), PartPose.offset((float)0.0f, (float)-3683.0f, (float)0.0f));
        PartDefinition cube_r23 = FloatingCubes12.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(0, 0).addBox(120.0f, 1580.0f, -4300.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition cube_r24 = FloatingCubes12.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(0, 0).addBox(4270.0f, 1580.0f, -150.0f, 30.0f, 30.0f, 30.0f, new CubeDeformation(200.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)640, (int)640);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer buffer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Head.render(poseStack, buffer, packedLight, packedOverlay);
        this.Body.render(poseStack, buffer, packedLight, packedOverlay);
        this.RightArm.render(poseStack, buffer, packedLight, packedOverlay);
        this.LeftArm.render(poseStack, buffer, packedLight, packedOverlay);
        this.RightLeg.render(poseStack, buffer, packedLight, packedOverlay);
        this.LeftLeg.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes1.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes2.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes3.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes4.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes5.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes6.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes7.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes8.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes9.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes10.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes11.render(poseStack, buffer, packedLight, packedOverlay);
        this.FloatingCubes12.render(poseStack, buffer, packedLight, packedOverlay);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.RightArm.xRot = Mth.cos((float)(limbSwing * 0.6662f + (float)Math.PI)) * limbSwingAmount;
        this.LeftLeg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * -1.0f * limbSwingAmount;
        this.Head.yRot = netHeadYaw / 57.295776f;
        this.Head.xRot = headPitch / 57.295776f;
        this.FloatingCubes9.yRot = ageInTicks;
        this.FloatingCubes8.yRot = ageInTicks / 20.0f;
        this.FloatingCubes1.yRot = ageInTicks;
        this.FloatingCubes3.yRot = ageInTicks;
        this.LeftArm.xRot = Mth.cos((float)(limbSwing * 0.6662f)) * limbSwingAmount;
        this.RightLeg.xRot = Mth.cos((float)(limbSwing * 1.0f)) * 1.0f * limbSwingAmount;
        this.FloatingCubes2.yRot = ageInTicks / 20.0f;
        this.FloatingCubes5.yRot = ageInTicks;
        this.FloatingCubes12.yRot = ageInTicks / 20.0f;
        this.FloatingCubes4.yRot = ageInTicks / 20.0f;
        this.FloatingCubes11.yRot = ageInTicks;
        this.FloatingCubes7.yRot = ageInTicks;
        this.FloatingCubes6.yRot = ageInTicks / 20.0f;
        this.FloatingCubes10.yRot = ageInTicks / 20.0f;
    }
}

