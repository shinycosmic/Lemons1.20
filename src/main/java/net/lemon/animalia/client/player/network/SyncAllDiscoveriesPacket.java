package net.lemon.animalia.client.player.network;

import io.netty.buffer.ByteBuf;
import net.lemon.animalia.Animalia;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.HashSet;
import java.util.Set;

public record SyncAllDiscoveriesPacket(Set<String> discoveries, boolean hasSeenWelcome) implements CustomPacketPayload {

    public static final Type<SyncAllDiscoveriesPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "sync_all_discoveries"));
    public static final StreamCodec<ByteBuf, SyncAllDiscoveriesPacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.collection(HashSet::new, ByteBufCodecs.STRING_UTF8), SyncAllDiscoveriesPacket::discoveries,
            ByteBufCodecs.BOOL, SyncAllDiscoveriesPacket::hasSeenWelcome,
            SyncAllDiscoveriesPacket::new);

    public SyncAllDiscoveriesPacket {
        discoveries = Set.copyOf(discoveries);
    }

    public static void handle(SyncAllDiscoveriesPacket packet, IPayloadContext ctx) {
        ClientDiscoveryCache.replaceAll(packet.discoveries());
        ClientWelcomeCache.set(packet.hasSeenWelcome());
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}