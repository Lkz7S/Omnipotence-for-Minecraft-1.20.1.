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

public class Modelomegagolem<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelomegagolem"), "main");
    public final ModelPart body;

    public Modelomegagolem(ModelPart root) {
        this.body = root.getChild("body");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 40000).addBox(-9000.0f, -2000.0f, -6000.0f, 18000.0f, 12000.0f, 11000.0f, new CubeDeformation(0.0f)).texOffs(0, 70000).addBox(-4500.0f, 10000.0f, -3000.0f, 9000.0f, 5000.0f, 6000.0f, new CubeDeformation(500.0f)), PartPose.offset((float)0.0f, (float)-30976.0f, (float)0.0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4000.0f, -12000.0f, -5500.0f, 8000.0f, 10000.0f, 8000.0f, new CubeDeformation(0.0f)).texOffs(24000, 40).addBox(-1000.0f, -5000.0f, -7500.0f, 2000.0f, 4000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)-2000.0f));
        PartDefinition arm0 = body.addOrReplaceChild("arm0", CubeListBuilder.create().texOffs(60000, 21000).addBox(-13000.0f, -2500.0f, -3000.0f, 4000.0f, 30000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition arm1 = body.addOrReplaceChild("arm1", CubeListBuilder.create().texOffs(60000, 58000).addBox(9000.0f, -2500.0f, -3000.0f, 4000.0f, 30000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition leg0 = body.addOrReplaceChild("leg0", CubeListBuilder.create().texOffs(37000, 0).addBox(-3500.0f, -3000.0f, -3000.0f, 6000.0f, 16000.0f, 5000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)-4000.0f, (float)18000.0f, (float)0.0f));
        PartDefinition leg1 = body.addOrReplaceChild("leg1", CubeListBuilder.create().texOffs(60000, 0).mirror().addBox(-3500.0f, -3000.0f, -3000.0f, 6000.0f, 16000.0f, 5000.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offset((float)5000.0f, (float)18000.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)128000, (int)128000);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

