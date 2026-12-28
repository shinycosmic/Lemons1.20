//package net.lemon.animalia.entity.model.fish;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.TautogaEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class TautogaOnitisModel extends AnimaliaCustomModel<TautogaEntity> {
//    public ResourceLocation getModelResource(TautogaEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babynotothen.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".geo.json");
//    }
//
//    public ResourceLocation getTextureResource(TautogaEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babygenericnotothen.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".png");
//    }
//
//    public ResourceLocation getAnimationResource(TautogaEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babynotothen.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/tautoga_onitis.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(TautogaEntity animatable, long instanceId, AnimationState<TautogaEntity> animationState) {
//        super.setCustomAnimations(animatable, instanceId, animationState);
//        if(animatable.isBaby() || !animatable.isInWater()) {
//            return;
//        }
//
//        GeoBone whole = this.getAnimationProcessor().getBone("swim");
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
