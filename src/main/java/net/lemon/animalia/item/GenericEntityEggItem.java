package net.lemon.animalia.item;

import net.lemon.animalia.entity.bases.AnimaliaGenericEgg;
import net.lemon.animalia.entity.bases.AnimaliaLandBase;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Supplier;

public class GenericEntityEggItem extends Item {
    private final Supplier<? extends EntityType<AnimaliaGenericEgg>> eggType;

    public GenericEntityEggItem(Supplier<? extends EntityType<AnimaliaGenericEgg>> eggType, Properties properties) {
        super(properties);
        this.eggType = eggType;
    }

    @Nullable
    private static EntityType<?> getSpecies(ItemStack stack) {
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        return AnimaliaGenericEgg.readType(tag.getString(AnimaliaGenericEgg.SPECIES_TAG));
    }

    @Override
    public Component getName(ItemStack stack) {
        EntityType<?> species = getSpecies(stack);
        if (species != null) {
            return Component.translatable(this.getDescriptionId(stack) + ".species", species.getDescription());
        }
        return super.getName(stack);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltip, flag);
        EntityType<?> species = getSpecies(stack);
        Level level = context.level();
        if (species != null && level != null && species.create(level) instanceof AnimaliaLandBase animal) {
            tooltip.add(Component.literal(animal.getScientificName()).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
        }
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        if (level.isClientSide) return InteractionResult.SUCCESS;

        ItemStack stack = context.getItemInHand();
        AnimaliaGenericEgg egg = this.eggType.get().create(level);
        if (egg == null) return InteractionResult.FAIL;

        BlockPos pos = context.getClickedPos();
        Direction face = context.getClickedFace();
        BlockPos place = level.getBlockState(pos).getCollisionShape(level, pos).isEmpty() ? pos : pos.relative(face);

        egg.setSpecies(getSpecies(stack));
        CompoundTag tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        egg.setHatchTicks(tag.getInt(AnimaliaGenericEgg.HATCH_TAG));
        egg.setGuardian(tag.hasUUID(AnimaliaGenericEgg.GUARDIAN_TAG) ? tag.getUUID(AnimaliaGenericEgg.GUARDIAN_TAG) : null);
        egg.setSize(tag.contains(AnimaliaGenericEgg.SIZE_TAG) ? tag.getFloat(AnimaliaGenericEgg.SIZE_TAG) : 1.0f);
        egg.moveTo(place.getX() + 0.5D, place.getY(), place.getZ() + 0.5D, level.random.nextFloat() * 360.0F, 0.0F);
        level.addFreshEntity(egg);

        Player player = context.getPlayer();
        if (player == null || !player.getAbilities().instabuild) {
            stack.shrink(1);
        }
        return InteractionResult.CONSUME;
    }
}