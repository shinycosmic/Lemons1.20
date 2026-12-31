package net.lemon.animalia.client.player.network;

import io.netty.buffer.ByteBuf;
import net.lemon.animalia.Animalia;
import net.lemon.animalia.client.player.capability.StickingProjectileTypes;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record SyncStickingProjectilePacket(int entityId, ResourceLocation typeId, int count) implements CustomPacketPayload {

    public static final Type<SyncStickingProjectilePacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "sync_sticking_projectile"));
    public static final StreamCodec<ByteBuf, SyncStickingProjectilePacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, SyncStickingProjectilePacket::entityId,
            ResourceLocation.STREAM_CODEC, SyncStickingProjectilePacket::typeId,
            ByteBufCodecs.VAR_INT, SyncStickingProjectilePacket::count,
            SyncStickingProjectilePacket::new);

    public static void handle(SyncStickingProjectilePacket packet, IPayloadContext ctx) {
        ClientPacketHandler.syncStickingProjectile(packet.entityId(), StickingProjectileTypes.get(packet.typeId()), packet.count());
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}