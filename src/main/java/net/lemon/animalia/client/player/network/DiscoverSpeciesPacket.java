//package net.lemon.animalia.client.player.network;
//
//import net.lemon.animalia.client.toast.DiscoveryToast;
//import net.minecraft.client.Minecraft;
//import net.minecraft.network.FriendlyByteBuf;
//import net.minecraft.network.chat.Component;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.sounds.SoundEvents;
//import net.minecraft.world.entity.EntityType;
//import net.neoforged.api.distmarker.Dist;
//import net.minecraftforge.fml.DistExecutor;
//import net.minecraftforge.network.NetworkEvent;
//
//import java.util.function.Supplier;
//
//public class DiscoverSpeciesPacket {
//
//    private final ResourceLocation entityType;
//    private final int gender;
//
//    public DiscoverSpeciesPacket(ResourceLocation entityType, int gender) {
//        this.entityType = entityType;
//        this.gender = gender;
//    }
//
//    public DiscoverSpeciesPacket(FriendlyByteBuf buf) {
//        this.entityType = buf.readResourceLocation();
//        this.gender = buf.readVarInt();
//    }
//
//    public void encode(FriendlyByteBuf buf) {
//        buf.writeResourceLocation(entityType);
//        buf.writeVarInt(gender);
//    }
//
//    public void handle(Supplier<NetworkEvent.Context> ctx) {
//        ctx.get().enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> ClientPacketHandler.discoverSpecies(entityType, gender)));
//        ctx.get().setPacketHandled(true);
//    }
//}