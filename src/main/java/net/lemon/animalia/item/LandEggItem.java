//package net.lemon.animalia.item;
//
//import net.lemon.animalia.entity.bases.AnimaliaLandBase;
//import net.lemon.animalia.util.IdRemapper;
//import net.minecraft.core.BlockPos;
//import net.minecraft.core.Direction;
//import net.minecraft.network.chat.Component;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.server.level.ServerLevel;
//import net.minecraft.world.InteractionHand;
//import net.minecraft.world.InteractionResult;
//import net.minecraft.world.InteractionResultHolder;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.TooltipFlag;
//import net.minecraft.world.item.context.UseOnContext;
//import net.minecraft.world.level.Level;
//
//import javax.annotation.Nullable;
//import java.util.List;
//
//public class LandEggItem extends Item {
//    public LandEggItem(Properties pProperties) {
//        super(pProperties);
//    }
//
//    @Override
//    public Component getName(ItemStack stack) {
//        EntityType<?> type = getEntity(stack);
//
//        if (type != null) {
//            return Component.translatable(
//                    "item.wildlifeexplorers.land_egg.species",
//                    type.getDescription()
//            );
//        }
//        return super.getName(stack);
//    }
//
//    public static void setEntity(ItemStack stack, EntityType<?> type) {
//        if(type == null) return;
//        stack.getOrCreateTag().putString("Species",
//                BuiltInRegistries.ENTITY_TYPE.getKey(type).toString());
//    }
//
//    @Nullable
//    public static EntityType<?> getEntity(ItemStack stack) {
//        if(!stack.hasTag() || stack.getTag() == null) {
//            return null;
//        }
//        String id = stack.getTag().getString("Species");
//        if(id.isEmpty()) return null;
//        ResourceLocation key = ResourceLocation.tryParse(IdRemapper.migrate(id));
//        if (key == null) return null;
//        return BuiltInRegistries.ENTITY_TYPE.getValue(key);
//    }
//
//    @Override
//    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltipComp, TooltipFlag isAdvanced) {
//        super.appendHoverText(stack, level, tooltipComp, isAdvanced);
//        EntityType<?> type = getEntity(stack);
//
//        if (type != null && level != null) {
//            Entity entity = type.create(level);
//
//            if (entity instanceof AnimaliaLandBase land) {
//                tooltipComp.add(Component.literal(land.getScientificName()).withStyle(net.minecraft.ChatFormatting.GRAY, net.minecraft.ChatFormatting.ITALIC));
//            }
//        }
//    }
//
//    @Override
//    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
//        ItemStack stack = player.getItemInHand(hand);
//
//        if (level.isClientSide)
//            return InteractionResultHolder.pass(stack);
//
//        ServerLevel server = (ServerLevel) level;
//
//        EntityType<?> type = getEntity(stack);
//        if (type == null)
//            return InteractionResultHolder.fail(stack);
//
//        Entity entity = type.create(server);
//        if (!(entity instanceof AnimaliaLandBase baby))
//            return InteractionResultHolder.fail(stack);
//
//        baby.setEatAge(-12000);
//        baby.setVarSizeMultiplier(baby.genVarSizeMultiplier());
//        baby.setGender(baby.getRandom().nextInt(2));
//        baby.setBold(baby.getRandom().nextFloat() < baby.boldChance());
//        baby.copyPosition(player);
//        baby.setPersistenceRequired();
//
//        server.addFreshEntity(baby);
//
//        if (!player.getAbilities().instabuild) {
//            stack.shrink(1);
//        }
//        return InteractionResultHolder.success(stack);
//    }
//
//    @Override
//    public InteractionResult useOn(UseOnContext context) {
//        Level level = context.getLevel();
//
//        if (level.isClientSide)
//            return InteractionResult.SUCCESS;
//
//        ServerLevel server = (ServerLevel) level;
//        ItemStack stack = context.getItemInHand();
//        Player player = context.getPlayer();
//
//        EntityType<?> type = getEntity(stack);
//        if (type == null)
//            return InteractionResult.FAIL;
//
//        Entity entity = type.create(server);
//        if (!(entity instanceof AnimaliaLandBase baby))
//            return InteractionResult.FAIL;
//
//        BlockPos pos = context.getClickedPos();
//        Direction face = context.getClickedFace();
//
//        double x = pos.getX() + 0.5 + face.getStepX() * 0.8;
//        double y = pos.getY() + 0.5 + face.getStepY() * 0.8;
//        double z = pos.getZ() + 0.5 + face.getStepZ() * 0.8;
//
//        baby.moveTo(x, y, z, 0.0F, 0.0F);
//
//        baby.setEatAge(-12000);
//        baby.setVarSizeMultiplier(baby.genVarSizeMultiplier());
//        baby.setGender(baby.getRandom().nextInt(2));
//        baby.setBold(baby.getRandom().nextFloat() < baby.boldChance());
//        baby.setPersistenceRequired();
//
//        server.addFreshEntity(baby);
//
//        if (player != null && !player.getAbilities().instabuild) {
//            stack.shrink(1);
//        }
//
//        return InteractionResult.CONSUME;
//    }
//
//}
