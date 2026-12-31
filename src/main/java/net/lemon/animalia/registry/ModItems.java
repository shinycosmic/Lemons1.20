package net.lemon.animalia.registry;

import net.lemon.animalia.Animalia;
//import net.lemon.animalia.item.*;
import net.lemon.animalia.item.FishEggItem;
import net.lemon.animalia.item.HolonetItem;
import net.lemon.animalia.item.LandEggItem;
import net.minecraft.world.food.Foods;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Animalia.MODID);

    //Foods
    public static final DeferredItem<Item> RAW_ICEFISH = ITEMS.register("raw_icefish", () -> new Item(new Item.Properties().food(ModFoods.RAW_ICEFISH)));
    public static final DeferredItem<Item> RAW_FISH = ITEMS.register("raw_fish", () -> new Item(new Item.Properties().food(ModFoods.RAW_FISH)));
    public static final DeferredItem<Item> FISH_FOOD = ITEMS.register("fish_food", () -> new Item(new Item.Properties().food(ModFoods.FISH_FOOD)));
    public static final DeferredItem<Item> RAW_VENISON = ITEMS.register("raw_venison", () -> new Item(new Item.Properties().food(ModFoods.RAW_VENISON)));
    public static final DeferredItem<Item> COOKED_VENISON = ITEMS.register("cooked_venison", () -> new Item(new Item.Properties().food(ModFoods.COOKED_VENISON)));
    public static final DeferredItem<Item> COOKED_FISH = ITEMS.register("cooked_fish", () -> new Item(new Item.Properties().food(ModFoods.COOKED_FISH)));
    public static final DeferredItem<Item> RAW_CRUSTACEAN = ITEMS.register("raw_crustacean", () -> new Item(new Item.Properties().food(ModFoods.FISH_FOOD)));
    public static final DeferredItem<Item> COOKED_CRUSTACEAN = ITEMS.register("cooked_crustacean", () -> new Item(new Item.Properties().food(ModFoods.COOKED_FISH)));
    public static final DeferredItem<Item> BIVALVE_MEAT = ITEMS.register("bivalve_meat", () -> new Item(new Item.Properties().food(ModFoods.RAW_FISH)));
    public static final DeferredItem<Item> RAW_SMALL_MAMMAL = ITEMS.register("raw_small_mammal", () -> new Item(new Item.Properties().food(ModFoods.RAW_FISH)));
    public static final DeferredItem<Item> RAW_LARGE_MAMMAL = ITEMS.register("raw_large_mammal", () -> new Item(new Item.Properties().food(ModFoods.COOKED_VENISON)));
    public static final DeferredItem<Item> RAW_SHARK = ITEMS.register("raw_shark", () -> new Item(new Item.Properties().food(ModFoods.RAW_FISH)));
    public static final DeferredItem<Item> COOKED_SMALL_MAMMAL = ITEMS.register("cooked_small_mammal", () -> new Item(new Item.Properties().food(ModFoods.COOKED_FISH)));
    public static final DeferredItem<Item> COOKED_LARGE_MAMMAL = ITEMS.register("cooked_large_mammal", () -> new Item(new Item.Properties().food(ModFoods.COOKED_LARGE_MAMMAL)));
    public static final DeferredItem<Item> COOKED_SHARK = ITEMS.register("cooked_shark", () -> new Item(new Item.Properties().food(ModFoods.COOKED_SHARK)));
    public static final DeferredItem<Item> RAW_BIRD = ITEMS.register("raw_bird", () -> new Item(new Item.Properties().food(Foods.CHICKEN)));
    public static final DeferredItem<Item> COOKED_BIRD = ITEMS.register("cooked_bird", () -> new Item(new Item.Properties().food(Foods.COOKED_CHICKEN)));

    //Misc
    public static final DeferredItem<Item> FISH_EGG = ITEMS.register("fish_egg", () -> new FishEggItem(new Item.Properties()));
    public static final DeferredItem<Item> MOUND_FISH_EGG = ITEMS.register("mound_fish_egg", () -> new FishEggItem(new Item.Properties()));
    public static final DeferredItem<Item> AMPHIBIAN_EGG = ITEMS.register("amphibian_egg", () -> new FishEggItem(new Item.Properties()));
////    public static final DeferredItem<Item> SHARK_EGG = ITEMS.register("shark_egg", () -> new FishEggItem(new Item.Properties()));
//    public static final DeferredItem<Item> BETTA_FISH_EGG = ITEMS.register("betta_fish_egg", () -> new BettaFishEggItem(new Item.Properties()));
    public static final DeferredItem<Item> INSECT_EGG = ITEMS.register("insect_egg", () -> new LandEggItem(new Item.Properties()));
    public static final DeferredItem<Item> HOLONET = ITEMS.register("holonet", () -> new HolonetItem(new Item.Properties().stacksTo(1)));

    //Animal Items
    public static final DeferredItem<Item> AMPHIPOD = ITEMS.register("amphipod", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GIGANTOCYPRIS = ITEMS.register("gigantocypris", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> ARTEMIA = ITEMS.register("artemia", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TADPOLE = ITEMS.register("tadpole", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> TERMITE = ITEMS.register("termite", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> WORM = ITEMS.register("worm", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> GRUB = ITEMS.register("grub", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PROCAMBARUS_CLARKII = ITEMS.register("procambarus_clarkii", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PROCAMBARUS_ALLENI = ITEMS.register("procambarus_alleni", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PROCAMBARUS_VIRGINALIS = ITEMS.register("procambarus_virginalis", () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> PROCAMBARUS_LUCIFUGUS = ITEMS.register("procambarus_lucifugus", () -> new Item(new Item.Properties()));

    //Helpers
    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
