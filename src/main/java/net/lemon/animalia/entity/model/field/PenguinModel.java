//package net.lemon.animalia.entity.model.field;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.land.PenguinEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.util.Mth;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class PenguinModel extends AnimaliaCustomModel<PenguinEntity> {
//    public ResourceLocation getModelResource(PenguinEntity object) {
////        if(object.isBaby()) {
////            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babypenguin.geo.json");
////        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".geo.json");
//    }
//
//    public ResourceLocation getTextureResource(PenguinEntity object) {
////        if(object.isBaby()) {
////            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babyeudyptula_minor.png");
////        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".png");
//    }
//
//    public ResourceLocation getAnimationResource(PenguinEntity animatable) {
//        if(animatable.isBaby()) {
////            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babypenguin.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/" + BuiltInRegistries.ENTITY_TYPE.getKey(animatable.getType()).getPath() + ".animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(PenguinEntity animatable, long instanceId, AnimationState<PenguinEntity> animationState) {
//        super.setCustomAnimations(animatable, instanceId, animationState);
//        if (animatable.isBaby()) {
//            return;
//        }
//
//        GeoBone swim = this.getAnimationProcessor().getBone("swim");
//        EntityModelData data = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
//        swim.setRotX(data.headPitch() * Mth.DEG_TO_RAD);
//    }
//}
