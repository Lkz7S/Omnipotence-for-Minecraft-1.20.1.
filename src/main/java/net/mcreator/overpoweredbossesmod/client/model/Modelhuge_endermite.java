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

public class Modelhuge_endermite<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelhuge_endermite"), "main");
    public final ModelPart section_2;

    public Modelhuge_endermite(ModelPart root) {
        this.section_2 = root.getChild("section_2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition section_2 = partdefinition.addOrReplaceChild("section_2", CubeListBuilder.create().texOffs(0, 14000).addBox(-1500.0f, -3000.0f, 0.0f, 3000.0f, 3000.0f, 1000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)2500.0f));
        PartDefinition section_0 = section_2.addOrReplaceChild("section_0", CubeListBuilder.create().texOffs(0, 0).addBox(-2000.0f, -3000.0f, -4400.0f, 4000.0f, 3000.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)-2500.0f));
        PartDefinition section_1 = section_2.addOrReplaceChild("section_1", CubeListBuilder.create().texOffs(0, 5000).addBox(-3000.0f, -4000.0f, -2400.0f, 6000.0f, 4000.0f, 5000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)-2500.0f));
        PartDefinition section_3 = section_2.addOrReplaceChild("section_3", CubeListBuilder.create().texOffs(0, 18000).addBox(-500.0f, -2000.0f, 3500.0f, 1000.0f, 2000.0f, 1000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)-2500.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)64000, (int)32000);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.section_2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

