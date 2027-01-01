//package net.lemon.animalia.entity.model.fish;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.MastacembelusEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//
//public class MastacembelusErythrotaeniaModel extends AnimaliaCustomModel<MastacembelusEntity> {
//    public ResourceLocation getModelResource(MastacembelusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babyeel.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/mastacembelus_erythrotaenia.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(MastacembelusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babypeacockeel.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/mastacembelus_erythrotaenia.png");
//    }
//
//    public ResourceLocation getAnimationResource(MastacembelusEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babyeel.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/mastacembelus_erythrotaenia.animation.json");
//    }
//
//}
