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

public class Modelgiantguardian<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelgiantguardian"), "main");
    public final ModelPart head;

    public Modelgiantguardian(ModelPart root) {
        this.head = root.getChild("head");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition head = partdefinition.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-6000.0f, -14000.0f, -8000.0f, 12000.0f, 12000.0f, 16000.0f, new CubeDeformation(0.0f)).texOffs(0, 28).addBox(-8000.0f, -14000.0f, -6000.0f, 2000.0f, 12000.0f, 12000.0f, new CubeDeformation(0.0f)).texOffs(0, 28).mirror().addBox(6000.0f, -14000.0f, -6000.0f, 2000.0f, 12000.0f, 12000.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(16, 40).mirror().addBox(-6000.0f, -16000.0f, -6000.0f, 12000.0f, 2000.0f, 12000.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(16, 40).mirror().addBox(-6000.0f, -2000.0f, -6000.0f, 12000.0f, 2000.0f, 12000.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition eye = head.addOrReplaceChild("eye", CubeListBuilder.create().texOffs(8, 0).addBox(-1000.0f, 15000.0f, -8250.0f, 2000.0f, 2000.0f, 1000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-24000.0f, (float)0.0f));
        PartDefinition tailpart0 = head.addOrReplaceChild("tailpart0", CubeListBuilder.create().texOffs(40, 0).addBox(-2000.0f, 14000.0f, 8000.0f, 4000.0f, 4000.0f, 8000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-24000.0f, (float)0.0f));
        PartDefinition tailpart1 = tailpart0.addOrReplaceChild("tailpart1", CubeListBuilder.create().texOffs(0, 54).addBox(-1500.0f, 14000.0f, 16000.0f, 3000.0f, 3000.0f, 7000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition tailpart2 = tailpart1.addOrReplaceChild("tailpart2", CubeListBuilder.create().texOffs(41, 32).addBox(-1000.0f, 14000.0f, 23000.0f, 2000.0f, 2000.0f, 6000.0f, new CubeDeformation(0.0f)).texOffs(25, 19).addBox(0.0f, 10500.0f, 26000.0f, 1000.0f, 9000.0f, 9000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition spikepart0 = head.addOrReplaceChild("spikepart0", CubeListBuilder.create().texOffs(0, 0).addBox(10250.0f, -4500.0f, -1000.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-24000.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.7854f));
        PartDefinition spikepart1 = head.addOrReplaceChild("spikepart1", CubeListBuilder.create().texOffs(0, 0).addBox(-12250.0f, -4500.0f, -1000.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-24000.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.7854f));
        PartDefinition spikepart2 = head.addOrReplaceChild("spikepart2", CubeListBuilder.create().texOffs(0, 0).addBox(-1000.0f, -4500.0f, -12250.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-24000.0f, (float)0.0f, (float)0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition spikepart3 = head.addOrReplaceChild("spikepart3", CubeListBuilder.create().texOffs(0, 0).addBox(-1000.0f, -4500.0f, 10500.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-24000.0f, (float)0.0f, (float)-0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition spikepart4 = head.addOrReplaceChild("spikepart4", CubeListBuilder.create().texOffs(0, 0).addBox(10250.0f, -27500.0f, -1000.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-24000.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)2.3562f));
        PartDefinition spikepart5 = head.addOrReplaceChild("spikepart5", CubeListBuilder.create().texOffs(0, 0).addBox(-12251.0f, -27500.0f, -1000.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)1.0f, (float)-24000.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-2.3562f));
        PartDefinition spikepart6 = head.addOrReplaceChild("spikepart6", CubeListBuilder.create().texOffs(0, 0).addBox(-1000.0f, -28500.0f, -12250.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-24000.0f, (float)0.0f, (float)2.3562f, (float)0.0f, (float)0.0f));
        PartDefinition spikepart7 = head.addOrReplaceChild("spikepart7", CubeListBuilder.create().texOffs(0, 0).addBox(0.0f, -27500.0f, 10250.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-24000.0f, (float)0.0f, (float)-2.3562f, (float)0.0f, (float)0.0f));
        PartDefinition spikepart8 = head.addOrReplaceChild("spikepart8", CubeListBuilder.create().texOffs(0, 0).addBox(-1000.0f, -17500.0f, -17000.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-24000.0f, (float)0.0f, (float)1.5708f, (float)-0.7854f, (float)0.0f));
        PartDefinition spikepart9 = head.addOrReplaceChild("spikepart9", CubeListBuilder.create().texOffs(0, 0).addBox(-1000.0f, -17500.0f, -17000.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-24000.0f, (float)0.0f, (float)1.5708f, (float)0.7854f, (float)0.0f));
        PartDefinition spikepart10 = head.addOrReplaceChild("spikepart10", CubeListBuilder.create().texOffs(0, 0).addBox(-1000.0f, -17500.0f, -17000.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-24000.0f, (float)0.0f, (float)1.5708f, (float)-2.3562f, (float)0.0f));
        PartDefinition spikepart11 = head.addOrReplaceChild("spikepart11", CubeListBuilder.create().texOffs(0, 0).addBox(-1000.0f, -17500.0f, -17000.0f, 2000.0f, 9000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-24000.0f, (float)0.0f, (float)1.5708f, (float)2.3562f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64000, (int)64000);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.head.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

