//package net.lemon.animalia.util;
//
//import com.google.gson.Gson;
//import com.google.gson.JsonElement;
//import com.google.gson.JsonObject;
//import net.lemon.animalia.Animalia;
//import net.minecraft.core.registries.BuiltInRegistries;
//import net.minecraft.resources.ResourceLocation;
//import net.minecraft.server.packs.resources.ResourceManager;
//import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
//import net.minecraft.util.GsonHelper;
//import net.minecraft.util.profiling.ProfilerFiller;
//import net.minecraft.world.entity.Entity;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
//import net.minecraft.world.entity.animal.Animal;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.ItemStack;
//
//import javax.annotation.Nullable;
//import java.util.*;
//
//public class HolonetPages extends SimpleJsonResourceReloadListener {
//    private static final Gson GSON = new Gson();
//    private static Map<ResourceLocation, Entry> pages = Map.of();
//    private static final Map<ResourceLocation, ItemStack> breedItems = new HashMap<>();
//
//    public record Entry(ResourceLocation id, String order, String family, String name, @Nullable Item breedingItem, String trivia, boolean lockedOnStart, float gridScale, float detailScale) {}
//
//    public HolonetPages() {super(GSON, "holonet");}
//
//    @Override
//    protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager manager, ProfilerFiller profiler) {
//        Map<ResourceLocation, Entry> loaded = new LinkedHashMap<>();
//        files.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(file -> {
//            try {
//                Entry entry = parse(GsonHelper.convertToJsonObject(file.getValue(), "holonet page"));
//                loaded.put(entry.id(), entry);
//            } catch (RuntimeException e) {
//                Animalia.LOGGER.warn("Skipping Holonet page {}: {}", file.getKey(), e.getMessage());
//            }
//        });
//        pages = Collections.unmodifiableMap(loaded);
//        breedItems.clear();
//        HolonetEntities.clear(Scannable.AppName.EXTERNAL);
//        pages.values().forEach(e -> HolonetEntities.register(BuiltInRegistries.ENTITY_TYPE.getValue(e.id()), Scannable.AppName.EXTERNAL, e.order()));
//        Animalia.LOGGER.info("Loaded {} Holonet datapack pages", pages.size());
//    }
//
//    private static Entry parse(JsonObject json) {
//        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(GsonHelper.getAsString(json, "id"));
//        String order = GsonHelper.getAsString(json, "order");
//        if (id.getNamespace().equals(Animalia.MODID)) {
//            throw new IllegalArgumentException(id + " is from " + Animalia.MODID);
//        }
//        if (!BuiltInRegistries.ENTITY_TYPE.containsKey(id)) {
//            throw new IllegalArgumentException("unknown entity " + id);
//        }
//        if (!DefaultAttributes.hasSupplier(BuiltInRegistries.ENTITY_TYPE.getValue(id))) {
//            throw new IllegalArgumentException("this does not extend LivingEntity, is this page intended?");
//        }
//        String item = GsonHelper.getAsString(json, "breeding_item", "");
//        Item breedingItem = null;
//        if (!item.isEmpty()) {
//            ResourceLocation itemId = ResourceLocation.fromNamespaceAndPath(item);
//            if (!BuiltInRegistries.ITEM.containsKey(itemId)) {
//                throw new IllegalArgumentException("unknown item " + itemId);
//            }
//            breedingItem = BuiltInRegistries.ITEM.getValue(itemId);
//        }
//        return new Entry(id, order,
//                GsonHelper.getAsString(json, "family", ""),
//                GsonHelper.getAsString(json, "name", ""),
//                breedingItem,
//                GsonHelper.getAsString(json, "trivia", ""),
//                GsonHelper.getAsBoolean(json, "lockedOnStart", true),
//                GsonHelper.getAsFloat(json, "gridScale", 1.0F),
//                GsonHelper.getAsFloat(json, "detailScale", 1.0F));
//    }
//
//    public static boolean has(EntityType<?> type) {
//        return pages.containsKey(BuiltInRegistries.ENTITY_TYPE.getKey(type));
//    }
//
//    @Nullable
//    public static Entry get(ResourceLocation id) {
//        return pages.get(id);
//    }
//
//    public static Collection<Entry> all() {
//        return pages.values();
//    }
//
//    public static boolean isUnlockedOnStart(ResourceLocation id) {
//        Entry entry = pages.get(id);
//        return entry != null && !entry.lockedOnStart();
//    }
//
//    public static ItemStack breedingItem(Entry entry, Entity entity) {
//        return breedItems.computeIfAbsent(entry.id(), id -> {
//            if (entry.breedingItem() != null) {
//                return new ItemStack(entry.breedingItem());
//            }
//            if (entity instanceof Animal animal) {
//                for (Item item : BuiltInRegistries.ITEM) {
//                    ItemStack stack = new ItemStack(item);
//                    if (animal.isFood(stack)) {
//                        return stack;
//                    }
//                }
//            }
//            return ItemStack.EMPTY;
//        });
//    }
//}