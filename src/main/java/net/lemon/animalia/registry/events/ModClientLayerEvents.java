//package net.lemon.animalia.registry.events;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.client.player.capability.StickingProjectileType;
//import net.lemon.animalia.client.player.capability.StickingProjectileTypes;
//import net.lemon.animalia.compat.curios.holonet.HolonetModel;
//import net.lemon.animalia.entity.projectiles.QuillProjectile;
//import net.lemon.animalia.entity.render.layer.StickingProjectileLayer;
//import net.minecraft.client.model.HumanoidModel;
//import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
//import net.minecraft.client.renderer.entity.EntityRenderer;
//import net.minecraft.client.renderer.entity.LivingEntityRenderer;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.LivingEntity;
//import net.neoforged.api.distmarker.Dist;
//import net.neoforged.neoforge.client.event.EntityRenderersEvent;
//import net.neoforged.bus.api.SubscribeEvent;
//import net.neoforged.fml.common.EventBusSubscriber;
//import org.jetbrains.annotations.Nullable;
//
//import java.util.Map;
//import java.util.function.Function;
//
//@EventBusSubscriber(modid = Animalia.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
//public class ModClientLayerEvents {
//    private static final Map<StickingProjectileType, Function<LivingEntity, ? extends Entity>> STICKING_PROJECTILES = Map.of(
//            StickingProjectileTypes.QUILL, entity -> new QuillProjectile(entity.level(), entity.getX(), entity.getY(), entity.getZ()));
//
//    @SubscribeEvent
//    public static void addLayers(EntityRenderersEvent.AddLayers event) {
//        EntityRenderDispatcher dispatcher = event.getContext().getEntityRenderDispatcher();
//        for (EntityRenderer<?> renderer : dispatcher.getSkinMap().values()) {
//            attachStickingProjectiles(renderer, dispatcher);
//        }
//        for (EntityRenderer<?> renderer : dispatcher.renderers.values()) {
//            attachStickingProjectiles(renderer, dispatcher);
//        }
//    }
//
//    @SubscribeEvent
//    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
//        event.registerLayerDefinition(HolonetModel.WIDE, () -> HolonetModel.create(false));
//        event.registerLayerDefinition(HolonetModel.SLIM, () -> HolonetModel.create(true));
//
//    }
//
//    @SuppressWarnings({"unchecked", "rawtypes"})
//    private static void attachStickingProjectiles(@Nullable EntityRenderer<?> renderer, EntityRenderDispatcher dispatcher) {
//        if (renderer instanceof LivingEntityRenderer living && living.getModel() instanceof HumanoidModel) {
//            STICKING_PROJECTILES.forEach((type, factory) -> living.addLayer(new StickingProjectileLayer(living, dispatcher, type, factory)));
//        }
//    }
//}