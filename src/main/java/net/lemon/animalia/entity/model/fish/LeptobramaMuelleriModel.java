//package net.lemon.animalia.entity.model.fish;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.RegSchoolingEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class LeptobramaMuelleriModel extends AnimaliaCustomModel<RegSchoolingEntity> {
//    public ResourceLocation getModelResource(RegSchoolingEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babynotothen.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/leptobrama_muelleri.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(RegSchoolingEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babygenericnotothen.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/leptobrama_muelleri.png");
//    }
//
//    public ResourceLocation getAnimationResource(RegSchoolingEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babynotothen.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/leptobrama_muelleri.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(RegSchoolingEntity animatable, long instanceId, AnimationState<RegSchoolingEntity> animationState) {
//        super.setCustomAnimations(animatable, instanceId, animationState);
//        if(animatable.isBaby() || !animatable.isInWater()) {
//            return;
//        }
//
//        GeoBone whole = this.getAnimationProcessor().getBone("main");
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
