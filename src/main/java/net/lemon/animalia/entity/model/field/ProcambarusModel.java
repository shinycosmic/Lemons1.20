//package net.lemon.animalia.entity.model.field;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.custom.water.CrayfishEntity;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//
//public class ProcambarusModel extends AnimaliaCustomModel<CrayfishEntity> {
//    public ResourceLocation getModelResource(CrayfishEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/procambarus.geo.json");
//    }
//
//    public ResourceLocation getTextureResource(CrayfishEntity object) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/" + BuiltInRegistries.ENTITY_TYPE.getKey(object.getType()).getPath() + ".png");
//    }
//
//    public ResourceLocation getAnimationResource(CrayfishEntity animatable) {
//        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/procambarus.animation.json");
//    }
//
//    @Override
//    protected boolean shouldTailBend(CrayfishEntity animatable) {
//        return false;
//    }
//}
