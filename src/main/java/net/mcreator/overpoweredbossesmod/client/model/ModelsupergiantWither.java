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

public class ModelsupergiantWither<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelsupergiant_wither"), "main");
    public final ModelPart upperBodyPart1;

    public ModelsupergiantWither(ModelPart root) {
        this.upperBodyPart1 = root.getChild("upperBodyPart1");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition upperBodyPart1 = partdefinition.addOrReplaceChild("upperBodyPart1", CubeListBuilder.create().texOffs(0, 1600).addBox(-1000.0f, -2010.0f, -50.0f, 2000.0f, 300.0f, 300.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition upperBodyPart2 = upperBodyPart1.addOrReplaceChild("upperBodyPart2", CubeListBuilder.create().texOffs(0, 2200).addBox(0.0f, 0.0f, 0.0f, 300.0f, 1000.0f, 300.0f, new CubeDeformation(0.0f)).texOffs(2400, 2200).addBox(-400.0f, 150.0f, 50.0f, 1100.0f, 200.0f, 200.0f, new CubeDeformation(0.0f)).texOffs(2400, 2200).addBox(-400.0f, 400.0f, 50.0f, 1100.0f, 200.0f, 200.0f, new CubeDeformation(0.0f)).texOffs(2400, 2200).addBox(-400.0f, 650.0f, 50.0f, 1100.0f, 200.0f, 200.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-200.0f, (float)-1710.0f, (float)-50.0f));
        PartDefinition upperBodyPart3 = upperBodyPart2.addOrReplaceChild("upperBodyPart3", CubeListBuilder.create().texOffs(120, 2200).addBox(-200.0f, 0.0f, 0.0f, 300.0f, 600.0f, 300.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)200.0f, (float)1010.0f, (float)50.0f, (float)0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition head1 = upperBodyPart1.addOrReplaceChild("head1", CubeListBuilder.create().texOffs(0, 0).addBox(-400.0f, -800.0f, -400.0f, 800.0f, 800.0f, 800.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-2000.0f, (float)0.0f));
        PartDefinition head2 = upperBodyPart1.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(3200, 0).addBox(-300.0f, -600.0f, -300.0f, 600.0f, 600.0f, 600.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-900.0f, (float)-1800.0f, (float)-100.0f));
        PartDefinition head3 = upperBodyPart1.addOrReplaceChild("head3", CubeListBuilder.create().texOffs(3200, 0).addBox(-300.0f, -600.0f, -300.0f, 600.0f, 600.0f, 600.0f, new CubeDeformation(0.0f)), PartPose.offset((float)900.0f, (float)-1800.0f, (float)-100.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)6400, (int)6400);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.upperBodyPart1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

