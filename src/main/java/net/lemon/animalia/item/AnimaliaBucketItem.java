package net.lemon.animalia.item;

import net.lemon.animalia.entity.bases.FishBase;
//import net.lemon.animalia.entity.custom.water.BettaEntity;
//import net.lemon.animalia.entity.custom.traits.BettaTraits;
//import net.lemon.animalia.util.ColorUtil;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.locale.Language;
//import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;

import java.util.List;

public class AnimaliaBucketItem extends MobBucketItem {
    private final EntityType<?> type;

    public AnimaliaBucketItem(EntityType<?> type, Fluid fluid, SoundEvent sound, Properties properties) {
        super(type, fluid, sound, properties);
        this.type = type;
    }

    @Override
    public Component getName(ItemStack stack) {
        EntityType<?> type = this.type;
        return Component.translatable("item.wildlifeexplorers.bucket", type.getDescription());
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComp, TooltipFlag isAdvanced) {
        super.appendHoverText(stack, context, tooltipComp, isAdvanced);
        EntityType<?> type = this.type;
        Level level = context.level();

        String key = type.getDescriptionId() + ".scientific";
        if (Language.getInstance().has(key)) {
            tooltipComp.add(Component.translatable(key).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
        }

        if (level != null) {
            Entity entity = type.create(level);

            if (entity instanceof FishBase fish) {
                if (stack.getOrDefault(DataComponents.BUCKET_ENTITY_DATA, CustomData.EMPTY).copyTag().getBoolean("BucketBaby")) {
                    tooltipComp.add(Component.translatable("tooltip.wildlifeexplorers.baby").withStyle(ChatFormatting.GRAY));
                }
                //Only for Betta fish, plans for koi so may need to consider refractoring this or adding another check
//                if (stack.hasTag() && stack.getTag().contains("BucketBettaName") && entity instanceof BettaEntity) {
//                    CompoundTag pTag = stack.getTag();
//                    ColorUtil primaryColor = ColorUtil.fromId(pTag.getInt("PrimaryColor"));
//                    ColorUtil secondaryColor = ColorUtil.fromId(pTag.getInt("SecondaryColor"));
//                    BettaTraits.PatternPreset pattern = BettaTraits.PatternPreset.fromId(pTag.getInt("PatternPreset"));
//                    BettaTraits.CaudalPreset caudalPreset = BettaTraits.CaudalPreset.fromId(pTag.getInt("CaudalPreset"));
//                    Boolean isSpecial = pTag.getBoolean("SpecialVariant");
//                    String specialName = pTag.getString("BucketBettaName");
//
//                    tooltipComp.add(BettaEntity.resolveName(pattern,primaryColor, secondaryColor, caudalPreset, specialName, isSpecial));
//                }
            }
        }
    }
}