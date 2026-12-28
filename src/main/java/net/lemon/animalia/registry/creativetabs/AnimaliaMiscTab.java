//package net.lemon.animalia.registry.creativetabs;
//
//import net.lemon.animalia.registry.ModBlocks;
//import net.lemon.animalia.registry.ModItems;
//import net.minecraft.world.item.CreativeModeTab;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.level.block.Block;
//import net.neoforged.neoforge.registries.DeferredHolder;
//
//import java.util.List;
//
//public class AnimaliaMiscTab {
//    public static final List<DeferredHolder<Block, ? extends Block>> MISC_BLOCKS = List.of(
//            ModBlocks.FILTER_TRAP,
//            ModBlocks.TERMITE_MOUND,
//            ModBlocks.RED_TERMITE_MOUND
//    );
//
//    public static final List<DeferredHolder<Item, ? extends Item>> MISC_ITEMS = List.of(
//            ModItems.HOLONET
//
//    );
//
//    public static void displayItems(CreativeModeTab.Output output) {
//        MISC_ITEMS.forEach(item -> output.accept(item.get()));
//        MISC_BLOCKS.forEach(item -> output.accept(item.get()));
//    }
//}
