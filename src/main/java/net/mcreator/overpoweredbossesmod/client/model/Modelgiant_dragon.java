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

public class Modelgiant_dragon<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelgiant_dragon"), "main");
    public final ModelPart Mainbody;
    public final ModelPart Legs;
    public final ModelPart Wings;
    public final ModelPart Wings2;

    public Modelgiant_dragon(ModelPart root) {
        this.Mainbody = root.getChild("Mainbody");
        this.Legs = root.getChild("Legs");
        this.Wings = root.getChild("Wings");
        this.Wings2 = root.getChild("Wings2");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition Mainbody = partdefinition.addOrReplaceChild("Mainbody", CubeListBuilder.create().texOffs(922, 13801).addBox(-400.0f, -1000.0f, -508.0f, 800.0f, 700.0f, 800.0f, new CubeDeformation(0.0f)).texOffs(14344, 15172).addBox(-50.0f, 406.0f, 3205.0f, 100.0f, 100.0f, 728.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)-499.0f, (float)0.0f));
        PartDefinition Body3_r1 = Mainbody.addOrReplaceChild("Body3_r1", CubeListBuilder.create().texOffs(12244, 14122).addBox(-100.0f, -735.0f, 1537.0f, 200.0f, 200.0f, 1678.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)-0.3491f, (float)0.0f, (float)0.0f));
        PartDefinition Body2_r1 = Mainbody.addOrReplaceChild("Body2_r1", CubeListBuilder.create().texOffs(12044, 14022).addBox(-150.0f, -999.0f, -201.0f, 300.0f, 300.0f, 1678.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)-0.48f, (float)0.0f, (float)0.0f));
        PartDefinition Neckhead1 = Mainbody.addOrReplaceChild("Neckhead1", CubeListBuilder.create().texOffs(12996, 1258).addBox(-250.0f, -1300.0f, -500.0f, 500.0f, 300.0f, 500.0f, new CubeDeformation(0.0f)).texOffs(14400, 1607).addBox(-200.0f, -1800.0f, -500.0f, 400.0f, 500.0f, 400.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-100.0f, -2800.0f, -500.0f, 200.0f, 1000.0f, 200.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)0.0f));
        PartDefinition Head1_r1 = Neckhead1.addOrReplaceChild("Head1_r1", CubeListBuilder.create().texOffs(14600, 0).addBox(-150.0f, -2846.0f, -153.0f, 300.0f, 300.0f, 400.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.2182f, (float)0.0f, (float)0.0f));
        PartDefinition Neckhead2 = Mainbody.addOrReplaceChild("Neckhead2", CubeListBuilder.create().texOffs(9223, 3703).addBox(-212.0f, -1300.0f, -450.0f, 400.0f, 300.0f, 400.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-60.0f, -2416.0f, -314.0f, 200.0f, 1210.0f, 200.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-317.0f, (float)-134.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)0.3491f));
        PartDefinition Head2_r1 = Neckhead2.addOrReplaceChild("Head2_r1", CubeListBuilder.create().texOffs(14600, 0).addBox(-150.0f, -2460.0f, -41.0f, 300.0f, 300.0f, 400.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.2182f, (float)0.0f, (float)0.0f));
        PartDefinition Neckhead3 = Mainbody.addOrReplaceChild("Neckhead3", CubeListBuilder.create().texOffs(8943, 3983).addBox(-212.0f, -1300.0f, -450.0f, 400.0f, 300.0f, 400.0f, new CubeDeformation(0.0f)).texOffs(0, 0).addBox(-60.0f, -2416.0f, -314.0f, 200.0f, 1210.0f, 200.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)323.0f, (float)-134.0f, (float)0.0f, (float)0.0f, (float)0.0f, (float)-0.3927f));
        PartDefinition Head3_r1 = Neckhead3.addOrReplaceChild("Head3_r1", CubeListBuilder.create().texOffs(14600, 0).addBox(-90.0f, -2460.0f, -38.0f, 300.0f, 300.0f, 400.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)0.0f, (float)0.2182f, (float)0.0f, (float)0.0f));
        PartDefinition Legs = partdefinition.addOrReplaceChild("Legs", CubeListBuilder.create().texOffs(0, 14800).addBox(-337.0f, -1000.0f, 30.0f, 200.0f, 1000.0f, 200.0f, new CubeDeformation(0.0f)).texOffs(0, 14800).addBox(-350.0f, -1000.0f, -459.0f, 200.0f, 1000.0f, 200.0f, new CubeDeformation(0.0f)).texOffs(0, 14800).addBox(168.0f, -1000.0f, -459.0f, 200.0f, 1000.0f, 200.0f, new CubeDeformation(0.0f)).texOffs(0, 14800).addBox(168.0f, -1000.0f, 55.0f, 200.0f, 1000.0f, 200.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)24.0f, (float)0.0f));
        PartDefinition Wings = partdefinition.addOrReplaceChild("Wings", CubeListBuilder.create().texOffs(1956, 6148).addBox(-5599.0f, -1688.0f, 0.0f, 3000.0f, 200.0f, 3000.0f, new CubeDeformation(0.0f)).texOffs(6498, 7686).addBox(-1182.0f, -1688.0f, 0.0f, 1000.0f, 200.0f, 200.0f, new CubeDeformation(0.0f)).texOffs(5520, 8454).addBox(-1981.0f, -1688.0f, 0.0f, 1000.0f, 200.0f, 1000.0f, new CubeDeformation(0.0f)).texOffs(6638, 7895).addBox(-1448.0f, -1688.0f, 0.0f, 1000.0f, 200.0f, 500.0f, new CubeDeformation(0.0f)).texOffs(4961, 6987).addBox(-2793.0f, -1688.0f, 0.0f, 1000.0f, 200.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-985.0f, (float)24.0f, (float)-8.0f, (float)0.0f, (float)0.0f, (float)0.6545f));
        PartDefinition Wings2 = partdefinition.addOrReplaceChild("Wings2", CubeListBuilder.create().texOffs(2166, 5939).addBox(-5599.0f, -1688.0f, 0.0f, 3000.0f, 200.0f, 3000.0f, new CubeDeformation(0.0f)).texOffs(6707, 8175).addBox(-1182.0f, -1688.0f, 0.0f, 1000.0f, 200.0f, 200.0f, new CubeDeformation(0.0f)).texOffs(5939, 7336).addBox(-1981.0f, -1688.0f, 0.0f, 1000.0f, 200.0f, 1000.0f, new CubeDeformation(0.0f)).texOffs(6847, 8035).addBox(-1448.0f, -1688.0f, 0.0f, 1000.0f, 200.0f, 500.0f, new CubeDeformation(0.0f)).texOffs(4751, 6987).addBox(-2793.0f, -1688.0f, 0.0f, 1000.0f, 200.0f, 2000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-935.0f, (float)-2517.0f, (float)-8.0f, (float)0.0f, (float)0.0f, (float)2.4871f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)16000, (int)16000);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.Mainbody.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Legs.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Wings.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.Wings2.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

