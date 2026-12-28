//package net.lemon.animalia.entity.model.field;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.land.MuntiacusEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.resources.ResourceLocation;
//
//public class MuntiacusMuntjakModel extends AnimaliaCustomModel<MuntiacusEntity> {
//    public ResourceLocation getModelResource(MuntiacusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babymuntjac.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/muntiacus_muntjak.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(MuntiacusEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babymuntjac.png");
//        }
//        if(object.getGender() == 0) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/muntiacus_muntjak_female.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/muntiacus_muntjak_male.png");
//    }
//
//    public ResourceLocation getAnimationResource(MuntiacusEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babymuntjac.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/muntiacus_muntjak.animation.json");
//    }
//}
