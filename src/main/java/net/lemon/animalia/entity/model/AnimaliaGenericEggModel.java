package net.lemon.animalia.entity.model;

import net.lemon.animalia.Animalia;
import net.lemon.animalia.entity.bases.AnimaliaGenericEgg;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;

public class AnimaliaGenericEggModel extends AnimaliaCustomModel<AnimaliaGenericEgg> {
    private static String name(AnimaliaGenericEgg egg) {
        return BuiltInRegistries.ENTITY_TYPE.getKey(egg.getType()).getPath();
    }

    public ResourceLocation getModelResource(AnimaliaGenericEgg object) {
        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "geo/" + name(object) + ".geo.json");
    }

    public ResourceLocation getTextureResource(AnimaliaGenericEgg object) {
        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/entity/" + name(object) + ".png");
    }

    public ResourceLocation getAnimationResource(AnimaliaGenericEgg animatable) {
        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "animations/" + name(animatable) + ".animation.json");
    }
}