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

public class ModelTheDimensionalPortal<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "model_the_dimensional_portal"), "main");
    public final ModelPart Frame;
    public final ModelPart Beam;

    public ModelTheDimensionalPortal(ModelPart root) {
        this.Frame = root.getChild("Frame");
        this.Beam = root.getChild("Beam");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition Frame = partdefinition.addOrReplaceChild("Frame", CubeListBuilder.create().texOffs(106, 208).addBox(-40.0f, -40.0f, -16.0f, 80.0f, 40.0f, 40.0f, new CubeDeformation(0.0f)).texOffs(70, 38).addBox(40.0f, -160.0f, -16.0f, 40.0f, 160.0f, 40.0f, new CubeDeformation(0.0f)).texOffs(36, 409).addBox(-80.0f, -160.0f, -16.0f, 40.0f, 160.0f, 40.0f, new CubeDeformation(0.0f)).texOffs(218, 158).addBox(-40.0f, -160.0f, -16.0f, 80.0f, 40.0f, 40.0f, new CubeDeformation(0.0f)).texOffs(460, 470).addBox(-40.0f, -120.0f, -1.0f, 80.0f, 80.0f, 10.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-1.0f, (float)-100.0f, (float)-1.5708f, (float)0.0f, (float)0.0f));
        PartDefinition Beam = partdefinition.addOrReplaceChild("Beam", CubeListBuilder.create().texOffs(1286, 418).addBox(-40.0f, -5000.0f, -61.0f, 80.0f, 5000.0f, 80.0f, new CubeDeformation(0.0f)).texOffs(1230, 586).addBox(-40.0f, -10000.0f, -61.0f, 80.0f, 5000.0f, 80.0f, new CubeDeformation(0.0f)).texOffs(1118, 167).addBox(-40.0f, -15000.0f, -61.0f, 80.0f, 5000.0f, 80.0f, new CubeDeformation(0.0f)).texOffs(1258, 558).addBox(-40.0f, -20000.0f, -61.0f, 80.0f, 5000.0f, 80.0f, new CubeDeformation(0.0f)).texOffs(1118, 502).addBox(-40.0f, -25000.0f, -61.0f, 80.0f, 5000.0f, 80.0f, new CubeDeformation(0.0f)).texOffs(978, 642).addBox(-40.0f, -30000.0f, -61.0f, 80.0f, 5000.0f, 80.0f, new CubeDeformation(0.0f)).texOffs(2288, 4723).addBox(-500.0f, -44466.0f, -500.0f, 1000.0f, 10.0f, 1000.0f, new CubeDeformation(10000.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)6400, (int)6400);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Frame.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Beam.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
        this.Beam.yRot = ageInTicks / 20.0f;
    }
}

