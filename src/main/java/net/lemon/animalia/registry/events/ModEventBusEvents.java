package net.lemon.animalia.registry.events;
//
import net.lemon.animalia.Animalia;
//import net.lemon.animalia.client.player.capability.StickingProjectilesCapability;
//import net.lemon.animalia.client.player.capability.StickingProjectilesCapabilityProvider;
//import net.lemon.animalia.entity.bases.helpers.IDimorphism;
//import net.lemon.animalia.client.player.capability.HolonetCapability;
//import net.lemon.animalia.client.player.capability.HolonetCapabilityProvider;
//import net.lemon.animalia.client.player.network.DiscoverSpeciesPacket;
//import net.lemon.animalia.client.player.network.ModNetwork;
//import net.lemon.animalia.client.player.network.SyncAllDiscoveriesPacket;
import net.lemon.animalia.registry.ModBlockEntities;
import net.lemon.animalia.registry.ModEntities;
//import net.lemon.animalia.util.HolonetPages;
//import net.lemon.animalia.util.Scannable;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.server.level.ServerPlayer;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.entity.player.Player;
//import net.neoforged.neoforge.event.AddReloadListenerEvent;
//import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
//import net.minecraftforge.event.entity.living.LivingEvent;
//import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
//import net.neoforged.neoforge.event.entity.player.PlayerEvent;
//import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
//
@EventBusSubscriber(modid = Animalia.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        ModEntities.ATTRIBUTE_SUPPLIERS.forEach((type, attributes) -> event.put(type.get(), attributes.get()));
    }
//
    @SubscribeEvent
    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, ModBlockEntities.FILTER_TRAP_BE.get(), (blockEntity, side) -> blockEntity.getItemHandler());
    }
//
//    @EventBusSubscriber(modid = Animalia.MODID, bus = EventBusSubscriber.Bus.GAME)
//    public static class ForgeEvents {
//
//        private static final ResourceLocation HOLONET_CAP_ID =
//                ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "holonet_discovery");
//
//        private static final ResourceLocation STICKING_PROJECTILES_CAP_ID =
//                ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "sticking_projectiles");
//
//        @SubscribeEvent
//        public static void attachCapabilities(AttachCapabilitiesEvent<Entity> event) {
//            if (event.getObject() instanceof Player) {
//                event.addCapability(HOLONET_CAP_ID, new HolonetCapabilityProvider());
//            }
//            if (event.getObject() instanceof LivingEntity) {
//                event.addCapability(STICKING_PROJECTILES_CAP_ID, new StickingProjectilesCapabilityProvider());
//            }
//        }
//
//        @SubscribeEvent
//        public static void tickStickingProjectiles(LivingEvent.LivingTickEvent event) {
//            if (!event.getEntity().level().isClientSide) {
//                StickingProjectilesCapability.tick(event.getEntity());
//            }
//        }
//
//        @SubscribeEvent
//        public static void syncStickingProjectilesOnTrack(PlayerEvent.StartTracking event) {
//            if (event.getTarget() instanceof LivingEntity target && event.getEntity() instanceof ServerPlayer player) {
//                StickingProjectilesCapability.syncTo(player, target);
//            }
//        }
//
//        @SubscribeEvent
//        public static void onPlayerClone(PlayerEvent.Clone event) {
//            event.getOriginal().reviveCaps();
//            event.getOriginal().getCapability(HolonetCapabilityProvider.HOLONET_CAPABILITY).ifPresent(oldCap -> {
//                event.getEntity().getCapability(HolonetCapabilityProvider.HOLONET_CAPABILITY).ifPresent(newCap -> {
//                    newCap.copyFrom(oldCap);
//                });
//            });
//            event.getOriginal().invalidateCaps();
//        }
//
//        @SubscribeEvent
//        public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
//            if (event.getSide().isClient()) return;
//            if (event.getTarget() instanceof Scannable || HolonetPages.has(event.getTarget().getType())) {
//                Player player = event.getEntity();
//                player.getCapability(HolonetCapabilityProvider.HOLONET_CAPABILITY).ifPresent(cap -> {
//                    ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(event.getTarget().getType());
//                    int gender = scannedGender(event.getTarget());
//                    if (cap.discover(id, gender)) {
//                        ModNetwork.sendToPlayer((ServerPlayer) player, new DiscoverSpeciesPacket(id, gender));
//                    }
//                });
//            }
//        }
//
//        @SubscribeEvent
//        public static void onAttackEntity(AttackEntityEvent event) {
//            if (event.getEntity().level().isClientSide()) return;
//            if (event.getTarget() instanceof Scannable || HolonetPages.has(event.getTarget().getType())) {
//                Player player = event.getEntity();
//                player.getCapability(HolonetCapabilityProvider.HOLONET_CAPABILITY).ifPresent(cap -> {
//                    ResourceLocation id = BuiltInRegistries.ENTITY_TYPE.getKey(event.getTarget().getType());
//                    int gender = scannedGender(event.getTarget());
//                    if (cap.discover(id, gender)) {
//                        ModNetwork.sendToPlayer((ServerPlayer) player, new DiscoverSpeciesPacket(id, gender));
//                    }
//                });
//            }
//        }
//
//        private static int scannedGender(Entity target) {
//            if (!(target instanceof Scannable scannable) || !scannable.hasDimorphism() || !(target instanceof IDimorphism gendered)) {
//                return IDimorphism.UNGENDERED;
//            }
//            return gendered.getGender();
//        }
//
//        @SubscribeEvent
//        public static void addReloadListeners(AddReloadListenerEvent event) {
//            event.addListener(new HolonetPages());
//        }
//
//        @SubscribeEvent
//        public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
//            ServerPlayer player = (ServerPlayer) event.getEntity();
//            player.getCapability(HolonetCapabilityProvider.HOLONET_CAPABILITY).ifPresent(cap -> {
//                ModNetwork.sendToPlayer(player, new SyncAllDiscoveriesPacket(cap.getAll(), cap.isLoadedFirstTime()));
//            });
//        }
//    }
}
