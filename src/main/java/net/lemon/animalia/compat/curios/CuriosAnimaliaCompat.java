//package net.lemon.animalia.compat.curios;
//
//import net.lemon.animalia.compat.curios.holonet.HolonetRenderer;
//import net.lemon.animalia.registry.ModItems;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.ItemStack;
//import net.neoforged.neoforge.client.event.RenderArmEvent;
//import net.neoforged.neoforge.common.NeoForge;
//import net.neoforged.bus.api.EventPriority;
//import top.theillusivec4.curios.api.CuriosApi;
//import top.theillusivec4.curios.api.client.CuriosRendererRegistry;
//
//public class CuriosAnimaliaCompat {
//    public static void init() {
//        CuriosRendererRegistry.register(ModItems.HOLONET.get(), HolonetRenderer::new);
//        NeoForge.EVENT_BUS.addListener(EventPriority.LOW, CuriosAnimaliaCompat::onRenderArm);
//    }
//    private static void onRenderArm(RenderArmEvent event) {
//        if (event.isCanceled()) {
//            return;
//        }
//        int slot = event.getArm() == event.getPlayer().getMainArm() ? 0 : 1;
//        CuriosApi.getCuriosInventory(event.getPlayer()).resolve()
//                .flatMap(inv -> inv.getStacksHandler("bracelet"))
//                .ifPresent(handler -> {
//                    if (slot >= handler.getSlots() || !handler.getRenders().get(slot)) {
//                        return;
//                    }
//                    ItemStack stack = handler.getCosmeticStacks().getStackInSlot(slot);
//                    if (stack.isEmpty()) {
//                        stack = handler.getStacks().getStackInSlot(slot);
//                    }
//                    if (stack.is(ModItems.HOLONET.get())) {
//                        HolonetRenderer.renderFirstPerson(stack, event.getPlayer(), event.getArm(), event.getPoseStack(),
//                                event.getMultiBufferSource(), event.getPackedLight());
//                    }
//                });
//    }
//
//    public static boolean isWearingHolonet(Player player) {
//        return CuriosApi.getCuriosInventory(player).resolve()
//                .flatMap(inv -> inv.findFirstCurio(ModItems.HOLONET.get()))
//                .isPresent();
//    }
//}
