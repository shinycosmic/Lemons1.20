//package net.lemon.animalia.entity.model.fish;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.HeterocongerEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//
//public class HeterocongerModel extends AnimaliaCustomModel<HeterocongerEntity> {
//    public ResourceLocation getModelResource(HeterocongerEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babyeel.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/heteroconger.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(HeterocongerEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babypeacockeel.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".png");
//    }
//
//    public ResourceLocation getAnimationResource(HeterocongerEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babyeel.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/heteroconger.animation.json");
//    }
//}
