//package net.lemon.animalia.client.screens;
//
//import com.mojang.blaze3d.platform.Lighting;
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.bases.AnimaliaBreedableWater;
//import net.lemon.animalia.entity.bases.AnimaliaLandBase;
//import net.lemon.animalia.entity.bases.FishBase;
//import net.lemon.animalia.client.player.network.ClientDiscoveryCache;
//import net.lemon.animalia.entity.bases.helpers.IDimorphism;
//import net.lemon.animalia.entity.bases.helpers.IFoodEater;
//import net.lemon.animalia.entity.bases.helpers.IsGenetic;
//import net.lemon.animalia.entity.model.AnimaliaCustomModel;
//import net.lemon.animalia.util.HolonetPages;
//import net.lemon.animalia.util.Scannable;
//import net.minecraft.ChatFormatting;
//import net.minecraft.client.Minecraft;
//import net.minecraft.client.gui.GuiGraphics;
//import net.minecraft.client.gui.screens.Screen;
//import net.minecraft.client.gui.screens.inventory.InventoryScreen;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.network.chat.Component;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.util.FormattedCharSequence;
//import net.minecraft.util.Mth;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.LivingEntity;
//import net.minecraft.world.entity.Mob;
//import net.minecraft.world.entity.animal.WaterAnimal;
//import net.minecraft.world.item.ItemStack;
//import net.neoforged.api.distmarker.Dist;
//import net.neoforged.api.distmarker.OnlyIn;
//import org.joml.Quaternionf;
//
//import javax.annotation.Nullable;
//import java.util.List;
//import java.util.Set;
//
//import static net.lemon.animalia.util.AnimaliaConstants.*;
//
//@OnlyIn(Dist.CLIENT)
//public class CreatureDetailScreen extends Screen {
//    private static final ResourceLocation MALE_BUTTON = ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/gui/male_button.png");
//    private static final ResourceLocation FEMALE_BUTTON = ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/gui/female_button.png");
//    private static final ResourceLocation MALE_PRESSED = ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/gui/male_button_pressed.png");
//    private static final ResourceLocation FEMALE_PRESSED = ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/gui/female_button_pressed.png");
//    private static final ResourceLocation LOCKED = ResourceLocation.fromNamespaceAndPath(Animalia.MODID, "textures/gui/generic_locked.png");
//    private static final ResourceLocation VANILLA_ICONS = ResourceLocation.fromNamespaceAndPath("textures/gui/icons.png");
//
//    private static final int MODEL_AREA_WIDTH = 160;
//    private static final int INFO_LEFT_OFFSET = 175;
//    private static final int INFO_TOP_OFFSET = 40;
//    private static final int INFO_WIDTH = 180;
//    private static final int LINE_SPACING = 12;
//    private static final int GENDER_BUTTON_SIZE = 16;
//    private static final int GENDER_BUTTON_SPACING = 4;
//    private static final int GENDER_BUTTON_TOP = 35;
//    private static final int GENDER_BUTTON_LEFT = 15;
//
//    private final Scannable.AppName app;
//    private final EntityType<?> entityType;
//    private final Screen parent;
//
//    private int arrowX;
//    private int arrowY;
//    private int bgX;
//    private int bgY;
//    private int backBtnX;
//    private int backBtnY;
//    private float baseRotation = 0;
//    private boolean isDragging = false;
//
//    private LivingEntity displayEntity;
//    private int currentGender = 0;
//    private boolean hasDimorphism = false;
//    private Set<Integer> discoveredGenders;
//    @Nullable
//    private HolonetPages.Entry datapackPage;
//
//    public CreatureDetailScreen(Scannable.AppName app, EntityType<?> entityType, Screen parent) {
//        super(Component.translatable("gui.wildlifeexplorers.holonet.detail"));
//        this.app = app;
//        this.entityType = entityType;
//        this.parent = parent;
//    }
//
//    @Override
//    protected void init() {
//        super.init();
//        bgX = (this.width - BG_WIDTH) / 2;
//        bgY = (this.height - BG_HEIGHT) / 2;
//        backBtnX = bgX + BACK_BUTTON_MARGIN_LEFT;
//        backBtnY = bgY + BACK_BUTTON_MARGIN_TOP;
//        arrowX = bgX + BG_WIDTH - 65;
//        arrowY = bgY + BG_HEIGHT - 38 - BACK_BUTTON_SIZE;
//
//        ResourceLocation entityId = BuiltInRegistries.ENTITY_TYPE.getKey(entityType);
//        discoveredGenders = ClientDiscoveryCache.getDiscoveredGenders(entityId);
//
//        if (discoveredGenders.contains(1)) {
//            currentGender = 1;
//        } else if (discoveredGenders.contains(0)) {
//            currentGender = 0;
//        }
//
//        buildDisplayEntity();
//    }
//
//    private void buildDisplayEntity() {
//        Minecraft mc = Minecraft.getInstance();
//        if (mc.level == null) return;
//
//        displayEntity = (LivingEntity) entityType.create(mc.level);
//        if (displayEntity == null) return;
//
//        datapackPage = HolonetPages.get(BuiltInRegistries.ENTITY_TYPE.getKey(entityType));
//
//        if (displayEntity instanceof Mob mob) {
//            mob.setNoAi(true);
//        }
//        if (displayEntity instanceof FishBase fish) {
//            fish.setForcedInWater(true);
//        } else if (displayEntity instanceof WaterAnimal) {
//            displayEntity.wasTouchingWater = true;
//        }
//        displayEntity.setOnGround(true);
//
//        if (displayEntity instanceof IDimorphism gendered) {
//            gendered.setGender(currentGender);
//        }
//        if (displayEntity instanceof Scannable scannable) {
//            hasDimorphism = scannable.hasDimorphism();
//        }
//        if (displayEntity instanceof IsGenetic genetic) {
//            genetic.buildTraitsRandom();
//        }
//
//        displayEntity.addTag(AnimaliaCustomModel.GUI_DUMMY_TAG);
//        displayEntity.discard();
//    }
//
//    @Override
//    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
//        CompendiumHomeScreen.renderHelper(graphics, app, FISH_BG, FIELD_BG, bgX, bgY, BG_WIDTH, BG_HEIGHT, BORDER);
//
//        if (displayEntity != null) {
//
//            int entityX = bgX + MODEL_AREA_WIDTH / 2 + 40;
//            int entityY = bgY + BG_HEIGHT / 2 + 40;
//            int scale = displayEntity instanceof Scannable scannable ? scannable.getScaleforDetailGUI() : Math.round(50f / Math.max(displayEntity.getBbHeight(), displayEntity.getBbWidth()) * (datapackPage != null ? datapackPage.detailScale() : 1.0F));
//
//            float rotY = (float) Mth.lerp((float) mouseX / this.width, 0, Math.PI *2f);
//            float rotZ = (float) Mth.lerp((float) mouseY / this.height, Math.PI, Math.PI) + baseRotation;
//            Quaternionf rotation = new Quaternionf().rotateY(rotY).rotateZ(rotZ);
//
//            Lighting.setupForEntityInInventory();
//            InventoryScreen.renderEntityInInventory(graphics, entityX, entityY, scale, rotation, null, displayEntity);
//        }
//        if (hasDimorphism) {
//            int btnX = bgX + GENDER_BUTTON_LEFT;
//            int maleBtnY = bgY + GENDER_BUTTON_TOP;
//            int femaleBtnY = maleBtnY + GENDER_BUTTON_SIZE + GENDER_BUTTON_SPACING;
//
//            boolean maleDiscovered = discoveredGenders.contains(1);
//            boolean femaleDiscovered = discoveredGenders.contains(0);
//
//            ResourceLocation maleTexture = !maleDiscovered ? LOCKED
//                    : currentGender == 1 ? MALE_PRESSED : MALE_BUTTON;
//            graphics.blit(maleTexture, btnX, maleBtnY, 0, 0, GENDER_BUTTON_SIZE, GENDER_BUTTON_SIZE, GENDER_BUTTON_SIZE, GENDER_BUTTON_SIZE);
//            if (maleDiscovered && isOverGenderButton(mouseX, mouseY, btnX, maleBtnY)) {
//                graphics.fill(btnX, maleBtnY, btnX + GENDER_BUTTON_SIZE, maleBtnY + GENDER_BUTTON_SIZE, 0x44FFFFFF);
//            }
//
//            ResourceLocation femaleTexture = !femaleDiscovered ? LOCKED
//                    : currentGender == 0 ? FEMALE_PRESSED : FEMALE_BUTTON;
//            graphics.blit(femaleTexture, btnX, femaleBtnY, 0, 0, GENDER_BUTTON_SIZE, GENDER_BUTTON_SIZE, GENDER_BUTTON_SIZE, GENDER_BUTTON_SIZE);
//            if (femaleDiscovered && isOverGenderButton(mouseX, mouseY, btnX, femaleBtnY)) {
//                graphics.fill(btnX, femaleBtnY, btnX + GENDER_BUTTON_SIZE, femaleBtnY + GENDER_BUTTON_SIZE, 0x44FFFFFF);
//            }
//        }
//
//        if (displayEntity != null) {
//            graphics.drawCenteredString(this.font, entityType.getDescription().copy().withStyle(ChatFormatting.BOLD),
//                    bgX + BG_WIDTH / 2, bgY + 35, 0xFFFFFF);
//        }
//
//        int infoX = bgX + INFO_LEFT_OFFSET;
//        int infoY = bgY + INFO_TOP_OFFSET + 10;
//
//        if (displayEntity instanceof Scannable scannable) {
//            graphics.drawString(this.font, Component.literal("> ").append(scannable.getOrder()), infoX, infoY, 0xFFFFFF, true);
//            infoY += LINE_SPACING;
//            graphics.drawString(this.font, Component.literal("> ").append(scannable.getFamily()), infoX, infoY, 0xFFFFFF, true);
//            infoY += LINE_SPACING;
//            graphics.drawString(this.font, Component.literal("> ").append(
//                            Component.literal(scannable.getScientificName()).withStyle(ChatFormatting.ITALIC)),
//                    infoX, infoY, 0xFFFFFF, true);
//            infoY += LINE_SPACING + 8;
//
//            ItemStack foodItem = displayEntity instanceof AnimaliaBreedableWater abw ? new ItemStack(abw.getBreedingItem())
//                    : displayEntity instanceof AnimaliaLandBase land ? new ItemStack(land.getBreedingItem())
//                    : ItemStack.EMPTY;
//            infoY = this.drawFood(graphics, foodItem, infoX, infoY);
//
//            List<FormattedCharSequence> wrappedLines = this.font.split(scannable.getTrivia(), INFO_WIDTH);
//            for (FormattedCharSequence line : wrappedLines) {
//                graphics.drawString(this.font, line, infoX, infoY, 0xFFFFFF, true);
//                infoY += LINE_SPACING;
//            }
//        } else if (displayEntity != null && datapackPage != null) {
//            for (String text : new String[]{datapackPage.order(), datapackPage.family()}) {
//                if (!text.isEmpty()) {
//                    graphics.drawString(this.font, Component.literal("> ").append(Component.translatableWithFallback(text, text)), infoX, infoY, 0xFFFFFF, true);
//                    infoY += LINE_SPACING;
//                }
//            }
//            if (!datapackPage.name().isEmpty()) {
//                graphics.drawString(this.font, Component.literal("> ").append(Component.translatableWithFallback(datapackPage.name(), datapackPage.name()).withStyle(ChatFormatting.ITALIC)), infoX, infoY, 0xFFFFFF, true);
//                infoY += LINE_SPACING;
//            }
//            infoY = this.drawFood(graphics, HolonetPages.breedingItem(datapackPage, displayEntity), infoX, infoY + 8);
//            for (FormattedCharSequence line : this.font.split(Component.translatableWithFallback(datapackPage.trivia(), datapackPage.trivia()), INFO_WIDTH)) {
//                graphics.drawString(this.font, line, infoX, infoY, 0xFFFFFF, true);
//                infoY += LINE_SPACING;
//            }
//        }
//
//        if (hasDiet()) {
//            graphics.drawString(this.font, "â–¶", arrowX, arrowY, 0xFFFFFF, true);
//            if (isOverArrow(mouseX, mouseY)) {
//                graphics.fill(arrowX - 2, arrowY - 2, arrowX + this.font.width("â–¶") + 2, arrowY + this.font.lineHeight + 2, 0x44FFFFFF);
//            }
//        }
//
//        graphics.blit(BACK_BUTTON, backBtnX, backBtnY, 0, 0, BACK_BUTTON_SIZE, BACK_BUTTON_SIZE, BACK_BUTTON_SIZE, BACK_BUTTON_SIZE);
//        if (isOverBackButton(mouseX, mouseY)) {
//            graphics.fill(backBtnX - 1, backBtnY - 1, backBtnX + BACK_BUTTON_SIZE + 1, backBtnY + BACK_BUTTON_SIZE + 1, 0x44FFFFFF);
//        }
//
//        super.render(graphics, mouseX, mouseY, partialTick);
//    }
//
//    private int drawFood(GuiGraphics graphics, ItemStack foodItem, int infoX, int infoY) {
//        if (foodItem.isEmpty()) {
//            return infoY;
//        }
//        graphics.blit(VANILLA_ICONS, infoX, infoY + 2, 16, 0, 9, 9);
//        graphics.blit(VANILLA_ICONS, infoX, infoY + 2, 52, 0, 9, 9);
//        graphics.renderItem(foodItem, infoX + 13, infoY - 2);
//        graphics.drawString(this.font, foodItem.getHoverName(), infoX + 31, infoY + 2, 0xFFFFFF, true);
//        return infoY + LINE_SPACING + 10;
//    }
//
//    @Override
//    public boolean mouseClicked(double mouseX, double mouseY, int button) {
//        if (button == 1) {
//            goBack();
//            return true;
//        }
//
//        if (button == 0) {
//            if (isOverBackButton((int) mouseX, (int) mouseY)) {
//                goBack();
//                return true;
//            }
//
//            if (hasDiet() && isOverArrow((int) mouseX, (int) mouseY)) {
//                openDiet();
//                return true;
//            }
//
//            if (hasDimorphism) {
//                int btnX = bgX + GENDER_BUTTON_LEFT;
//                int maleBtnY = bgY + GENDER_BUTTON_TOP;
//                int femaleBtnY = maleBtnY + GENDER_BUTTON_SIZE + GENDER_BUTTON_SPACING;
//
//                if (discoveredGenders.contains(1) && isOverGenderButton((int) mouseX, (int) mouseY, btnX, maleBtnY)) {
//                    if (currentGender != 1) {
//                        currentGender = 1;
//                        buildDisplayEntity();
//                    }
//                    return true;
//                }
//
//                if (discoveredGenders.contains(0) && isOverGenderButton((int) mouseX, (int) mouseY, btnX, femaleBtnY)) {
//                    if (currentGender != 0) {
//                        currentGender = 0;
//                        buildDisplayEntity();
//                    }
//                    return true;
//                }
//            }
//        }
//
//        isDragging = true;
//
//        return super.mouseClicked(mouseX, mouseY, button);
//    }
//
//    @Override
//    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
//        if(isDragging && button == 0) {
//            baseRotation += (float) (dragX * 0.02f);
//            baseRotation += (float) (dragY * 0.02f);
//            return true;
//        }
//        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
//    }
//
//    @Override
//    public boolean mouseReleased(double mouseX, double mouseY, int button) {
//        if(button == 0) { isDragging = false; }
//        return super.mouseReleased(mouseX, mouseY, button);
//    }
//
//    private boolean isOverBackButton(int mouseX, int mouseY) {
//        return mouseX >= backBtnX && mouseX <= backBtnX + BACK_BUTTON_SIZE
//                && mouseY >= backBtnY && mouseY <= backBtnY + BACK_BUTTON_SIZE;
//    }
//
//    @Override
//    public boolean mouseScrolled(double mouseX, double mouseY, double delta) {
//        if (delta < 0 && hasDiet()) {
//            openDiet();
//            return true;
//        }
//        return super.mouseScrolled(mouseX, mouseY, delta);
//    }
//
//    private boolean hasDiet() {
//        return displayEntity instanceof IFoodEater eater && BuiltInRegistries.ITEM.getTagOrEmpty(eater.getFoodTag()).iterator().hasNext();
//    }
//
//    private void openDiet() {
//        Minecraft.getInstance().setScreen(new DietScreen(app, ((IFoodEater) displayEntity).getFoodTag(), this, parent));
//    }
//
//    private boolean isOverArrow(int mouseX, int mouseY) {
//        return mouseX >= arrowX && mouseX <= arrowX + this.font.width("â–¶")
//                && mouseY >= arrowY && mouseY <= arrowY + this.font.lineHeight;
//    }
//
//    private boolean isOverGenderButton(int mouseX, int mouseY, int btnX, int btnY) {
//        return mouseX >= btnX && mouseX <= btnX + GENDER_BUTTON_SIZE
//                && mouseY >= btnY && mouseY <= btnY + GENDER_BUTTON_SIZE;
//    }
//
//    private void goBack() {
//        Minecraft.getInstance().setScreen(parent);
//    }
//
//    @Override
//    public void onClose() {
//        Minecraft.getInstance().setScreen(null);
//    }
//
//    @Override
//    public boolean isPauseScreen() {
//        return false;
//    }
//
//    @Override
//    public void tick() {
//        super.tick();
//        if (displayEntity != null) {
//            displayEntity.tickCount++;
//        }
//    }
//}