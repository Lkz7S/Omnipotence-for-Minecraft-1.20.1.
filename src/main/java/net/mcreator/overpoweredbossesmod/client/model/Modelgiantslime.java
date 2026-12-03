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

public class Modelgiantslime<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelgiantslime"), "main");
    public final ModelPart inner;
    public final ModelPart outer;

    public Modelgiantslime(ModelPart root) {
        this.inner = root.getChild("inner");
        this.outer = root.getChild("outer");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition inner = partdefinition.addOrReplaceChild("inner", CubeListBuilder.create().texOffs(0, 1600).addBox(-300.0f, -676.0f, -300.0f, 600.0f, 600.0f, 600.0f, new CubeDeformation(0.0f)).texOffs(3200, 0).addBox(-330.0f, -576.0f, -350.0f, 200.0f, 200.0f, 200.0f, new CubeDeformation(0.0f)).texOffs(3200, 400).addBox(130.0f, -576.0f, -350.0f, 200.0f, 200.0f, 200.0f, new CubeDeformation(0.0f)).texOffs(3200, 800).addBox(0.0f, -276.0f, -350.0f, 100.0f, 100.0f, 100.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition outer = partdefinition.addOrReplaceChild("outer", CubeListBuilder.create().texOffs(0, 0).addBox(-400.0f, -776.0f, -400.0f, 800.0f, 800.0f, 800.0f, new CubeDeformation(0.0f)).texOffs(3200, 0).addBox(-330.0f, -576.0f, -350.0f, 200.0f, 200.0f, 200.0f, new CubeDeformation(0.0f)).texOffs(3200, 400).addBox(150.0f, -576.0f, -130.0f, 200.0f, 200.0f, 200.0f, new CubeDeformation(0.0f)).texOffs(3200, 800).addBox(0.0f, -276.0f, -350.0f, 100.0f, 100.0f, 100.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)6400, (int)3200);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.inner.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.outer.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

