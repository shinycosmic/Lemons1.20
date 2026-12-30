package net.lemon.animalia.client.player.network;

import io.netty.buffer.ByteBuf;
import net.lemon.animalia.Animalia;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record DiscoverSpeciesPacket(ResourceLocation entityType, int gender) implements CustomPacketPayload {

    public static final Type<DiscoverSpeciesPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "discover_species"));
    public static final StreamCodec<ByteBuf, DiscoverSpeciesPacket> STREAM_CODEC = StreamCodec.composite(
            ResourceLocation.STREAM_CODEC, DiscoverSpeciesPacket::entityType,
            ByteBufCodecs.VAR_INT, DiscoverSpeciesPacket::gender,
            DiscoverSpeciesPacket::new);

    public static void handle(DiscoverSpeciesPacket packet, IPayloadContext ctx) {
        ClientPacketHandler.discoverSpecies(packet.entityType(), packet.gender());
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}