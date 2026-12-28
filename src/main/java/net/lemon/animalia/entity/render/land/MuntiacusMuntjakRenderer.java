//package net.lemon.animalia.entity.render.land;
//
//import com.mojang.blaze3d.vertex.PoseStack;
//import net.lemon.animalia.entity.custom.land.MuntiacusEntity;
//import net.lemon.animalia.entity.model.field.MuntiacusMuntjakModel;
//import net.minecraft.client.renderer.MultiBufferSource;
//import net.minecraft.client.renderer.entity.EntityRendererProvider;
//import software.bernie.geckolib.cache.object.BakedGeoModel;
//import software.bernie.geckolib.renderer.GeoEntityRenderer;
//
//public class MuntiacusMuntjakRenderer extends GeoEntityRenderer<MuntiacusEntity> {
//    private float babyMult = 0.52f;
//
//    public MuntiacusMuntjakRenderer(EntityRendererProvider.Context context) {
//        super(context, new MuntiacusMuntjakModel());
//    }
//
//    @Override
//    public void render(MuntiacusEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
//        if(entity.tickCount <= 1 && !entity.isRemoved()) return;
//        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
//    }
//
//    @Override
//    public void scaleModelForRender(float widthScale, float heightScale, PoseStack poseStack, MuntiacusEntity animatable, BakedGeoModel model, boolean isReRender, float partialTick, int packedLight, int packedOverlay) {
//        float scale = animatable.isBaby() ? babyMult : animatable.getVarSizeMultiplier();
//        super.scaleModelForRender(scale, scale, poseStack, animatable, model, isReRender, partialTick, packedLight, packedOverlay);
//    }
//}
