package net.lemon.animalia.registry.spawning;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.lemon.animalia.Animalia;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class BiomeModifiersHandler {
    public static final DeferredRegister<MapCodec<? extends BiomeModifier>> SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, Animalia.MODID);

    public static final DeferredHolder<MapCodec<? extends BiomeModifier>, MapCodec<MobSpawnBiomeModifier>> CONFIG_SPAWNS =
            SERIALIZERS.register("config_spawns", () -> MobSpawnBiomeModifier.CODEC);

    public static void register(IEventBus eventBus) {
        SERIALIZERS.register(eventBus);
    }
}