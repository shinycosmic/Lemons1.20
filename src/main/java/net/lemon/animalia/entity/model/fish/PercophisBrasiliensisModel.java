//package net.lemon.animalia.entity.model.fish;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.ToothfishEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//
//public class PercophisBrasiliensisModel extends AnimaliaCustomModel<ToothfishEntity> {
//    public ResourceLocation getModelResource(ToothfishEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babynotothen.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/percophis_brasiliensis.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(ToothfishEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babygenericnotothen.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/percophis_brasiliensis.png");
//    }
//
//    public ResourceLocation getAnimationResource(ToothfishEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babynotothen.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/percophis_brasiliensis.animation.json");
//    }
//}
