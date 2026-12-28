//package net.lemon.animalia.entity.model.field;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.land.AilurusFulgensEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.world.item.ItemStack;
//import software.bernie.geckolib.cache.object.GeoBone;
//
//public class AilurusFulgensModel extends AnimaliaCustomModel<AilurusFulgensEntity> {
//    public ResourceLocation getModelResource(AilurusFulgensEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/babymongoose.geo.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/ailurus_fulgens.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(AilurusFulgensEntity object) {
//        if(object.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/babyredpanda.png");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".png");
//    }
//
//    public ResourceLocation getAnimationResource(AilurusFulgensEntity animatable) {
//        if(animatable.isBaby()) {
//            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/babymongoose.animation.json");
//        }
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/ailurus_fulgens.animation.json");
//    }
//
//    protected ItemStack getStackForBone(GeoBone bone, AilurusFulgensEntity animatable) {
//        return bone.getName().equals("item") && animatable.isEating() ? animatable.getMainHandItem() : null;
//    }
//
//}
