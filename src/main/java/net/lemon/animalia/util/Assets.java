package net.lemon.animalia.util;

import net.lemon.animalia.Animalia;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import software.bernie.geckolib.animatable.GeoAnimatable;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class Assets<T extends LivingEntity & GeoAnimatable> {
    private final String id;
    private final List<Function<GeoRenderer<T>, GeoRenderLayer<T>>> layers = new ArrayList<>();
    private ResourceLocation geo;
    private ResourceLocation anim;
    private ResourceLocation texture;
    private ResourceLocation babyGeo;
    private ResourceLocation babyAnim;
    private ResourceLocation babyTexture;
    private boolean translucent;

    public Assets(String id) {
        this.id = id;
        this.model(id).texture(id);
    }

    public Assets<T> geo(String name) {
        this.geo = path("geo/" + name + ".geo.json");
        return this;
    }

    public Assets<T> anim(String name) {
        this.anim = path("animations/" + name + ".animation.json");
        return this;
    }

    public Assets<T> texture(String name) {
        this.texture = path("textures/entity/" + name + ".png");
        return this;
    }

    public Assets<T> model(String name) {
        return this.geo(name).anim(name);
    }

    public Assets<T> baby(String model) {
        return this.baby(model, "baby" + this.id);
    }

    public Assets<T> baby(String model, String texture) {
        this.babyGeo = path("geo/" + model + ".geo.json");
        this.babyAnim = path("animations/" + model + ".animation.json");
        this.babyTexture = path("textures/entity/" + texture + ".png");
        return this;
    }

    public Assets<T> translucent() {
        this.translucent = true;
        return this;
    }

    public boolean isTranslucent() {
        return this.translucent;
    }

    public Assets<T> layer(Function<GeoRenderer<T>, GeoRenderLayer<T>> layer) {
        this.layers.add(layer);
        return this;
    }

    public List<Function<GeoRenderer<T>, GeoRenderLayer<T>>> getLayers() {
        return this.layers;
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