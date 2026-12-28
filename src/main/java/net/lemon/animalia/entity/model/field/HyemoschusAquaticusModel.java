//package net.lemon.animalia.entity.model.field;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.land.HyemoschusEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.animation.AnimationState;
//
//public class HyemoschusAquaticusModel extends AnimaliaCustomModel<HyemoschusEntity> {
//    public ResourceLocation getModelResource(HyemoschusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babymuntjac.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/hyemoschus_aquaticus.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(HyemoschusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babychevrotain.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/hyemoschus_aquaticus.png");
//    }
//
//    public ResourceLocation getAnimationResource(HyemoschusEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babymuntjac.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/hyemoschus_aquaticus.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(HyemoschusEntity animatable, long instanceId, AnimationState<HyemoschusEntity> animationState) {
//        super.setCustomAnimations(animatable, instanceId, animationState);
//
//        GeoBone tusk = this.getAnimationProcessor().getBone("tusk");
//        if (tusk != null) {
//            tusk.setHidden(animatable.getGender() == 0);
//        }
//    }
//}
