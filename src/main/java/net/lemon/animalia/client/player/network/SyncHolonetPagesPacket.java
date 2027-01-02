package net.lemon.animalia.client.player.network;

import net.lemon.animalia.util.HolonetPages;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class SyncHolonetPagesPacket {

    private final List<String> pages;

    public SyncHolonetPagesPacket(List<String> pages) {
        this.pages = List.copyOf(pages);
    }

    public SyncHolonetPagesPacket(FriendlyByteBuf buf) {
        int size = buf.readVarInt();
        this.pages = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            pages.add(buf.readUtf());
        }
    }

    public void encode(FriendlyByteBuf buf) {
        buf.writeVarInt(pages.size());
        for (String page : pages) {
            buf.writeUtf(page);
        }
    }

    public void handle(Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> HolonetPages.replaceAll(pages));
        ctx.get().setPacketHandled(true);
    }
}