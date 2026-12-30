package net.lemon.animalia.client.player.network;

import io.netty.buffer.ByteBuf;
import net.lemon.animalia.Animalia;
import net.lemon.animalia.registry.ModAttachments;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record MarkLoadedFirstTimePacket() implements CustomPacketPayload {

    public static final Type<MarkLoadedFirstTimePacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "mark_loaded_first_time"));
    public static final StreamCodec<ByteBuf, MarkLoadedFirstTimePacket> STREAM_CODEC = StreamCodec.unit(new MarkLoadedFirstTimePacket());

    public static void handle(MarkLoadedFirstTimePacket packet, IPayloadContext ctx) {
        ctx.player().getData(ModAttachments.HOLONET).setLoadedFirstTime(true);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}