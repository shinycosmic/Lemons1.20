//package net.lemon.animalia.entity.model.field;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.land.ElaphodusEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.animation.AnimationState;
//
//public class ElaphodusCephalophusModel extends AnimaliaCustomModel<ElaphodusEntity> {
//    public ResourceLocation getModelResource(ElaphodusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babymuntjac.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/elaphodus_cephalophus.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(ElaphodusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babytufteddeer.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/elaphodus_cephalophus.png");
//    }
//
//    public ResourceLocation getAnimationResource(ElaphodusEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babymuntjac.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/elaphodus_cephalophus.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(ElaphodusEntity animatable, long instanceId, AnimationState<ElaphodusEntity> animationState) {
//        super.setCustomAnimations(animatable, instanceId, animationState);
//
//        GeoBone tusk = this.getAnimationProcessor().getBone("tusk");
//        if (tusk != null) {
//            tusk.setHidden(animatable.getGender() == 0);
//        }
//    }
//}
