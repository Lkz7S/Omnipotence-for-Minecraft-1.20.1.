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

public class Modelskygoddragon<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelskygoddragon"), "main");
    public final ModelPart neck;
    public final ModelPart body;
    public final ModelPart wing;
    public final ModelPart wing1;
    public final ModelPart rearleg;
    public final ModelPart rearleg1;
    public final ModelPart frontleg;
    public final ModelPart frontleg1;
    public final ModelPart tail;

    public Modelskygoddragon(ModelPart root) {
        this.neck = root.getChild("neck");
        this.body = root.getChild("body");
        this.wing = root.getChild("wing");
        this.wing1 = root.getChild("wing1");
        this.rearleg = root.getChild("rearleg");
        this.rearleg1 = root.getChild("rearleg1");
        this.frontleg = root.getChild("frontleg");
        this.frontleg1 = root.getChild("frontleg1");
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition neck = partdefinition.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -30.568f, -43.3208f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -34.568f, -41.3208f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)-8.0f, (float)-0.9163f, (float)0.0f, (float)0.0f));
        PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -45.5689f, -20.8704f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -49.5689f, -18.8704f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)-10.0f, (float)0.6545f, (float)0.0f, (float)0.0f));
        PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -46.3619f, -2.7068f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -50.3619f, -0.7068f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)-10.0f, (float)0.4363f, (float)0.0f, (float)0.0f));
        PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -35.9656f, 18.3748f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -39.9656f, 20.3748f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)-10.0f, (float)0.5672f, (float)0.0f, (float)0.0f));
        PartDefinition neck5 = neck4.addOrReplaceChild("neck5", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -37.1739f, 16.9971f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -41.1739f, 18.9971f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)-10.0f, (float)-0.0436f, (float)0.0f, (float)0.0f));
        PartDefinition head = neck5.addOrReplaceChild("head", CubeListBuilder.create().texOffs(176, 44).addBox(-6.0f, -42.3619f, -22.7068f, 12.0f, 5.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(112, 30).addBox(-8.0f, -49.3619f, -8.7068f, 16.0f, 16.0f, 16.0f, new CubeDeformation(0.0f)).texOffs(0, 0).mirror().addBox(-5.0f, -53.3619f, -2.7068f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(112, 0).mirror().addBox(-5.0f, -44.3619f, -20.7068f, 2.0f, 2.0f, 4.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(0, 0).addBox(3.0f, -53.3619f, -2.7068f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)).texOffs(112, 0).addBox(3.0f, -44.3619f, -20.7068f, 2.0f, 2.0f, 4.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)-10.0f, (float)-0.5236f, (float)0.0f, (float)0.0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(176, 65).addBox(-6.0f, -36.3731f, 4.0f, 12.0f, 4.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)4.0f, (float)-13.0f, (float)0.3491f, (float)0.0f, (float)0.0f));
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-12.0f, -32.1739f, -42.9971f, 24.0f, 24.0f, 64.0f, new CubeDeformation(0.0f)).texOffs(220, 53).addBox(-1.0f, -38.1739f, -36.9971f, 2.0f, 6.0f, 12.0f, new CubeDeformation(0.0f)).texOffs(220, 53).addBox(-1.0f, -38.1739f, -16.9971f, 2.0f, 6.0f, 12.0f, new CubeDeformation(0.0f)).texOffs(220, 53).addBox(-1.0f, -38.1739f, 3.0029f, 2.0f, 6.0f, 12.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)4.0f, (float)8.0f, (float)-0.6981f, (float)0.0f, (float)0.0f));
        PartDefinition wing = partdefinition.addOrReplaceChild("wing", CubeListBuilder.create().texOffs(112, 88).addBox(-89.3208f, -29.568f, -4.0f, 56.0f, 8.0f, 8.0f, new CubeDeformation(0.0f)).texOffs(-56, 88).addBox(-89.3208f, -25.568f, 2.0f, 56.0f, 0.0f, 56.0f, new CubeDeformation(0.01f)), PartPose.offsetAndRotation((float)-12.0f, (float)5.0f, (float)2.0f, (float)0.0f, (float)0.0f, (float)0.9163f));
        PartDefinition wingtip = wing.addOrReplaceChild("wingtip", CubeListBuilder.create().texOffs(112, 136).addBox(-29.0029f, -34.1739f, 0.0f, 56.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)).texOffs(-56, 144).addBox(-29.0029f, -32.1739f, 4.0f, 56.0f, 0.0f, 56.0f, new CubeDeformation(0.01f)), PartPose.offsetAndRotation((float)-56.0f, (float)0.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)-1.6144f));
        PartDefinition wing1 = partdefinition.addOrReplaceChild("wing1", CubeListBuilder.create().texOffs(112, 88).mirror().addBox(34.4044f, -28.0902f, -4.0f, 56.0f, 8.0f, 8.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(-56, 88).mirror().addBox(34.4044f, -24.0902f, 2.0f, 56.0f, 0.0f, 56.0f, new CubeDeformation(0.01f)).mirror(false), PartPose.offsetAndRotation((float)12.0f, (float)5.0f, (float)2.0f, (float)0.0f, (float)0.0f, (float)-0.9599f));
        PartDefinition wingtip1 = wing1.addOrReplaceChild("wingtip1", CubeListBuilder.create().texOffs(112, 136).mirror().addBox(-34.4044f, -26.0902f, 0.0f, 56.0f, 4.0f, 4.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(-56, 144).mirror().addBox(-34.4044f, -24.0902f, 4.0f, 56.0f, 0.0f, 56.0f, new CubeDeformation(0.01f)).mirror(false), PartPose.offsetAndRotation((float)56.0f, (float)0.0f, (float)-2.0f, (float)0.0f, (float)0.0f, (float)1.9199f));
        PartDefinition rearleg = partdefinition.addOrReplaceChild("rearleg", CubeListBuilder.create().texOffs(0, 0).addBox(-8.0f, -9.4334f, -43.4224f, 16.0f, 32.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-16.0f, (float)32.0f, (float)13.0f, (float)-2.138f, (float)0.0f, (float)0.0f));
        PartDefinition rearlegtip = rearleg.addOrReplaceChild("rearlegtip", CubeListBuilder.create().texOffs(196, 0).addBox(-6.0f, -37.2545f, 12.3934f, 12.0f, 32.0f, 12.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)1.0f, (float)2.618f, (float)0.0f, (float)0.0f));
        PartDefinition rearfoot = rearlegtip.addOrReplaceChild("rearfoot", CubeListBuilder.create().texOffs(112, 0).addBox(-9.0f, -41.96f, -18.168f, 18.0f, 6.0f, 24.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)32.0f, (float)-2.0f, (float)-0.4363f, (float)0.0f, (float)0.0f));
        PartDefinition rearleg1 = partdefinition.addOrReplaceChild("rearleg1", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-8.0f, -9.4334f, -43.4224f, 16.0f, 32.0f, 16.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)16.0f, (float)32.0f, (float)13.0f, (float)-2.138f, (float)0.0f, (float)0.0f));
        PartDefinition rearlegtip1 = rearleg1.addOrReplaceChild("rearlegtip1", CubeListBuilder.create().texOffs(196, 0).mirror().addBox(-6.0f, -37.2545f, 12.3934f, 12.0f, 32.0f, 12.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)1.0f, (float)2.618f, (float)0.0f, (float)0.0f));
        PartDefinition rearfoot1 = rearlegtip1.addOrReplaceChild("rearfoot1", CubeListBuilder.create().texOffs(112, 0).mirror().addBox(-9.0f, -41.96f, -19.168f, 18.0f, 6.0f, 24.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)32.0f, (float)-1.0f, (float)-0.4363f, (float)0.0f, (float)0.0f));
        PartDefinition frontleg = partdefinition.addOrReplaceChild("frontleg", CubeListBuilder.create().texOffs(112, 104).addBox(-4.0f, -45.8402f, -0.3395f, 8.0f, 24.0f, 8.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-12.0f, (float)20.0f, (float)2.0f, (float)0.0873f, (float)0.0f, (float)0.0f));
        PartDefinition frontlegtip = frontleg.addOrReplaceChild("frontlegtip", CubeListBuilder.create().texOffs(226, 138).addBox(-3.0f, -41.5689f, -13.8704f, 6.0f, 24.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)20.0f, (float)0.0f, (float)-0.3491f, (float)0.0f, (float)0.0f));
        PartDefinition frontfoot = frontlegtip.addOrReplaceChild("frontfoot", CubeListBuilder.create().texOffs(144, 104).addBox(-4.0f, -41.96f, -10.168f, 8.0f, 4.0f, 16.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)22.0f, (float)0.0f, (float)0.3054f, (float)0.0f, (float)0.0f));
        PartDefinition frontleg1 = partdefinition.addOrReplaceChild("frontleg1", CubeListBuilder.create().texOffs(112, 104).mirror().addBox(-4.0f, -45.8402f, -0.3395f, 8.0f, 24.0f, 8.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)12.0f, (float)20.0f, (float)2.0f, (float)0.0873f, (float)0.0f, (float)0.0f));
        PartDefinition frontlegtip1 = frontleg1.addOrReplaceChild("frontlegtip1", CubeListBuilder.create().texOffs(226, 138).mirror().addBox(-3.0f, -41.5689f, -13.8704f, 6.0f, 24.0f, 6.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)20.0f, (float)0.0f, (float)-0.3491f, (float)0.0f, (float)0.0f));
        PartDefinition frontfoot1 = frontlegtip1.addOrReplaceChild("frontfoot1", CubeListBuilder.create().texOffs(144, 104).mirror().addBox(-4.0f, -41.96f, -10.168f, 8.0f, 4.0f, 16.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)22.0f, (float)0.0f, (float)0.3054f, (float)0.0f, (float)0.0f));
        PartDefinition tail = partdefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)1.0f, (float)41.0f));
        PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)-0.2256f, (float)0.2555f, (float)-0.0579f));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)-0.0928f, (float)-0.3477f, (float)0.0317f));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)-0.2281f, (float)-0.2179f, (float)0.0064f));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)-0.3361f, (float)0.2071f, (float)0.532f));
        PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.3237f, (float)0.3323f, (float)0.109f));
        PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.6222f, (float)-0.1782f, (float)-0.1265f));
        PartDefinition tail8 = tail7.addOrReplaceChild("tail8", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.0f, (float)-0.1745f, (float)0.0f));
        PartDefinition tail9 = tail8.addOrReplaceChild("tail9", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.0f, (float)0.4363f, (float)0.0f));
        PartDefinition tail10 = tail9.addOrReplaceChild("tail10", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.0f, (float)0.6109f, (float)0.0f));
        PartDefinition tail11 = tail10.addOrReplaceChild("tail11", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.0f, (float)-0.48f, (float)0.0f));
        PartDefinition tail12 = tail11.addOrReplaceChild("tail12", CubeListBuilder.create().texOffs(192, 104).addBox(-5.0f, -10.0f, 0.0f, 10.0f, 10.0f, 10.0f, new CubeDeformation(0.0f)).texOffs(48, 0).addBox(-1.0f, -14.0f, 2.0f, 2.0f, 4.0f, 6.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.0f, (float)-0.7418f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)256, (int)256);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.neck.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.wing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.wing1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.rearleg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.rearleg1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.frontleg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.frontleg1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.tail.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

