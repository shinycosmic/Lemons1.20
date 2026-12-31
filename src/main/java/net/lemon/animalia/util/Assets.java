package net.lemon.animalia.util;

import net.lemon.animalia.Animalia;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class Assets {
    private final String id;
    private ResourceLocation geo;
    private ResourceLocation anim;
    private ResourceLocation texture;
    private ResourceLocation babyGeo;
    private ResourceLocation babyAnim;
    private ResourceLocation babyTexture;

    public Assets(String id) {
        this.id = id;
        this.model(id).texture(id);
    }

    public Assets geo(String name) {
        this.geo = path("geo/" + name + ".geo.json");
        return this;
    }

    public Assets anim(String name) {
        this.anim = path("animations/" + name + ".animation.json");
        return this;
    }

    public Assets texture(String name) {
        this.texture = path("textures/entity/" + name + ".png");
        return this;
    }

    public Assets model(String name) {
        return this.geo(name).anim(name);
    }

    public Assets baby(String model) {
        return this.baby(model, "baby" + this.id);
    }

    public Assets baby(String model, String texture) {
        this.babyGeo = path("geo/" + model + ".geo.json");
        this.babyAnim = path("animations/" + model + ".animation.json");
        this.babyTexture = path("textures/entity/" + texture + ".png");
        return this;
    }

    public ResourceLocation getGeo(Entity entity) {
        return isBaby(entity) && this.babyGeo != null ? this.babyGeo : this.geo;
    }

    public ResourceLocation getAnim(Entity entity) {
        return isBaby(entity) && this.babyAnim != null ? this.babyAnim : this.anim;
    }

    public ResourceLocation getTexture(Entity entity) {
        return isBaby(entity) && this.babyTexture != null ? this.babyTexture : this.texture;
    }

    private static boolean isBaby(Entity entity) {
        return entity instanceof LivingEntity living && living.isBaby();
    }

    private static ResourceLocation path(String path) {
        return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, path);
    }
}
