package net.lemon.animalia.entity.model;

import net.lemon.animalia.Animalia;
import net.lemon.animalia.entity.bases.AnimaliaGenericEgg;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;

public class AnimaliaGenericEggModel extends AnimaliaCustomModel<AnimaliaGenericEgg> {
    private static String name(AnimaliaGenericEgg egg) {
        return ForgeRegistries.ENTITY_TYPES.getKey(egg.getType()).getPath();
    }

    public ResourceLocation getModelResource(AnimaliaGenericEgg object) {
        return new ResourceLocation(Animalia.MODID, "geo/" + name(object) + ".geo.json");
    }

    public ResourceLocation getTextureResource(AnimaliaGenericEgg object) {
        return new ResourceLocation(Animalia.MODID, "textures/entity/" + name(object) + ".png");
    }

    public ResourceLocation getAnimationResource(AnimaliaGenericEgg animatable) {
        return new ResourceLocation(Animalia.MODID, "animations/" + name(animatable) + ".animation.json");
    }
}