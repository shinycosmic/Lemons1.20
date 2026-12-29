package net.lemon.animalia.registry;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.lemon.animalia.Animalia;
import net.lemon.animalia.util.AddItemModifier;
import net.lemon.animalia.util.LootConditionBiomeTag;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.predicates.LootItemConditionType;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModLootModifiers {
    public static final DeferredRegister<MapCodec<? extends IGlobalLootModifier>> LOOT_MODIFIER_SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, Animalia.MODID);

    public static final DeferredHolder<MapCodec<? extends IGlobalLootModifier>, MapCodec<? extends IGlobalLootModifier>> ADD_ITEM =
            LOOT_MODIFIER_SERIALIZERS.register("add_item", AddItemModifier.CODEC);

    public static final DeferredRegister<LootItemConditionType> LOOT_CONDITIONS =
            DeferredRegister.create(Registries.LOOT_CONDITION_TYPE, Animalia.MODID);

    public static final DeferredHolder<LootItemConditionType, LootItemConditionType> BIOME_TAG =
            LOOT_CONDITIONS.register("biome_tag", () -> new LootItemConditionType(LootConditionBiomeTag.CODEC));

    public static void register(IEventBus eventBus) {
        LOOT_MODIFIER_SERIALIZERS.register(eventBus);
        LOOT_CONDITIONS.register(eventBus);
    }
}
