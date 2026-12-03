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

public class Modelfinaldragon<T extends Entity>
extends EntityModel<T> {
    public static final ModelLayerLocation LAYER_LOCATION = new ModelLayerLocation(new ResourceLocation("the_strongest", "modelfinaldragon"), "main");
    public final ModelPart neck;
    public final ModelPart body;
    public final ModelPart wing;
    public final ModelPart wing1;
    public final ModelPart rearleg;
    public final ModelPart rearleg1;
    public final ModelPart frontleg;
    public final ModelPart frontleg1;
    public final ModelPart tail;

    public Modelfinaldragon(ModelPart root) {
        this.neck = root.getChild("neck");
        this.body = root.getChild("body");
        this.wing = root.getChild("wing");
        this.wing1 = root.getChild("wing1");
        this.rearleg = root.getChild("rearleg");
        this.rearleg1 = root.getChild("rearleg1");
        this.frontleg = root.getChild("frontleg");
        this.frontleg1 = root.getChild("frontleg1");
        this.tail = root.getChild("tail");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();
        PartDefinition neck = partdefinition.addOrReplaceChild("neck", CubeListBuilder.create().texOffs(192000, 104000).addBox(-20984.0f, -48991.0f, -40969.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-16984.0f, -52991.0f, -38969.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)7.0f, (float)11.0f, (float)0.4363f, (float)0.0f, (float)0.0f));
        PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(192000, 104000).addBox(-20984.0f, -48991.0f, -50959.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-16984.0f, -52991.0f, -48959.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)-10.0f));
        PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create().texOffs(192000, 104000).addBox(-20984.0f, -48991.0f, -60949.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-16984.0f, -52991.0f, -58949.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)-10.0f));
        PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create().texOffs(192000, 104000).addBox(-20984.0f, -48991.0f, -70939.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-16984.0f, -52991.0f, -68939.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)-10.0f));
        PartDefinition neck5 = neck4.addOrReplaceChild("neck5", CubeListBuilder.create().texOffs(192000, 104000).addBox(-20984.0f, -48991.0f, -80929.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-16984.0f, -52991.0f, -78929.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)0.0f, (float)-10.0f));
        PartDefinition head = neck5.addOrReplaceChild("head", CubeListBuilder.create().texOffs(176000, 44000).addBox(-21984.0f, -46989.0f, -93936.0f, 12000.0f, 5000.0f, 16000.0f, new CubeDeformation(0.0f)).texOffs(112000, 30000).addBox(-23984.0f, -53989.0f, -79936.0f, 16000.0f, 16000.0f, 16000.0f, new CubeDeformation(0.0f)).texOffs(0, 0).mirror().addBox(-20984.0f, -57989.0f, -73936.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(112000, 0).mirror().addBox(-20984.0f, -48989.0f, -91936.0f, 2000.0f, 2000.0f, 4000.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(0, 0).addBox(-12984.0f, -57989.0f, -73936.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)).texOffs(112000, 0).addBox(-12984.0f, -48989.0f, -91936.0f, 2000.0f, 2000.0f, 4000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)-2.0f, (float)7.0f, (float)0.3927f, (float)0.0f, (float)0.0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create().texOffs(176000, 65000).addBox(-21984.0f, -41993.0f, -93923.0f, 12000.0f, 4000.0f, 16000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)4.0f, (float)-13.0f));
        PartDefinition body = partdefinition.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-27984.0f, -46988.0f, -49966.0f, 24000.0f, 24000.0f, 64000.0f, new CubeDeformation(0.0f)).texOffs(220000, 53000).addBox(-16984.0f, -52988.0f, -43966.0f, 2000.0f, 6000.0f, 12000.0f, new CubeDeformation(0.0f)).texOffs(220000, 53000).addBox(-16984.0f, -52988.0f, -23966.0f, 2000.0f, 6000.0f, 12000.0f, new CubeDeformation(0.0f)).texOffs(220000, 53000).addBox(-16984.0f, -52988.0f, -3966.0f, 2000.0f, 6000.0f, 12000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)4.0f, (float)8.0f));
        PartDefinition wing = partdefinition.addOrReplaceChild("wing", CubeListBuilder.create().texOffs(112000, 88000).addBox(-67972.0f, -45989.0f, -43960.0f, 56000.0f, 8000.0f, 8000.0f, new CubeDeformation(0.0f)).texOffs(-56000, 88000).addBox(-67982.01f, -41999.01f, -37969.99f, 56020.0f, 20.0f, 56020.0f, new CubeDeformation(0.01f)), PartPose.offsetAndRotation((float)-12.0f, (float)5.0f, (float)2.0f, (float)0.0f, (float)0.0f, (float)-0.48f));
        PartDefinition wingtip = wing.addOrReplaceChild("wingtip", CubeListBuilder.create().texOffs(112000, 136000).addBox(-122916.0f, -43989.0f, -41958.0f, 56000.0f, 4000.0f, 4000.0f, new CubeDeformation(0.0f)).texOffs(-56000, 144000).addBox(-122926.01f, -41999.01f, -37967.99f, 56020.0f, 20.0f, 56020.0f, new CubeDeformation(0.01f)), PartPose.offset((float)-56.0f, (float)0.0f, (float)-2.0f));
        PartDefinition wing1 = partdefinition.addOrReplaceChild("wing1", CubeListBuilder.create().texOffs(112000, 88000).mirror().addBox(-19996.0f, -45989.0f, -43960.0f, 56000.0f, 8000.0f, 8000.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(-56000, 88000).mirror().addBox(-20006.01f, -41999.01f, -37969.99f, 56020.0f, 20.0f, 56020.0f, new CubeDeformation(0.01f)).mirror(false), PartPose.offsetAndRotation((float)12.0f, (float)5.0f, (float)2.0f, (float)0.0f, (float)0.0f, (float)0.48f));
        PartDefinition wingtip1 = wing1.addOrReplaceChild("wingtip1", CubeListBuilder.create().texOffs(112000, 136000).mirror().addBox(35948.0f, -43989.0f, -41958.0f, 56000.0f, 4000.0f, 4000.0f, new CubeDeformation(0.0f)).mirror(false).texOffs(-56000, 144000).mirror().addBox(35937.99f, -41999.01f, -37967.99f, 56020.0f, 20.0f, 56020.0f, new CubeDeformation(0.01f)).mirror(false), PartPose.offset((float)56.0f, (float)0.0f, (float)-2.0f));
        PartDefinition rearleg = partdefinition.addOrReplaceChild("rearleg", CubeListBuilder.create().texOffs(0, 0).addBox(-39968.0f, -34000.0f, 11000.0f, 16000.0f, 32000.0f, 16000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-16.0f, (float)16.0f, (float)42.0f, (float)0.5672f, (float)0.0f, (float)0.0f));
        PartDefinition rearlegtip = rearleg.addOrReplaceChild("rearlegtip", CubeListBuilder.create().texOffs(196000, 0).addBox(-37968.0f, 11972.0f, 24999.0f, 12000.0f, 32000.0f, 12000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)28.0f, (float)1.0f, (float)0.5236f, (float)0.0f, (float)0.0f));
        PartDefinition rearfoot = rearlegtip.addOrReplaceChild("rearfoot", CubeListBuilder.create().texOffs(112000, 0).addBox(-40968.0f, 25940.0f, -11999.0f, 18000.0f, 6000.0f, 24000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)32.0f, (float)-2.0f, (float)-0.829f, (float)0.0f, (float)0.0f));
        PartDefinition rearleg1 = partdefinition.addOrReplaceChild("rearleg1", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-8000.0f, -33000.0f, 12000.0f, 16000.0f, 32000.0f, 16000.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)16.0f, (float)16.0f, (float)42.0f, (float)0.6109f, (float)0.0f, (float)0.0f));
        PartDefinition rearlegtip1 = rearleg1.addOrReplaceChild("rearlegtip1", CubeListBuilder.create().texOffs(196000, 0).mirror().addBox(-21984.0f, -12008.0f, -19958.0f, 12000.0f, 32000.0f, 12000.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)15984.0f, (float)20008.0f, (float)42958.0f, (float)0.3491f, (float)0.0f, (float)0.0f));
        PartDefinition rearfoot1 = rearlegtip1.addOrReplaceChild("rearfoot1", CubeListBuilder.create().texOffs(113000, 0).mirror().addBox(-24984.0f, -27008.0f, -64958.0f, 18000.0f, 6000.0f, 24000.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)32000.0f, (float)-2000.0f, (float)-1.0472f, (float)0.0f, (float)0.0f));
        PartDefinition frontleg = partdefinition.addOrReplaceChild("frontleg", CubeListBuilder.create().texOffs(112000, 104000).addBox(-40962.0f, -26004.0f, -66960.0f, 8000.0f, 24000.0f, 8000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)-22.0f, (float)20.0f, (float)2.0f, (float)-0.7696f, (float)0.0037f, (float)0.2981f));
        PartDefinition frontlegtip = frontleg.addOrReplaceChild("frontlegtip", CubeListBuilder.create().texOffs(226000, 138000).addBox(-39962.0f, -9024.0f, -56960.0f, 6000.0f, 24000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)20.0f, (float)0.0f, (float)0.3054f, (float)0.0f, (float)0.0f));
        PartDefinition frontfoot = frontlegtip.addOrReplaceChild("frontfoot", CubeListBuilder.create().texOffs(144000, 104000).addBox(-40962.0f, 10954.0f, -51960.0f, 8000.0f, 4000.0f, 16000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)22.0f, (float)0.0f, (float)0.4363f, (float)0.0f, (float)0.0f));
        PartDefinition frontleg1 = partdefinition.addOrReplaceChild("frontleg1", CubeListBuilder.create().texOffs(112000, 104000).mirror().addBox(-1996.0f, -27004.0f, -64960.0f, 8000.0f, 24000.0f, 8000.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)12.0f, (float)20.0f, (float)2.0f, (float)-0.6155f, (float)-0.2305f, (float)-0.1844f));
        PartDefinition frontlegtip1 = frontleg1.addOrReplaceChild("frontlegtip1", CubeListBuilder.create().texOffs(226000, 138000).mirror().addBox(-996.0f, -11024.0f, -50960.0f, 6000.0f, 24000.0f, 6000.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)20.0f, (float)0.0f, (float)0.4396f, (float)-0.031f, (float)-0.0106f));
        PartDefinition frontfoot1 = frontlegtip1.addOrReplaceChild("frontfoot1", CubeListBuilder.create().texOffs(145000, 104000).mirror().addBox(-1996.0f, 11954.0f, -54960.0f, 8000.0f, 4000.0f, 16000.0f, new CubeDeformation(0.0f)).mirror(false), PartPose.offsetAndRotation((float)0.0f, (float)22.0f, (float)0.0f, (float)0.1309f, (float)0.0f, (float)0.0f));
        PartDefinition tail = partdefinition.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(192000, 104000).addBox(-20984.0f, -44994.0f, 7986.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-16984.0f, -48994.0f, 9986.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offset((float)0.0f, (float)10.0f, (float)56.0f));
        PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(192000, 104000).addBox(-16984.0f, -41994.0f, 7976.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-12984.0f, -45994.0f, 9976.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)-0.3155f, (float)0.2494f, (float)-0.0804f));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(192000, 104000).addBox(-25984.0f, -37994.0f, 11966.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-21984.0f, -41994.0f, 13966.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)-0.2399f, (float)-0.4253f, (float)0.1006f));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(192000, 104000).addBox(-34984.0f, -32994.0f, 20956.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-30984.0f, -36994.0f, 22956.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)-0.2317f, (float)-0.3405f, (float)0.0786f));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(192000, 104000).addBox(-42984.0f, -34994.0f, 41946.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-38984.0f, -38994.0f, 43946.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.2285f, (float)-0.3263f, (float)0.0596f));
        PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(192000, 104000).addBox(-35984.0f, -37994.0f, 46936.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-31984.0f, -41994.0f, 48936.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.4436f, (float)0.6485f, (float)0.2795f));
        PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(192000, 104000).addBox(-23984.0f, -38994.0f, 52926.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-19984.0f, -42994.0f, 54926.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.1098f, (float)0.6516f, (float)0.0668f));
        PartDefinition tail8 = tail7.addOrReplaceChild("tail8", CubeListBuilder.create().texOffs(192000, 104000).addBox(-12984.0f, -28994.0f, 54916.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-8984.0f, -32994.0f, 56916.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)-0.4215f, (float)0.3614f, (float)-0.1572f));
        PartDefinition tail9 = tail8.addOrReplaceChild("tail9", CubeListBuilder.create().texOffs(192000, 104000).addBox(-7984.0f, -32994.0f, 69906.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-3984.0f, -36994.0f, 71906.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.1329f, (float)0.173f, (float)0.023f));
        PartDefinition tail10 = tail9.addOrReplaceChild("tail10", CubeListBuilder.create().texOffs(192000, 104000).addBox(-21984.0f, -35994.0f, 78896.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-17984.0f, -39994.0f, 80896.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.1548f, (float)-0.5618f, (float)-0.083f));
        PartDefinition tail11 = tail10.addOrReplaceChild("tail11", CubeListBuilder.create().texOffs(192000, 104000).addBox(-10984.0f, -39994.0f, 97886.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-6984.0f, -43994.0f, 99886.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.288f, (float)0.103f, (float)-0.3341f));
        PartDefinition tail12 = tail11.addOrReplaceChild("tail12", CubeListBuilder.create().texOffs(192000, 104000).addBox(-25984.0f, -43994.0f, 114876.0f, 10000.0f, 10000.0f, 10000.0f, new CubeDeformation(0.0f)).texOffs(48000, 0).addBox(-22751.002f, -48207.58f, 116876.0f, 2000.0f, 4000.0f, 6000.0f, new CubeDeformation(0.0f)), PartPose.offsetAndRotation((float)0.0f, (float)0.0f, (float)10.0f, (float)0.6406f, (float)-1.1592f, (float)-0.4972f));
        return LayerDefinition.create((MeshDefinition)meshdefinition, (int)256000, (int)256000);
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        this.neck.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.body.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.wing.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.wing1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.rearleg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.rearleg1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.frontleg.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.frontleg1.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        this.tail.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
    }

    @Override
    public void setupAnim(T entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
    }
}

