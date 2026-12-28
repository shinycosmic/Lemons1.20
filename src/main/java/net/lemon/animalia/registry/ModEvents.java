//package net.lemon.animalia.registry;
//
//import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.bases.FishBase;
//import net.lemon.animalia.entity.bases.helpers.IsGenetic;
//import net.lemon.animalia.util.IdRemapper;
//import net.minecraft.nbt.CompoundTag;
//import net.minecraft.server.level.ServerPlayer;
//import net.minecraft.util.RandomSource;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.MobSpawnType;
//import net.minecraft.world.entity.npc.VillagerProfession;
//import net.minecraft.world.entity.npc.VillagerTrades;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.Items;
//import net.minecraft.world.item.trading.MerchantOffer;
//import net.neoforged.neoforge.event.entity.living.MobSpawnEvent;
//import net.neoforged.neoforge.event.entity.player.PlayerEvent;
//import net.neoforged.neoforge.event.village.VillagerTradesEvent;
//import net.neoforged.neoforge.event.village.WandererTradesEvent;
//import net.neoforged.bus.api.SubscribeEvent;
//import net.neoforged.fml.common.EventBusSubscriber;
//
//import java.util.List;
//
//@EventBusSubscriber(modid = Animalia.MODID)
//public class ModEvents {
//    private static final String HOLONET_GIVEN_TAG = Animalia.MODID + ":holonet_given";
//    @SubscribeEvent
//    public static void giveHolonetOnFirstJoin(PlayerEvent.PlayerLoggedInEvent event) {
//        if (!(event.getEntity() instanceof ServerPlayer player)) {
//            return;
//        }
//        CompoundTag persisted = player.getPersistentData().getCompound(Player.PERSISTED_NBT_TAG);
//        if (persisted.getBoolean(HOLONET_GIVEN_TAG) || persisted.getBoolean(IdRemapper.MODID + ":holonet_given")) {
//            return;
//        }
//        persisted.putBoolean(HOLONET_GIVEN_TAG, true);
//        player.getPersistentData().put(Player.PERSISTED_NBT_TAG, persisted);
//        ItemStack holonet = new ItemStack(ModItems.HOLONET.get());
//        if (!player.getInventory().add(holonet)) {
//            player.drop(holonet, false);
//        }
//    }
//
//
//    @SubscribeEvent
//    public static void addCustomTrades(VillagerTradesEvent event) {
//        if(event.getType() == ModVillagers.AQUARIST.get()) {
//            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();
//
//            trades.get(1).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.COD, 1), new ItemStack(ModItems.FISH_FOOD.get(), 4), 10, 8, 0.02f));
//            trades.get(1).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.COD, 1), new ItemStack(ModItems.RAW_FISH.get(), 1), 10, 8, 0.02f));
//            trades.get(1).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1), new ItemStack(ModItems.WORM.get(), 7), 10, 8, 0.02f));
//            trades.get(1).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.COD, 1), new ItemStack(Items.SALMON, 1), 10, 8, 0.02f));
//            trades.get(1).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1), new ItemStack(Items.COD, 2), 10, 8, 0.02f));
//            trades.get(1).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.COD, 1), new ItemStack(Items.TROPICAL_FISH, 1), 10, 8, 0.02f));
//
//            trades.get(2).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.WHEAT_SEEDS, 6), new ItemStack(ModItems.TADPOLE.get(), 1), 10, 8, 0.02f));
//            trades.get(2).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1), new ItemStack(ModItems.ARTEMIA.get(), 4), 10, 8, 0.02f));
//            trades.get(2).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.TROPICAL_FISH, 1), new ItemStack(ModItems.AMPHIPOD.get(), 3), 10, 8, 0.02f));
//            trades.get(2).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.WHEAT_SEEDS, 6), new ItemStack(ModItems.AMPHIPOD.get(), 1), 10, 8, 0.02f));
//            trades.get(2).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.COD, 1), new ItemStack(ModBlocks.ALGAE_MAT.get(), 1), 10, 8, 0.02f));
//            trades.get(2).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 2), new ItemStack(Items.FISHING_ROD, 1), 2, 24, 0.02f));
//            trades.get(2).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 8), traitedBucket(ModEntities.BETTA_SPLENDENS.get(), entity, randomSource, false), 1, 24, 0.02f));
//
//
//            trades.get(3).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1), new ItemStack(Items.BRAIN_CORAL, 2), 4, 8, 0.02f));
//            trades.get(3).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1), new ItemStack(Items.TUBE_CORAL, 2), 4, 8, 0.02f));
//            trades.get(3).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1), new ItemStack(Items.FIRE_CORAL, 2), 4, 8, 0.02f));
//            trades.get(3).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1), new ItemStack(Items.BUBBLE_CORAL, 2), 4, 8, 0.02f));
//            trades.get(3).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1), new ItemStack(Items.HORN_CORAL, 2), 4, 8, 0.02f));
//            trades.get(3).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1), new ItemStack(Items.SALMON_BUCKET, 1), 4, 8, 0.02f));
//            trades.get(3).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1), new ItemStack(Items.PUFFERFISH_BUCKET, 1), 4, 8, 0.02f));
//            trades.get(3).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 8), traitedBucket(ModEntities.BETTA_SPLENDENS.get(), entity, randomSource, false), 1, 24, 0.02f));
//
//            trades.get(4).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 3), new ItemStack(Items.NAUTILUS_SHELL, 1), 4, 8, 0.02f));
//            trades.get(4).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(ModItems.RAW_ICEFISH.get(), 12), new ItemStack(Items.HEART_OF_THE_SEA, 1), 4, 50, 0.02f));
//            trades.get(4).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 8), traitedBucket(ModEntities.BETTA_SPLENDENS.get(), entity, randomSource, false), 1, 24, 0.02f));
//            trades.get(4).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 8), traitedBucket(ModEntities.BETTA_SPLENDENS.get(), entity, randomSource, false), 1, 24, 0.02f));
//            trades.get(5).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 8), traitedBucket(ModEntities.BETTA_SPLENDENS.get(), entity, randomSource, false), 1, 24, 0.02f));
//            trades.get(5).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 8), traitedBucket(ModEntities.BETTA_SPLENDENS.get(), entity, randomSource, false), 1, 24, 0.02f));
//
//        }
//
//        if(event.getType() == VillagerProfession.BUTCHER) {
//            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();
//            trades.get(1).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(ModItems.RAW_VENISON.get(), 8), new ItemStack(Items.EMERALD, 2), 10, 8, 0.02f));
//            trades.get(2).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(ModItems.RAW_VENISON.get(), 4), new ItemStack(Items.EMERALD, 1), 10, 8, 0.02f));
//            trades.get(3).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 2), new ItemStack(ModItems.COOKED_VENISON.get(), 4), 10, 8, 0.02f));
//        }
//
//        if(event.getType() == VillagerProfession.FISHERMAN) {
//            Int2ObjectMap<List<VillagerTrades.ItemListing>> trades = event.getTrades();
//            trades.get(1).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(ModItems.RAW_FISH.get(), 8), new ItemStack(Items.EMERALD, 1), 10, 8, 0.02f));
//            trades.get(1).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 1), new ItemStack(ModItems.ARTEMIA.get(), 8), 10, 8, 0.02f));
//            trades.get(2).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(ModItems.RAW_ICEFISH.get(), 4), new ItemStack(Items.EMERALD, 1), 10, 8, 0.02f));
//            trades.get(2).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.COOKED_SALMON, 6), new ItemStack(ModItems.COOKED_FISH.get(), 6), 10, 8, 0.02f));
//            trades.get(3).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.EMERALD, 2), new ItemStack(ModItems.RAW_SHARK.get(), 2), 10, 8, 0.02f));
//            trades.get(3).add((entity, randomSource) -> new MerchantOffer(
//                    new ItemStack(Items.COD, 1), new ItemStack(ModItems.ARTEMIA.get(), 4), 10, 8, 0.02f));
//        }
//
//
//
//
//    }
//
//    @SubscribeEvent
//    public static void onSpawnPlacementCheck(MobSpawnEvent.SpawnPlacementCheck event) {
//        if (event.getSpawnType() != MobSpawnType.NATURAL) {
//            return;
//        }
////        if(event.getEntityType().getCategory() == ModMobCategories.ANIMALIA_FISH) {
////            Animalia.LOGGER.info("structure spawn check {} at {}", event.getEntityType().getDescriptionId(), event.getPos());
////        }
//    }
//
//    @SubscribeEvent
//    public static void addCustomWanderingTrades(WandererTradesEvent event) {
////        List<VillagerTrades.ItemListing> genericTrades = event.getGenericTrades();
//        List<VillagerTrades.ItemListing> rareTrades = event.getRareTrades();
//
//        rareTrades.add((pTrader, pRandom) -> new MerchantOffer(
//                new ItemStack(Items.EMERALD, 16), traitedBucket(ModEntities.BETTA_SPLENDENS.get(), pTrader, pRandom, true), 1, 24, 0.02f));
//    }
//
//    private static ItemStack traitedBucket(EntityType<?> type, Entity trader, RandomSource randomSource, boolean special) {
//        FishBase fish = (FishBase) type.create(trader.level());
//        if (fish == null) {
//            return new ItemStack(ModEntities.BUCKET_MAP.get(EntityType.getKey(type).getPath()).get());
//        }
//        if (special) {
//            ((IsGenetic) fish).buildTraitsSpecial();
//        } else {
//            ((IsGenetic) fish).buildTraitsRandom();
//        }
//        fish.setGender(randomSource.nextInt(2));
//        fish.setVarSizeMultiplier(fish.genVarSizeMultiplier());
//        ItemStack stack = fish.getBucketItemStack();
//        fish.saveToBucketTag(stack);
//        return stack;
//    }
//}
