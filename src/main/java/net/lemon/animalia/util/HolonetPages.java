package net.lemon.animalia.util;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.lemon.animalia.Animalia;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.GsonHelper;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.ForgeRegistries;

import javax.annotation.Nullable;
import java.util.*;

public class HolonetPages extends SimpleJsonResourceReloadListener {
    private static final Gson GSON = new Gson();
    private static Map<ResourceLocation, Entry> pages = Map.of();
    private static List<String> datapack = List.of();
    private static final Map<ResourceLocation, ItemStack> breedItems = new HashMap<>();

    public record Entry(ResourceLocation id, String order, String family, String name, @Nullable Item breedingItem, String trivia, boolean lockedOnStart, float gridScale, float detailScale) {}

    public HolonetPages() {super(GSON, "holonet");}

    @Override
    protected void apply(Map<ResourceLocation, JsonElement> files, ResourceManager manager, ProfilerFiller profiler) {
        Map<ResourceLocation, Entry> loaded = new LinkedHashMap<>();
        List<String> loadedJson = new ArrayList<>();
        files.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach(file -> {
            try {
                Entry entry = parse(GsonHelper.convertToJsonObject(file.getValue(), "holonet page"));
                loaded.put(entry.id(), entry);
                loadedJson.add(GSON.toJson(file.getValue()));
            } catch (RuntimeException e) {
                Animalia.LOGGER.warn("Skipping Holonet page {}: {}", file.getKey(), e.getMessage());
            }
        });
        datapack = List.copyOf(loadedJson);
        setPages(loaded);
        Animalia.LOGGER.info("Loaded {} Holonet datapack pages", pages.size());
    }

    public static List<String> datapack() {
        return datapack;
    }

    public static void replaceAll(List<String> syncedJson) {
        Map<ResourceLocation, Entry> loaded = new LinkedHashMap<>();
        for (String page : syncedJson) {
            try {
                Entry entry = parse(GsonHelper.parse(page));
                loaded.put(entry.id(), entry);
            } catch (RuntimeException e) {
                Animalia.LOGGER.warn("Skipping synced Holonet page: {}", e.getMessage());
            }
        }
        setPages(loaded);
    }

    private static void setPages(Map<ResourceLocation, Entry> loaded) {
        pages = Collections.unmodifiableMap(loaded);
        breedItems.clear();
        HolonetEntities.clear(Scannable.AppName.EXTERNAL);
        pages.values().forEach(e -> HolonetEntities.register(ForgeRegistries.ENTITY_TYPES.getValue(e.id()), Scannable.AppName.EXTERNAL, e.order()));
    }

    private static Entry parse(JsonObject json) {
        ResourceLocation id = new ResourceLocation(GsonHelper.getAsString(json, "id"));
        String order = GsonHelper.getAsString(json, "order");
        if (id.getNamespace().equals(Animalia.MODID)) {
            throw new IllegalArgumentException(id + " is from " + Animalia.MODID);
        }
        if (!ForgeRegistries.ENTITY_TYPES.containsKey(id)) {
            throw new IllegalArgumentException("unknown entity " + id);
        }
        if (!DefaultAttributes.hasSupplier(ForgeRegistries.ENTITY_TYPES.getValue(id))) {
            throw new IllegalArgumentException("this does not extend LivingEntity, is this page intended?");
        }
        String item = GsonHelper.getAsString(json, "breeding_item", "");
        Item breedingItem = null;
        if (!item.isEmpty()) {
            ResourceLocation itemId = new ResourceLocation(item);
            if (!ForgeRegistries.ITEMS.containsKey(itemId)) {
                throw new IllegalArgumentException("unknown item " + itemId);
            }
            breedingItem = ForgeRegistries.ITEMS.getValue(itemId);
        }
        return new Entry(id, order,
                GsonHelper.getAsString(json, "family", ""),
                GsonHelper.getAsString(json, "name", ""),
                breedingItem,
                GsonHelper.getAsString(json, "trivia", ""),
                GsonHelper.getAsBoolean(json, "lockedOnStart", true),
                GsonHelper.getAsFloat(json, "gridScale", 1.0F),
                GsonHelper.getAsFloat(json, "detailScale", 1.0F));
    }

    public static boolean has(EntityType<?> type) {
        return pages.containsKey(ForgeRegistries.ENTITY_TYPES.getKey(type));
    }

    @Nullable
    public static Entry get(ResourceLocation id) {
        return pages.get(id);
    }

    public static Collection<Entry> all() {
        return pages.values();
    }

    public static boolean isUnlockedOnStart(ResourceLocation id) {
        Entry entry = pages.get(id);
        return entry != null && !entry.lockedOnStart();
    }

    public static ItemStack breedingItem(Entry entry, Entity entity) {
        return breedItems.computeIfAbsent(entry.id(), id -> {
            if (entry.breedingItem() != null) {
                return new ItemStack(entry.breedingItem());
            }
            if (entity instanceof Animal animal) {
                for (Item item : ForgeRegistries.ITEMS) {
                    ItemStack stack = new ItemStack(item);
                    if (animal.isFood(stack)) {
                        return stack;
                    }
                }
            }
            return ItemStack.EMPTY;
        });
    }
}