//package net.lemon.animalia.entity.model.fish;//package net.lemon.animalia.entity.model;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.RoosterfishEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class NematistiusPectoralisModel extends AnimaliaCustomModel<RoosterfishEntity> {
//    public ResourceLocation getModelResource(RoosterfishEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babyroosterfish.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/nematistius_pectoralis.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(RoosterfishEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babyroosterfish.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/nematistius_pectoralis.png");
//    }
//
//    public ResourceLocation getAnimationResource(RoosterfishEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babyroosterfish.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/nematistius_pectoralis.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(RoosterfishEntity animatable, long instanceId, AnimationState<RoosterfishEntity> animationState) {
//        super.setCustomAnimations(animatable, instanceId, animationState);
//        if(animatable.isBaby() || !animatable.isInWater()) {
//            return;
//        }
//
//        GeoBone whole = this.getAnimationProcessor().getBone("main");
//        GeoBone dorsal = this.getAnimationProcessor().getBone("dorsalFin");
//        GeoBone pelvicLeft = this.getAnimationProcessor().getBone("backLeftFin");
//        GeoBone pelvicRight = this.getAnimationProcessor().getBone("backRightFin");
//        GeoBone tail = this.getAnimationProcessor().getBone("tail");
//        GeoBone tail2 = this.getAnimationProcessor().getBone("tail2");
//        GeoBone tail3 = this.getAnimationProcessor().getBone("tail3");
//        GeoBone tail4 = this.getAnimationProcessor().getBone("tail4");
//
//
//        EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
//        float yaw = entityData.netHeadYaw() * ((float) Math.PI / 180F);
//        float pitch = entityData.headPitch() * ((float) Math.PI / 180F);
//
//        whole.setRotX(pitch);
//        whole.setRotZ(-yaw/2);
//
//    }
//}
