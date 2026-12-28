//package net.lemon.animalia.registry.creativetabs;
//
//import net.lemon.animalia.registry.ModEntities;
//import net.minecraft.world.item.CreativeModeTab;
//import net.minecraft.world.item.Item;
//import net.neoforged.neoforge.registries.DeferredHolder;
//
//public class AnimaliaMobsTab {
//
//    public static void displayItems(CreativeModeTab.Output output) {
//        for (DeferredHolder<Item, Item> egg : ModEntities.SPAWN_EGGS.getEntries()) {
//            output.accept(egg.get());
//        }
//        for (DeferredHolder<Item, Item> bucket : ModEntities.BUCKETS.getEntries()) {
//            output.accept(bucket.get());
//        }
//    }
//}