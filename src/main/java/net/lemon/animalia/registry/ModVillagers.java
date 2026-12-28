//package net.lemon.animalia.registry;
//
//import com.google.common.collect.ImmutableSet;
//import net.lemon.animalia.Animalia;
//import net.minecraft.core.registries.Registries;
//import net.minecraft.sounds.SoundEvents;
//import net.minecraft.world.entity.ai.village.poi.PoiType;
//import net.minecraft.world.entity.npc.VillagerProfession;
//import net.neoforged.bus.api.IEventBus;
//import net.neoforged.neoforge.registries.DeferredRegister;
//import net.neoforged.neoforge.registries.DeferredHolder;
//
//public class ModVillagers {
//    public static final DeferredRegister<PoiType> POI_TYPES =
//            DeferredRegister.create(Registries.POINT_OF_INTEREST_TYPE, Animalia.MODID);
//    public static final DeferredRegister<VillagerProfession> VILLAGER_PROFESSIONS =
//            DeferredRegister.create(Registries.VILLAGER_PROFESSION, Animalia.MODID);
//
//
//    public static final DeferredHolder<PoiType, PoiType> AQUARIST_POI = POI_TYPES.register("aquarist_poi",
//        () -> new PoiType(ImmutableSet.copyOf(ModBlocks.FILTER_TRAP.get().getStateDefinition().getPossibleStates()), 1, 1));
//
//    public static final DeferredHolder<VillagerProfession, VillagerProfession> AQUARIST =
//            VILLAGER_PROFESSIONS.register("aquarist", () -> new VillagerProfession("aquarist",
//                    holder -> holder.get() == AQUARIST_POI.get(), holder -> holder.get() == AQUARIST_POI.get(),
//                    ImmutableSet.of(), ImmutableSet.of(), SoundEvents.VILLAGER_WORK_FISHERMAN));
//
//
//    public static void register(IEventBus eventBus) {
//        POI_TYPES.register(eventBus);
//        VILLAGER_PROFESSIONS.register(eventBus);
//    }
//}
