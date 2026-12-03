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

public class Modelbiggestslime<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelbiggestslime"), "main");
    public final ModelPart inner;
    public final ModelPart outer;

    public Modelbiggestslime(ModelPart root) {
        this.inner = root.getChild("inner");
        this.outer = root.getChild("outer");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition inner = partdefinition.addOrReplaceChild("inner", CubeListBuilder.create().texOffs(0, 160000).addBox(-30000.0f, -69976.0f, -30000.0f, 60000.0f, 60000.0f, 60000.0f, new CubeDeformation(0.0f)).texOffs(320000, 0).addBox(-32000.0f, -59976.0f, -35000.0f, 20000.0f, 20000.0f, 20000.0f, new CubeDeformation(0.0f)).texOffs(320000, 40000).addBox(13000.0f, -59976.0f, -35000.0f, 20000.0f, 20000.0f, 20000.0f, new CubeDeformation(0.0f)).texOffs(320000, 80000).addBox(0.0f, -29976.0f, -35000.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition outer = partdefinition.addOrReplaceChild("outer", CubeListBuilder.create().texOffs(0, 0).addBox(-40000.0f, -79976.0f, -40000.0f, 80000.0f, 80000.0f, 80000.0f, new CubeDeformation(0.0f)).texOffs(320000, 0).addBox(-33000.0f, -59976.0f, -35000.0f, 20000.0f, 20000.0f, 20000.0f, new CubeDeformation(0.0f)).texOffs(320000, 40000).addBox(15000.0f, -59976.0f, -13000.0f, 20000.0f, 20000.0f, 20000.0f, new CubeDeformation(0.0f)).texOffs(320000, 80000).addBox(0.0f, -29976.0f, -35000.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)640000, (int)320000);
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

