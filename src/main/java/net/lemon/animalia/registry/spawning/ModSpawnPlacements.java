//package net.lemon.animalia.registry.spawning;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.registry.ModEntities;
//import net.lemon.animalia.registry.ModMobCategories;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.MobCategory;
//import net.minecraft.world.entity.SpawnPlacements;
//import net.minecraft.world.level.levelgen.Heightmap;
//import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
//import net.neoforged.bus.api.SubscribeEvent;
//import net.neoforged.fml.common.EventBusSubscriber;
//import net.neoforged.neoforge.registries.DeferredHolder;
//import org.jetbrains.annotations.Nullable;
//
//@EventBusSubscriber(modid = Animalia.MODID, bus = EventBusSubscriber.Bus.MOD)
//public class ModSpawnPlacements {
//
//    @SubscribeEvent
//    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
//        for (DeferredHolder<EntityType<?>, EntityType<?>> entry : ModEntities.ENTITY_TYPES.getEntries()) {
//            EntityType<?> type = entry.get();
//            SpawnPlacements.Type placement = placementFor(type.getCategory());
//            if (placement != null) {
//                register(event, type, placement);
//            }
//        }
//    }
//
//    @Nullable
//    private static SpawnPlacements.Type placementFor(MobCategory category) {
//        if (category == ModMobCategories.ANIMALIA_FISH || category == ModMobCategories.ANIMALIA_SCHOOL_FISH
//                || category == ModMobCategories.ANIMALIA_WATER_STRUCTURE || category == ModMobCategories.ANIMALIA_JELLY || category == ModMobCategories.ANIMALIA_CEPHALOPOD
//                || category == ModMobCategories.ANIMALIA_FRESHWATER_FISH || category == ModMobCategories.ANIMALIA_SHARK
//                || category == ModMobCategories.ANIMALIA_WATER_INVERTEBRATE|| category == ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH
//                || category == ModMobCategories.ANIMALIA_SEMIAQUATIC|| category == ModMobCategories.ANIMALIA_AQUATIC_CRITTER) {
//            return SpawnPlacements.Type.IN_WATER;
//        }
//        if (category == ModMobCategories.ANIMALIA_LAND|| category == ModMobCategories.ANIMALIA_LAND_STRUCTURE || category == ModMobCategories.ANIMALIA_INVERTEBRATE) {
//            return SpawnPlacements.Type.ON_GROUND;
//        }
//        if (category == ModMobCategories.ANIMALIA_FLIER) {
//            return SpawnPlacements.Type.NO_RESTRICTIONS;
//        }
//        return null;
//    }
//
//    private static <T extends Entity> void register(RegisterSpawnPlacementsEvent event, EntityType<T> type, SpawnPlacements.Type placement) {
//        event.register(type, placement, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
//                (entityType, level, reason, pos, random) -> true,
//                RegisterSpawnPlacementsEvent.Operation.REPLACE);
//    }
//}