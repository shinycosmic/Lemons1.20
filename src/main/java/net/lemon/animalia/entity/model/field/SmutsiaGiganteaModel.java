//package net.lemon.animalia.entity.model.field;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.land.PangolinEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//
//public class SmutsiaGiganteaModel extends AnimaliaCustomModel<PangolinEntity> {
//    public ResourceLocation getModelResource(PangolinEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babypangolin.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/smutsia_gigantea.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(PangolinEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babypangolin.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/smutsia_gigantea.png");
//    }
//
//    public ResourceLocation getAnimationResource(PangolinEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babypangolin.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/smutsia_gigantea.animation.json");
//    }
//}
