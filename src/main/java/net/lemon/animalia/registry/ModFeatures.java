//package net.lemon.animalia.registry;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.worldgen.feature.TermiteMoundConfiguration;
//import net.lemon.animalia.worldgen.feature.TermiteMoundFeature;
//import net.minecraft.core.registries.Registries;
//import net.minecraft.world.level.levelgen.feature.Feature;
//import net.neoforged.bus.api.IEventBus;
//import net.neoforged.neoforge.registries.DeferredRegister;
//import net.neoforged.neoforge.registries.DeferredHolder;
//
//public class ModFeatures {
//    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, Animalia.MODID);
//
//    public static final DeferredHolder<Feature<?>, Feature<TermiteMoundConfiguration>> TERMITE_MOUND =
//            FEATURES.register("termite_mound", () -> new TermiteMoundFeature(TermiteMoundConfiguration.CODEC));
//
//    public static void register(IEventBus eventBus) {
//        FEATURES.register(eventBus);
//    }
//}