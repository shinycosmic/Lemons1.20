//package net.lemon.animalia.entity.model.fish;//package net.lemon.animalia.entity.model;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.ChaenocephalusEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//
//public class CygnodracoMawsoniModel extends AnimaliaCustomModel<ChaenocephalusEntity> {
//    public ResourceLocation getModelResource(ChaenocephalusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babynotothen.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/cygnodraco_mawsoni.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(ChaenocephalusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babygenericnotothen.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/cygnodraco_mawsoni.png");
//    }
//
//    public ResourceLocation getAnimationResource(ChaenocephalusEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babynotothen.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/cygnodraco_mawsoni.animation.json");
//    }
//}
