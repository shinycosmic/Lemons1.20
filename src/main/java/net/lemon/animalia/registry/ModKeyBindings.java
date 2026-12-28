package net.lemon.animalia.registry;

import net.lemon.animalia.Animalia;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = Animalia.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModKeyBindings {

    public static final KeyMapping OPEN_HOLONET = new KeyMapping(
            "key.wildlifeexplorers.open_holonet",
            GLFW.GLFW_KEY_G,
            "key.categories.wildlifeexplorers"
    );

    @SubscribeEvent
    public static void onRegisterKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_HOLONET);
    }
}