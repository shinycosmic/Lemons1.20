//package net.lemon.animalia.client.screens;
//
//import com.mojang.blaze3d.systems.RenderSystem;
//import net.lemon.animalia.Animalia;
//import net.minecraft.client.gui.GuiGraphics;
//import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
//import net.minecraft.client.renderer.GameRenderer;
//import net.minecraft.network.chat.Component;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.world.entity.player.Inventory;
//
//public class FilterTrapScreen extends AbstractContainerScreen<FilterTrapMenu> {
//    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/gui/filter_trap_gui.png");
//
//    public FilterTrapScreen(FilterTrapMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
//        super(pMenu, pPlayerInventory, pTitle);
//    }
//
//    @Override
//    protected void init() {
//        super.init();
//    }
//
//    @Override
//    protected void renderBg(GuiGraphics guiGraphics, float partialTicks, int mouseX, int mouseY) {
//        RenderSystem.setShader(GameRenderer::getPositionTexShader);
//        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
//        RenderSystem.setShaderTexture(0, TEXTURE);
//        int x = (width - imageWidth) / 2;
//        int y = (height - imageHeight) / 2;
//
//        guiGraphics.blit(TEXTURE, x, y, 0, 0, imageWidth, imageHeight);
//    }
//
//    @Override
//    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
//        renderBackground(guiGraphics);
//        super.render(guiGraphics, mouseX, mouseY, partialTick);
//        renderTooltip(guiGraphics, mouseX, mouseY);
//    }
//}
