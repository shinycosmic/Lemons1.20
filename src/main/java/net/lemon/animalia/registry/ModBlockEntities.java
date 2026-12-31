package net.lemon.animalia.registry;

import net.lemon.animalia.Animalia;
import net.lemon.animalia.block.entities.FilterTrapBlockEntity;
//import net.lemon.animalia.block.entities.MoundNestBlockEntity;
import net.lemon.animalia.block.entities.MoundNestBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Animalia.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<FilterTrapBlockEntity>> FILTER_TRAP_BE =
            BLOCK_ENTITIES.register("filter_trap_be", () ->
                    BlockEntityType.Builder.of(FilterTrapBlockEntity::new, ModBlocks.FILTER_TRAP.get()).build(null));

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<MoundNestBlockEntity>> MOUND_NEST_BE =
            BLOCK_ENTITIES.register("mound_nest_be", () ->
                    BlockEntityType.Builder.of(MoundNestBlockEntity::new, ModBlocks.MOUND_NEST.get()).build(null));

    public static void register(IEventBus bus) {
        BLOCK_ENTITIES.register(bus);
    }
}
