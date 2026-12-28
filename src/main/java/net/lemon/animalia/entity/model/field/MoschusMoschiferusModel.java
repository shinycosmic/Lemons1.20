//package net.lemon.animalia.entity.model.field;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.land.MoschusEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//import software.bernie.geckolib.animation.AnimationState;
//
//public class MoschusMoschiferusModel extends AnimaliaCustomModel<MoschusEntity> {
//    public ResourceLocation getModelResource(MoschusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babymuntjac.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/moschus_moschiferus.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(MoschusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babymuskdeer.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/moschus_moschiferus.png");
//    }
//
//    public ResourceLocation getAnimationResource(MoschusEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babymuntjac.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/moschus_moschiferus.animation.json");
//    }
//
//    @Override
//    public void setCustomAnimations(MoschusEntity animatable, long instanceId, AnimationState<MoschusEntity> animationState) {
//        super.setCustomAnimations(animatable, instanceId, animationState);
//
//        GeoBone tusk = this.getAnimationProcessor().getBone("tusk");
//        if (tusk != null) {
//            tusk.setHidden(animatable.getGender() == 0);
//        }
//    }
//}
