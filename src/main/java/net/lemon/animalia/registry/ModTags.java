package net.lemon.animalia.registry;

import net.lemon.animalia.Animalia;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {

        public static final TagKey<Block> FOLIAGE = tag("foliage");
        public static final TagKey<Block> SHELLS = tag("shells");
        public static final TagKey<Block> TERMITE_MOUNDS = tag("termite_mounds");
        public static final TagKey<Block> CROSS_PLANTS = tag("cross_plants");
        public static final TagKey<Block> AQUATIC_PLANTS = tag("aquatic_plants");
        public static final TagKey<Block> FORAGEABLE = tag("forageable");
        public static final TagKey<Block> SOFT_CLIMBABLE = tag("soft_climbable");


        private static TagKey<Block> tag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(Animalia.MODID, name));
        }
    }

    public static class Items {
        public static final TagKey<Item> CRUSTACEAN = tag("crustacean");
        public static final TagKey<Item> RAW_CRUSTACEAN = tag("raw_crustacean");
        public static final TagKey<Item> FISH_FOOD = tag("fish_food");
        public static final TagKey<Item> INVERTEBRATE = tag("invertebrate");
        public static final TagKey<Item> AQUATIC_PLANT = tag("aquatic_plant");
        public static final TagKey<Item> DUROPHAGOUS = tag("durophagous");
        public static final TagKey<Item> TO_COOKED_FISH = tag("to_cooked_fish");
        public static final TagKey<Item> BIVALVES = tag("bivalves");
        public static final TagKey<Item> FRUITS_SEEDS = tag("fruits_seeds");
        public static final TagKey<Item> LAND_MEATS = tag("land_meats");
        public static final TagKey<Item> FISH = tag("fish");
        public static final TagKey<Item> MEATS = tag("meats");
        public static final TagKey<Item> SEAFOOD = tag("seafood");
        public static final TagKey<Item> BAMBOOS = tag("bamboos");

        public static final TagKey<Item> FORGE_RAW_MEAT = forgeTag("raw_meat");
        public static final TagKey<Item> FORGE_RAW_FISHES = forgeTag("raw_fishes");
        public static final TagKey<Item> FORGE_COOKED_FISHES = forgeTag("cooked_fishes");

        private static TagKey<Item> tag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(Animalia.MODID, name));
        }
        private static TagKey<Item> forgeTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath("forge", name));
        }
    }

    public static class Biomes {
        public static final TagKey<Biome> POLAR_OCEAN = tag("spawns/polar_ocean");
        public static final TagKey<Biome> FRESHWATER = tag("spawns/freshwater");

        private static TagKey<Biome> tag(String name) {
            return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Animalia.MODID, name));
        }
    }

    public static class EntityTypes {
        public static final TagKey<EntityType<?>> FORAGE_FISH = tag("forage_fish");
        public static final TagKey<EntityType<?>> PREDATORS = tag("predators");

        private static TagKey<EntityType<?>> tag(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(Animalia.MODID, name));
        }
    }
}
