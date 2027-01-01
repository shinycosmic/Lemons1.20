//package net.lemon.animalia.entity.model.fish;//package net.lemon.animalia.entity.model;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.SynbranchusEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//
//public class ChaudhuriaCaudataModel extends AnimaliaCustomModel<SynbranchusEntity> {
//    public ResourceLocation getModelResource(SynbranchusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babyeel.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/chaudhuria_caudata.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(SynbranchusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babygenericeel.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/chaudhuria_caudata.png");
//    }
//
//    public ResourceLocation getAnimationResource(SynbranchusEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babyeel.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/chaudhuria_caudata.animation.json");
//    }
//
//}
