//package net.lemon.animalia.entity.render.water;
//
//import com.mojang.blaze3d.vertex.PoseStack;
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.BettaEntity;
//import net.lemon.animalia.entity.model.fish.BettaSplendensModel;
//import net.lemon.animalia.entity.render.layer.BettaSplendensColorLayer;
//import net.minecraft.client.renderer.MultiBufferSource;
//import net.minecraft.client.renderer.entity.EntityRendererProvider;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.cache.object.BakedGeoModel;
//import software.bernie.geckolib.renderer.GeoEntityRenderer;
//
//public class BettaSplendensRenderer extends GeoEntityRenderer<BettaEntity> {
//    private float babyMult = 0.15f;
//    private static final ResourceLocation BASE_TEXTURE = ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/betta/betta_base.png");
//
//    public BettaSplendensRenderer(EntityRendererProvider.Context context) {
//        super(context, new BettaSplendensModel());
//        this.addRenderLayer(new BettaSplendensColorLayer(this));
//    }
//
//    public float scaler() {
//        return 0.35f;
//    }
//
//    @Override
//    public void render(BettaEntity entity, float entityYaw, float partialTick, PoseStack poseStack, MultiBufferSource bufferSource, int packedLight) {
//        if(entity.tickCount <= 1 && !entity.isRemoved()) return;
//        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
//    }
//
//    @Override
//    public void scaleModelForRender(float widthScale, float heightScale, PoseStack poseStack, BettaEntity animatable, BakedGeoModel model, boolean isReRender, float partialTick, int packedLight, int packedOverlay) {
//        float scale = animatable.isBaby() ? babyMult : this.scaler();
//        super.scaleModelForRender(scale, scale, poseStack, animatable, model, isReRender, partialTick, packedLight, packedOverlay);
//    }
//
//    @Override
//    public ResourceLocation getTextureLocation(BettaEntity animatable) {
//        if (animatable.isSpecialVariant()) {
//            String specialName = animatable.getTraitsClient().specialTexture;
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID,"textures/entity/betta/betta_" + specialName + ".png");
//        }
//        return BASE_TEXTURE;
//    }
//
//    @Override
//    protected void applyRotations(BettaEntity animatable, PoseStack poseStack, float ageInTicks, float rotationYaw, float partialTick) {
//        super.applyRotations(animatable, poseStack, ageInTicks, rotationYaw, partialTick);
//    }
//}
