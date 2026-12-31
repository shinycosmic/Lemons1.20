package net.lemon.animalia.registry;

import net.lemon.animalia.Animalia;
import net.lemon.animalia.client.player.capability.HolonetCapability;
import net.lemon.animalia.client.player.capability.StickingProjectilesCapability;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> WE_ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, Animalia.MODID);

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<HolonetCapability>> HOLONET =
            WE_ATTACHMENT_TYPES.register("holonet_discovery", () -> AttachmentType.serializable(HolonetCapability::new).copyOnDeath().build());

    public static final DeferredHolder<AttachmentType<?>, AttachmentType<StickingProjectilesCapability>> STICKING_PROJECTILES =
            WE_ATTACHMENT_TYPES.register("sticking_projectiles", () -> AttachmentType.builder(StickingProjectilesCapability::new).build());

    public static void register(IEventBus eventBus) {
        WE_ATTACHMENT_TYPES.register(eventBus);
    }
}