//package net.lemon.animalia.entity.render.bases;
//
//import com.mojang.blaze3d.vertex.PoseStack;
//import net.lemon.animalia.entity.bases.AnimaliaGenericEgg;
//import net.lemon.animalia.entity.model.AnimaliaGenericEggModel;
//import net.minecraft.client.renderer.MultiBufferSource;
//import net.minecraft.client.renderer.entity.EntityRendererProvider;
//import software.bernie.geckolib.cache.object.BakedGeoModel;
//import software.bernie.geckolib.renderer.GeoEntityRenderer;
//
//public class AnimaliaGenericEggRenderer extends GeoEntityRenderer<AnimaliaGenericEgg> {
//    public AnimaliaGenericEggRenderer(EntityRendererProvider.Context context) {
//        super(context, new AnimaliaGenericEggModel());
//        this.shadowRadius = 0.1F;
//    }
//
//    @Override
//    public void scaleModelForRender(float widthScale, float heightScale, PoseStack poseStack, AnimaliaGenericEgg animatable, BakedGeoModel model, boolean isReRender, float partialTick, int packedLight, int packedOverlay) {
//        super.scaleModelForRender(animatable.getSize(), animatable.getSize(), poseStack, animatable, model, isReRender, partialTick, packedLight, packedOverlay);
//    }
//
//    @Override
//    public void render(AnimaliaGenericEgg entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
//        if(entity.tickCount <= 1 && !entity.isRemoved()) return;
//        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
//    }
//
//    @Override
//    public boolean shouldShowName(AnimaliaGenericEgg entity) {
//        return entity.hasCustomName() && super.shouldShowName(entity);
//    }
//}