//package net.lemon.animalia.datagen;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.registry.ModBlocks;
//import net.lemon.animalia.registry.ModItems;
//import net.lemon.animalia.registry.ModTags;
//import net.minecraft.core.HolderLookup;
//import net.minecraft.data.PackOutput;
//import net.minecraft.data.tags.ItemTagsProvider;
//import net.minecraft.tags.ItemTags;
//import net.minecraft.world.item.Items;
//import net.minecraft.world.level.block.Block;
//import net.neoforged.neoforge.common.Tags;
//import net.neoforged.neoforge.common.data.ExistingFileHelper;
//
//import javax.annotation.Nullable;
//import java.util.concurrent.CompletableFuture;
//
//public class ModItemTagGenerator extends ItemTagsProvider {
//
//    public ModItemTagGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
//        super(pOutput, pLookupProvider, pBlockTags, Animalia.MODID, existingFileHelper);
//    }
//
//    @Override
//    protected void addTags(HolderLookup.Provider pProvider) {
//        tag(ItemTags.FISHES).add(ModItems.RAW_ICEFISH.get());
//        tag(ItemTags.FISHES).add(ModItems.RAW_FISH.get());
//
//        tag(Tags.Items.EGGS).add(ModItems.FISH_EGG.get());
//        tag(Tags.Items.EGGS).add(ModItems.MOUND_FISH_EGG.get());
//        tag(Tags.Items.EGGS).add(ModItems.BETTA_FISH_EGG.get());
//        tag(Tags.Items.EGGS).add(ModItems.AMPHIBIAN_EGG.get());
//        tag(Tags.Items.EGGS).add(ModItems.INSECT_EGG.get());
//
//        tag(ModTags.Items.TO_COOKED_FISH).add(ModItems.RAW_FISH.get());
//        tag(ModTags.Items.TO_COOKED_FISH).add(ModItems.RAW_ICEFISH.get());
//
//        tag(ModTags.Items.RAW_CRUSTACEAN).add(ModItems.PROCAMBARUS_CLARKII.get());
//        tag(ModTags.Items.RAW_CRUSTACEAN).add(ModItems.PROCAMBARUS_ALLENI.get());
//        tag(ModTags.Items.RAW_CRUSTACEAN).add(ModItems.PROCAMBARUS_VIRGINALIS.get());
//        tag(ModTags.Items.RAW_CRUSTACEAN).add(ModItems.PROCAMBARUS_LUCIFUGUS.get());
//
//        tag(ModTags.Items.CRUSTACEAN).addTag(ModTags.Items.RAW_CRUSTACEAN);
//        tag(ModTags.Items.CRUSTACEAN).add(ModItems.AMPHIPOD.get());
//        tag(ModTags.Items.CRUSTACEAN).add(ModItems.GIGANTOCYPRIS.get());
//        tag(ModTags.Items.CRUSTACEAN).add(ModItems.ARTEMIA.get());
//        tag(ModTags.Items.CRUSTACEAN).add(ModItems.RAW_CRUSTACEAN.get());
//        tag(ModTags.Items.CRUSTACEAN).add(ModItems.FISH_FOOD.get());
//
//        tag(ModTags.Items.INVERTEBRATE).addTag(ModTags.Items.CRUSTACEAN);
//        tag(ModTags.Items.INVERTEBRATE).add(ModItems.TERMITE.get());
//        tag(ModTags.Items.INVERTEBRATE).add(ModItems.WORM.get());
//        tag(ModTags.Items.INVERTEBRATE).add(ModItems.GRUB.get());
//        tag(ModTags.Items.INVERTEBRATE).add(ModItems.COOKED_CRUSTACEAN.get());
//
//        tag(ModTags.Items.AQUATIC_PLANT).add(Items.KELP);
//        tag(ModTags.Items.AQUATIC_PLANT).add(Items.SEAGRASS);
//        tag(ModTags.Items.AQUATIC_PLANT).add(ModBlocks.ALGAE_MAT.get().asItem());
//        tag(ModTags.Items.AQUATIC_PLANT).add(ModItems.FISH_FOOD.get());
//
//        tag(ModTags.Items.FISH_FOOD).addTag(ModTags.Items.AQUATIC_PLANT);
//        tag(ModTags.Items.FISH_FOOD).add(ModItems.FISH_FOOD.get());
//        tag(ModTags.Items.FISH_FOOD).add(ModItems.WORM.get());
//        tag(ModTags.Items.FISH_FOOD).add(ModItems.ARTEMIA.get());
//        tag(ModTags.Items.FISH_FOOD).add(ModItems.GIGANTOCYPRIS.get());
//        tag(ModTags.Items.FISH_FOOD).add(ModItems.AMPHIPOD.get());
//        tag(ModTags.Items.FISH_FOOD).add(ModItems.RAW_CRUSTACEAN.get());
//        tag(ModTags.Items.FISH_FOOD).addTag(Tags.Items.SEEDS);
//        tag(ModTags.Items.FISH_FOOD).add(ModItems.INSECT_EGG.get());
//
//        tag(ModTags.Items.BIVALVES).add(ModBlocks.CREAM_MUSSEL.get().asItem());
//        tag(ModTags.Items.BIVALVES).add(ModBlocks.YELLOW_MUSSEL.get().asItem());
//        tag(ModTags.Items.BIVALVES).add(ModBlocks.BLUE_MUSSEL.get().asItem());
//        tag(ModTags.Items.BIVALVES).add(ModBlocks.BLACK_MUSSEL.get().asItem());
//        tag(ModTags.Items.BIVALVES).add(ModBlocks.ALGAE_CRUSTED_MUSSEL.get().asItem());
//        tag(ModTags.Items.BIVALVES).add(ModBlocks.SWAN_MUSSEL.get().asItem());
//
//        tag(ModTags.Items.DUROPHAGOUS).addTag(ModTags.Items.BIVALVES);
//        tag(ModTags.Items.DUROPHAGOUS).add(ModItems.BIVALVE_MEAT.get());
//        tag(ModTags.Items.DUROPHAGOUS).add(ModBlocks.PING_PONG_TREE_SPONGE.get().asItem());
//        tag(ModTags.Items.DUROPHAGOUS).add(ModBlocks.HARP_SPONGE.get().asItem());
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.SPONGE);
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.NAUTILUS_SHELL);
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.HORN_CORAL, Items.HORN_CORAL_BLOCK, Items.HORN_CORAL_FAN);
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.BRAIN_CORAL, Items.BRAIN_CORAL_BLOCK, Items.BRAIN_CORAL_FAN);
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.TUBE_CORAL, Items.TUBE_CORAL_BLOCK, Items.TUBE_CORAL_FAN);
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.FIRE_CORAL, Items.FIRE_CORAL_BLOCK, Items.FIRE_CORAL_FAN);
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.BUBBLE_CORAL, Items.BUBBLE_CORAL_BLOCK, Items.BUBBLE_CORAL_FAN);
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.DEAD_HORN_CORAL, Items.DEAD_HORN_CORAL_BLOCK, Items.DEAD_HORN_CORAL_FAN);
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.DEAD_BRAIN_CORAL, Items.DEAD_BRAIN_CORAL_BLOCK, Items.DEAD_BRAIN_CORAL_FAN);
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.DEAD_TUBE_CORAL, Items.DEAD_TUBE_CORAL_BLOCK, Items.DEAD_TUBE_CORAL_FAN);
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.DEAD_FIRE_CORAL, Items.DEAD_FIRE_CORAL_BLOCK, Items.DEAD_FIRE_CORAL_FAN);
//        tag(ModTags.Items.DUROPHAGOUS).add(Items.DEAD_BUBBLE_CORAL, Items.DEAD_BUBBLE_CORAL_BLOCK, Items.DEAD_BUBBLE_CORAL_FAN);
//
//        tag(ModTags.Items.FRUITS_SEEDS).addTag(Tags.Items.CROPS);
//        tag(ModTags.Items.FRUITS_SEEDS).addTag(Tags.Items.SEEDS);
//        tag(ModTags.Items.FRUITS_SEEDS).add(Items.APPLE);
//        tag(ModTags.Items.FRUITS_SEEDS).add(Items.MELON_SLICE);
//        tag(ModTags.Items.FRUITS_SEEDS).add(Items.PUMPKIN);
//        tag(ModTags.Items.FRUITS_SEEDS).add(Items.COCOA_BEANS);
//        tag(ModTags.Items.FRUITS_SEEDS).add(Items.SWEET_BERRIES);
//
//        tag(ModTags.Items.LAND_MEATS).add(Items.BEEF);
//        tag(ModTags.Items.LAND_MEATS).add(Items.PORKCHOP);
//        tag(ModTags.Items.LAND_MEATS).add(Items.CHICKEN);
//        tag(ModTags.Items.LAND_MEATS).add(Items.MUTTON);
//        tag(ModTags.Items.LAND_MEATS).add(Items.RABBIT);
//        tag(ModTags.Items.LAND_MEATS).add(ModItems.RAW_VENISON.get());
//        tag(ModTags.Items.LAND_MEATS).add(ModItems.RAW_BIRD.get());
//
//        tag(ModTags.Items.MEATS).addTag(ModTags.Items.LAND_MEATS);
//        tag(ModTags.Items.MEATS).addTag(ItemTags.FISHES);
//
//        tag(ModTags.Items.SEAFOOD).addTag(ItemTags.FISHES);
//        tag(ModTags.Items.SEAFOOD).addTag(ModTags.Items.BIVALVES);
//        tag(ModTags.Items.SEAFOOD).addTag(ModTags.Items.CRUSTACEAN);
//        tag(ModTags.Items.SEAFOOD).add(ModItems.BIVALVE_MEAT.get());
//
//        tag(ModTags.Items.BAMBOOS).add(Items.BAMBOO);
//
//        tag(ModTags.Items.FORGE_RAW_MEAT).add(ModItems.RAW_VENISON.get());
//        tag(ModTags.Items.FORGE_RAW_MEAT).add(ModItems.RAW_SMALL_MAMMAL.get());
//        tag(ModTags.Items.FORGE_RAW_MEAT).add(ModItems.RAW_LARGE_MAMMAL.get());
//        tag(ModTags.Items.FORGE_RAW_MEAT).add(ModItems.RAW_BIRD.get());
//
//        tag(ModTags.Items.FORGE_RAW_FISHES).add(ModItems.RAW_FISH.get());
//        tag(ModTags.Items.FORGE_RAW_FISHES).add(ModItems.RAW_ICEFISH.get());
//        tag(ModTags.Items.FORGE_RAW_FISHES).add(ModItems.RAW_SHARK.get());
//
//        tag(ModTags.Items.FORGE_COOKED_FISHES).add(ModItems.COOKED_FISH.get());
//        tag(ModTags.Items.FORGE_COOKED_FISHES).add(ModItems.COOKED_SHARK.get());
//
//    }
//}
