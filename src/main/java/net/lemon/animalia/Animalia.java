package net.lemon.animalia;

import com.mojang.logging.LogUtils;
import net.lemon.animalia.client.player.network.ModNetwork;
import net.lemon.animalia.client.screens.FilterTrapScreen;
import net.lemon.animalia.compat.curios.CuriosAnimaliaCompat;
import net.lemon.animalia.config.Config;
import net.lemon.animalia.config.SpawnConfig;
import net.lemon.animalia.registry.*;
import net.lemon.animalia.registry.creativetabs.ModCreativeModeTabs;
import net.lemon.animalia.registry.spawning.BiomeModifiersHandler;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Animalia.MODID)
public class Animalia {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "wildlifeexplorers";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final boolean CURIOS = ModList.get().isLoaded("curios");

    public Animalia(IEventBus modEventBus, ModContainer modContainer) {
        ModMobCategories.bootstrap();
        //register classes
        ModCreativeModeTabs.register(modEventBus);
        ModItems.register(modEventBus);
        ModBlocks.register(modEventBus);
        ModBlockEntities.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModEntities.register(modEventBus);
        ModLootModifiers.register(modEventBus);
        ModFeatures.register(modEventBus);
        ModVillagers.register(modEventBus);
        ModAttachments.register(modEventBus);
        AnimaliaSound.register(modEventBus);
        BiomeModifiersHandler.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);
        modEventBus.addListener(this::addCreative);
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        modContainer.registerConfig(ModConfig.Type.COMMON, SpawnConfig.SPEC, SpawnConfig.FILE_NAME);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
//        HolonetSetup.init();
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
//            AnimaliaRenderInit.init();
            ItemBlockRenderTypes.setRenderLayer(ModBlocks.FILTER_TRAP.get(), RenderType.cutout());

            if(CURIOS) {
                CuriosAnimaliaCompat.init();
            }
        }

        @SubscribeEvent
        public static void registerScreens(RegisterMenuScreensEvent event) {
            event.register(ModMenuTypes.FILTER_TRAP_MENU.get(), FilterTrapScreen::new);
        }
    }
}