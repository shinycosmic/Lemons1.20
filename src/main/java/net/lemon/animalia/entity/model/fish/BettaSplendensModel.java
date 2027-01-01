//package net.lemon.animalia.entity.model.fish;//package net.lemon.animalia.entity.model;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.BettaEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class BettaSplendensModel extends AnimaliaCustomModel<BettaEntity> {
//    public ResourceLocation getModelResource(BettaEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/betta_splendens.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(BettaEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/betta/betta_base.png");
//    }
//
//    public ResourceLocation getAnimationResource(BettaEntity animatable) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/betta_splendens.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(BettaEntity animatable, long instanceId, AnimationState<BettaEntity> animationState) {
//        super.setCustomAnimations(animatable, instanceId, animationState);
//        if(!animatable.isInWater()) return;
//
//        GeoBone whole = this.getAnimationProcessor().getBone("main");
//        GeoBone dorsal = this.getAnimationProcessor().getBone("dorsal");
//        GeoBone anal = this.getAnimationProcessor().getBone("anal");
//        GeoBone pelvicLeft = this.getAnimationProcessor().getBone("leftPelvic");
//        GeoBone pelvicRight = this.getAnimationProcessor().getBone("rightPelvic");
//
//        EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
//        float yaw = entityData.netHeadYaw() * ((float) Math.PI / 180F);
//        float pitch = entityData.headPitch() * ((float) Math.PI / 180F);
//
//        whole.setRotX(pitch);
//        whole.setRotZ(-yaw/2);
//
//        dorsal.setRotZ(-yaw*0.8f);
//        anal.setRotZ(yaw*0.8f);
//        pelvicLeft.setRotZ(yaw*0.8f);
//        pelvicRight.setRotZ(yaw*0.8f);
//
//    }
//}
