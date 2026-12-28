//package net.lemon.animalia.entity.model.field;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.land.HystrixCristataEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//
//public class HystrixCristataModel extends AnimaliaCustomModel<HystrixCristataEntity> {
//    public ResourceLocation getModelResource(HystrixCristataEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babymongoose.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/hystrix_cristata.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(HystrixCristataEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babymongoose.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/hystrix_cristata.png");
//    }
//
//    public ResourceLocation getAnimationResource(HystrixCristataEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babymongoose.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/hystrix_cristata.animation.json");
//    }
//
//}
