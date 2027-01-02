package net.lemon.animalia.client.player.network;

import net.lemon.animalia.Animalia;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = Animalia.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModNetwork {

    private static final String PROTOCOL_VERSION = "1";

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar(PROTOCOL_VERSION);

        registrar.playToClient(DiscoverSpeciesPacket.TYPE, DiscoverSpeciesPacket.STREAM_CODEC, DiscoverSpeciesPacket::handle);
        registrar.playToClient(SyncAllDiscoveriesPacket.TYPE, SyncAllDiscoveriesPacket.STREAM_CODEC, SyncAllDiscoveriesPacket::handle);
        registrar.playToServer(MarkLoadedFirstTimePacket.TYPE, MarkLoadedFirstTimePacket.STREAM_CODEC, MarkLoadedFirstTimePacket::handle);
        registrar.playToClient(SyncStickingProjectilePacket.TYPE, SyncStickingProjectilePacket.STREAM_CODEC, SyncStickingProjectilePacket::handle);
        registrar.playToClient(SyncHolonetPagesPacket.TYPE, SyncHolonetPagesPacket.STREAM_CODEC, SyncHolonetPagesPacket::handle);
    }

    public static void sendToPlayer(ServerPlayer player, CustomPacketPayload packet) {
        PacketDistributor.sendToPlayer(player, packet);
    }
}