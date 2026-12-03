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

public class ModelgiantWither<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelgiant_wither"), "main");
    public final ModelPart upperBodyPart1;

    public ModelgiantWither(ModelPart root) {
        this.upperBodyPart1 = root.getChild("upperBodyPart1");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition upperBodyPart1 = partdefinition.addOrReplaceChild("upperBodyPart1", CubeListBuilder.create().texOffs(0, 160).addBox(-100.0f, -201.0f, -5.0f, 200.0f, 30.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition upperBodyPart2 = upperBodyPart1.addOrReplaceChild("upperBodyPart2", CubeListBuilder.create().texOffs(0, 220).addBox(0.0f, 0.0f, 0.0f, 30.0f, 100.0f, 30.0f, new CubeDeformation(0.0f)).texOffs(240, 220).addBox(-40.0f, 15.0f, 5.0f, 110.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)).texOffs(240, 220).addBox(-40.0f, 40.0f, 5.0f, 110.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)).texOffs(240, 220).addBox(-40.0f, 65.0f, 5.0f, 110.0f, 20.0f, 20.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-20.0f, (float)-171.0f, (float)-5.0f));
        PartDefinition upperBodyPart3 = upperBodyPart2.addOrReplaceChild("upperBodyPart3", CubeListBuilder.create().texOffs(12, 220).addBox(-20.0f, 0.0f, 0.0f, 30.0f, 60.0f, 30.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)20.0f, (float)101.0f, (float)5.0f, (float)0.7854f, (float)0.0f, (float)0.0f));
        PartDefinition head1 = upperBodyPart1.addOrReplaceChild("head1", CubeListBuilder.create().texOffs(0, 0).addBox(-40.0f, -80.0f, -40.0f, 80.0f, 80.0f, 80.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-200.0f, (float)0.0f));
        PartDefinition head2 = upperBodyPart1.addOrReplaceChild("head2", CubeListBuilder.create().texOffs(320, 0).addBox(-30.0f, -60.0f, -30.0f, 60.0f, 60.0f, 60.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-90.0f, (float)-180.0f, (float)-10.0f));
        PartDefinition head3 = upperBodyPart1.addOrReplaceChild("head3", CubeListBuilder.create().texOffs(320, 0).addBox(-30.0f, -60.0f, -30.0f, 60.0f, 60.0f, 60.0f, new CubeDeformation(0.0f)), PartPose.offset((float)90.0f, (float)-180.0f, (float)-10.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)640, (int)640);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.upperBodyPart1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

