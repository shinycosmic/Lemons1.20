package net.lemon.animalia.registry;

import net.minecraft.world.entity.MobCategory;

public class ModMobCategories {
    //revert the top 3 to 16, 32 and 12 after more mobs are added per biome, shark cap to 6
    public static final int FISH_CAP = 10;
    public static final int SCHOOL_FISH_CAP = 20;
    public static final int FRESHWATER_FISH_CAP = 8;
    public static final int JELLY_CAP = 4;
    public static final int SHARK_CAP = 2;
    public static final int BOTTOM_DWELLER_FISH_CAP = 8;
    public static final int AQUATIC_CRITTER = 8;
    public static final int INVERTEBRATE_CAP = 8;
    public static final int CEPHALOPOD_CAP = 4;
    public static final int WATER_INVERTEBRATE_CAP = 6;
    public static final int LAND_CAP = 20;
    public static final int SEMIAQUATIC_CAP = 8;
    public static final int FLIER_CAP = 8;
    public static final int WATER_STRUCTURE_CAP = 6;
    public static final int LAND_STRUCTURE_CAP = 6;

    public static final MobCategory ANIMALIA_FISH = MobCategory.valueOf("WILDLIFEEXPLORERS_FISH");
    public static final MobCategory ANIMALIA_SCHOOL_FISH = MobCategory.valueOf("WILDLIFEEXPLORERS_SCHOOL_FISH");
    public static final MobCategory ANIMALIA_FRESHWATER_FISH = MobCategory.valueOf("WILDLIFEEXPLORERS_FRESHWATER_FISH");
    public static final MobCategory ANIMALIA_JELLY = MobCategory.valueOf("WILDLIFEEXPLORERS_JELLY");
    public static final MobCategory ANIMALIA_SHARK = MobCategory.valueOf("WILDLIFEEXPLORERS_SHARK");
    public static final MobCategory ANIMALIA_BOTTOM_DWELLER_FISH = MobCategory.valueOf("WILDLIFEEXPLORERS_BOTTOM_DWELLER_FISH");
    public static final MobCategory ANIMALIA_AQUATIC_CRITTER = MobCategory.valueOf("WILDLIFEEXPLORERS_AQUATIC_CRITTER");
    public static final MobCategory ANIMALIA_INVERTEBRATE = MobCategory.valueOf("WILDLIFEEXPLORERS_INVERTEBRATE");
    public static final MobCategory ANIMALIA_CEPHALOPOD = MobCategory.valueOf("WILDLIFEEXPLORERS_CEPHALOPOD");
    public static final MobCategory ANIMALIA_WATER_INVERTEBRATE = MobCategory.valueOf("WILDLIFEEXPLORERS_WATER_INVERTEBRATE");
    public static final MobCategory ANIMALIA_LAND = MobCategory.valueOf("WILDLIFEEXPLORERS_LAND");
    public static final MobCategory ANIMALIA_SEMIAQUATIC = MobCategory.valueOf("WILDLIFEEXPLORERS_SEMIAQUATIC");
    public static final MobCategory ANIMALIA_FLIER = MobCategory.valueOf("WILDLIFEEXPLORERS_FLIER");
    public static final MobCategory ANIMALIA_WATER_STRUCTURE = MobCategory.valueOf("WILDLIFEEXPLORERS_WATER_STRUCTURE");
    public static final MobCategory ANIMALIA_LAND_STRUCTURE = MobCategory.valueOf("WILDLIFEEXPLORERS_LAND_STRUCTURE");

    public static void bootstrap() {
    }
}