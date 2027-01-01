//package net.lemon.animalia.entity.model.fish;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.GrazeSchoolingEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.lemon.animalia.util.NightBlend;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.constant.DataTickets;
//import software.bernie.geckolib.animation.AnimationState;
//import software.bernie.geckolib.model.data.EntityModelData;
//
//public class ZebrasomaFlavescensModel extends AnimaliaCustomModel<GrazeSchoolingEntity> {
//    public ResourceLocation getModelResource(GrazeSchoolingEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babyreeffish.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/zebrasoma_flavescens.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(GrazeSchoolingEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babyzebrasoma_flavescens.png");
//        }
//        if(NightBlend.isFullNight(object)) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/zebrasoma_flavescens_night.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/zebrasoma_flavescens.png");
//    }
//
//    public ResourceLocation getAnimationResource(GrazeSchoolingEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babyreeffish.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/zebrasoma_flavescens.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(GrazeSchoolingEntity animatable, long instanceId, AnimationState<GrazeSchoolingEntity> animationState) {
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
