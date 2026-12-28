package net.lemon.animalia.registry;

import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties RAW_ICEFISH = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(2.5f).build();
    public static final FoodProperties RAW_FISH = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(1.0f).build();
    public static final FoodProperties FISH_FOOD = new FoodProperties.Builder()
            .nutrition(1).saturationModifier(1.0f).build();
    public static final FoodProperties RAW_VENISON = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(2.0f).build();
    public static final FoodProperties COOKED_VENISON = new FoodProperties.Builder()
            .nutrition(6).saturationModifier(6.0f).build();
    public static final FoodProperties COOKED_FISH = new FoodProperties.Builder()
            .nutrition(4).saturationModifier(4.0f).build();
    public static final FoodProperties COOKED_LARGE_MAMMAL = new FoodProperties.Builder()
            .nutrition(8).saturationModifier(8.0f).build();
    public static final FoodProperties COOKED_SHARK = new FoodProperties.Builder()
            .nutrition(5).saturationModifier(5.0f).build();
}
