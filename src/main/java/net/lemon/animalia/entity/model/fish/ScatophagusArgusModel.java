//package net.lemon.animalia.entity.model.fish;//package net.lemon.animalia.entity.model;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.RegSchoolingEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class ScatophagusArgusModel extends AnimaliaCustomModel<RegSchoolingEntity> {
//    public ResourceLocation getModelResource(RegSchoolingEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/scatophagus_argus.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(RegSchoolingEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/scatophagus_argus.png");
//    }
//
//    public ResourceLocation getAnimationResource(RegSchoolingEntity animatable) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/scatophagus_argus.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(RegSchoolingEntity animatable, long instanceId, AnimationState<RegSchoolingEntity> animationState) {
//        super.setCustomAnimations(animatable, instanceId, animationState);
//        if(!animatable.isInWater()) return;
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
