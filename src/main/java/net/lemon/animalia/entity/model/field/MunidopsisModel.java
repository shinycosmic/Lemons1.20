//package net.lemon.animalia.entity.model.field;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.WalkingCrustaceanEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//
//public class MunidopsisModel extends AnimaliaCustomModel<WalkingCrustaceanEntity> {
//    public ResourceLocation getModelResource(WalkingCrustaceanEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/munidopsis.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(WalkingCrustaceanEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".png");
//    }
//
//    public ResourceLocation getAnimationResource(WalkingCrustaceanEntity animatable) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/munidopsis.animation.json");
//    }
//}
