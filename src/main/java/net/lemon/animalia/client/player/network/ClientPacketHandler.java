//package net.lemon.animalia.client.player.network;
//
//import net.lemon.animalia.client.player.capability.StickingProjectileType;
//import net.lemon.animalia.client.player.capability.StickingProjectilesCapabilityProvider;
//import net.lemon.animalia.client.toast.DiscoveryToast;
//import net.minecraft.client.Minecraft;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.sounds.SoundEvents;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.LivingEntity;
//import net.neoforged.api.distmarker.Dist;
//import net.neoforged.api.distmarker.OnlyIn;
//
//@OnlyIn(Dist.CLIENT)
//public class ClientPacketHandler {
//
//    public static void discoverSpecies(ResourceLocation entityType, int gender) {
//        ClientDiscoveryCache.addDiscovery(entityType.toString() + "_" + gender);
//        Minecraft mc = Minecraft.getInstance();
//        if (mc.player != null) {
//            mc.player.playSound(SoundEvents.EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
//            EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.getValue(entityType);
//            if (type != null) {
//                mc.getToasts().addToast(new DiscoveryToast(type.getDescription()));
//            }
//        }
//    }
//
//    public static void syncStickingProjectile(int entityId, StickingProjectileType type, int count) {
//        Minecraft mc = Minecraft.getInstance();
//        if (type != null && mc.level != null && mc.level.getEntity(entityId) instanceof LivingEntity living) {
//            living.getCapability(StickingProjectilesCapabilityProvider.STICKING_PROJECTILES).ifPresent(cap -> cap.setCount(type, count));
//        }
//    }
//}