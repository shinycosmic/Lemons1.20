package net.lemon.animalia.registry;

import net.lemon.animalia.Animalia;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class AnimaliaSound {
    public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(Registries.SOUND_EVENT, Animalia.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> MUNTIACUS_MUNTJAK_BARK = registerSound("entity.muntiacus_muntjak.bark");
    public static final DeferredHolder<SoundEvent, SoundEvent> GALICTIS_GRUMBLE = registerSound("entity.galictis_vittata.grumble");
    public static final DeferredHolder<SoundEvent, SoundEvent> GALICTIS_BARK = registerSound("entity.galictis_vittata.bark");
    public static final DeferredHolder<SoundEvent, SoundEvent> HYSTRIX_RATTLE = registerSound("entity.hystrix_cristata.rattle");
    public static final DeferredHolder<SoundEvent, SoundEvent> EUDYPTULA_MINOR_AMBIENT = registerSound("entity.eudyptula_minor.ambient");
    public static final DeferredHolder<SoundEvent, SoundEvent> EUDYPTULA_MINOR_LONG = registerSound("entity.eudyptula_minor.long");
    public static final DeferredHolder<SoundEvent, SoundEvent> EUDYPTULA_MINOR_SHORT = registerSound("entity.eudyptula_minor.short");

    private static DeferredHolder<SoundEvent, SoundEvent> registerSound(String name) {
        return REGISTRY.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(Animalia.MODID, name)));
    }

    public static void register(IEventBus eventBus) {
        REGISTRY.register(eventBus);
    }
}
