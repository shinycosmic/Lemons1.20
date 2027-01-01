//package net.lemon.animalia.entity.model.fish;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.IndostomusEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class IndostomusParadoxusModel extends AnimaliaCustomModel<IndostomusEntity> {
//    public ResourceLocation getModelResource(IndostomusEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/indostomus_paradoxus.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(IndostomusEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/indostomus_paradoxus.png");
//    }
//
//    public ResourceLocation getAnimationResource(IndostomusEntity animatable) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/indostomus_paradoxus.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(IndostomusEntity animatable, long instanceId, AnimationState<IndostomusEntity> animationState) {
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
//
//    @Override
//    protected boolean shouldTailBend(IndostomusEntity animatable) {
//        return false;
//    }
//}
