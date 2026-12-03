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

public class Modelgargantuan_silverfish<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelgargantuan_silverfish"), "main");
    public final ModelPart bodyPart_2;

    public Modelgargantuan_silverfish(ModelPart root) {
        this.bodyPart_2 = root.getChild("bodyPart_2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition bodyPart_2 = partdefinition.addOrReplaceChild("bodyPart_2", CubeListBuilder.create().texOffs(0, 9000).addBox(-3000.0f, 0.0f, -1500.0f, 6000.0f, 4000.0f, 3000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-3976.0f, (float)1000.0f));
        PartDefinition bodyPart_0 = bodyPart_2.addOrReplaceChild("bodyPart_0", CubeListBuilder.create().texOffs(0, 0).addBox(-1500.0f, 0.0f, -1000.0f, 3000.0f, 2000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)2000.0f, (float)-4500.0f));
        PartDefinition bodyPart_1 = bodyPart_2.addOrReplaceChild("bodyPart_1", CubeListBuilder.create().texOffs(0, 4000).addBox(-2000.0f, 0.0f, -1000.0f, 4000.0f, 3000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)1000.0f, (float)-2500.0f));
        PartDefinition bodyLayer_2 = bodyPart_1.addOrReplaceChild("bodyLayer_2", CubeListBuilder.create().texOffs(20000, 18000).addBox(-3000.0f, -4995.0f, -2998.5f, 6000.0f, 5000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)2995.0f, (float)1498.5f));
        PartDefinition bodyPart_3 = bodyPart_2.addOrReplaceChild("bodyPart_3", CubeListBuilder.create().texOffs(0, 16000).addBox(-1500.0f, 0.0f, -1500.0f, 3000.0f, 3000.0f, 3000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)1000.0f, (float)3000.0f));
        PartDefinition bodyPart_4 = bodyPart_2.addOrReplaceChild("bodyPart_4", CubeListBuilder.create().texOffs(0, 22000).addBox(-1000.0f, 0.0f, -1500.0f, 2000.0f, 2000.0f, 3000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)2000.0f, (float)6000.0f));
        PartDefinition bodyLayer_1 = bodyPart_4.addOrReplaceChild("bodyLayer_1", CubeListBuilder.create().texOffs(20000, 11000).addBox(-3000.0f, 0.0f, -1500.0f, 6000.0f, 4000.0f, 3000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-2000.0f, (float)0.0f));
        PartDefinition bodyPart_5 = bodyPart_2.addOrReplaceChild("bodyPart_5", CubeListBuilder.create().texOffs(11000, 0).addBox(-1000.0f, 0.0f, -1000.0f, 2000.0f, 1000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)3000.0f, (float)8500.0f));
        PartDefinition bodyPart_6 = bodyPart_2.addOrReplaceChild("bodyPart_6", CubeListBuilder.create().texOffs(13000, 4000).addBox(-500.0f, 0.0f, -1000.0f, 1000.0f, 1000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)3000.0f, (float)10500.0f));
        PartDefinition bodyLayer_0 = bodyPart_2.addOrReplaceChild("bodyLayer_0", CubeListBuilder.create().texOffs(20000, 0).addBox(-5000.0f, 0.0f, -1500.0f, 10000.0f, 8000.0f, 3000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-4000.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64000, (int)32000);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.bodyPart_2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

