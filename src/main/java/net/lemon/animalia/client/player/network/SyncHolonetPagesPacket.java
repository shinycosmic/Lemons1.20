package net.lemon.animalia.client.player.network;

import io.netty.buffer.ByteBuf;
import net.lemon.animalia.Animalia;
import net.lemon.animalia.util.HolonetPages;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.List;

public record SyncHolonetPagesPacket(List<String> pages) implements CustomPacketPayload {

    public static final Type<SyncHolonetPagesPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "sync_holonet_pages"));
    public static final StreamCodec<ByteBuf, SyncHolonetPagesPacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.STRING_UTF8.apply(ByteBufCodecs.list()), SyncHolonetPagesPacket::pages,
            SyncHolonetPagesPacket::new);

    public SyncHolonetPagesPacket {
        pages = List.copyOf(pages);
    }

    public static void handle(SyncHolonetPagesPacket packet, IPayloadContext ctx) {
        HolonetPages.replaceAll(packet.pages());
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}