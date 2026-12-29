package net.lemon.animalia.datagen;

import net.lemon.animalia.Animalia;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    public ModRecipeProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pRegistries) {
        super(pOutput, pRegistries);
    }

    /***
     * Because certain things are hard-coded in vanilla, you will have to copy some vanilla methods to modify
     *
     * Usage Ex:
     *      oreSmelting(pWriter,
     *          [LIST OF ITEMS THAT SMELT INTO THE SAME ITEM],
     *          RecipeCategory.MISC (or anything else),
     *          ModItems.ITEM THIS RECIPE IS FOR,
     *          Experience number (0.25f),
     *          Cooking time (100, 200, etc),
     *          pGroup < IDK what this is, maybe just name it all lowercase "name of item it smelts to")
     *
     *
     *
     * Shaped Recipes and Shapeless Recipes are hit-or-miss with datagen, but effectively the pattern is the 3x3 grid and S is defined as the inputitem
     * You can also define more input items with more Char tags.
     *      ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.OUTPUT_ITEM.get()
     *          .pattern("SSS")
     *          .pattern("SSS")
     *          .pattern("SSS")
     *          .define('S', ModItems.INPUT_ITEM.get())
     *          .unlockedBy(getHasName(ModItems.INPUT_ITEM.get()), has(ModItems.INPUT_ITEM.get()))
     *          .save(pWriter);
     *
     *
     *      ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.OUTPUT_ITEM.get(), numberToOutput)
     *          .requires(ModBlocks.INPUT_ITEM.get())
     *          .unlockedBy(getHasName(ModBlocks.INPUT_ITEM.get()), has(ModBlocks.INPUT_ITEM.get()))
     *          .save(pWriter);
     *
     * nineBlockStorageRecipes in the RecipeProvider function also does this shapeless with 9 blocks but may need some modifications
     *
     * @param pWriter
     */
    @Override
    protected void buildRecipes(RecipeOutput pWriter) {

    }
}
