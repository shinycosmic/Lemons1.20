//package net.lemon.animalia.registry;
//
//import net.lemon.animalia.Animalia;
//import net.lemon.animalia.entity.bases.AnimaliaGenericEgg;
//import net.lemon.animalia.entity.custom.water.ProteusEntity;
//import net.lemon.animalia.entity.custom.land.*;
//import net.lemon.animalia.entity.custom.water.*;
//import net.lemon.animalia.entity.projectiles.QuillProjectile;
//import net.lemon.animalia.entity.projectiles.WaterSpitProjectile;
//import net.lemon.animalia.item.AnimaliaBucketItem;
//import net.lemon.animalia.item.AnimaliaSpawnEggItem;
//import net.lemon.animalia.item.GenericEntityEggItem;
//import net.minecraft.core.registries.Registries;
//import net.minecraft.sounds.SoundEvents;
//import net.minecraft.world.entity.*;
//import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.Items;
//import net.minecraft.world.level.material.Fluids;
//import net.neoforged.bus.api.IEventBus;
//import net.neoforged.neoforge.registries.DeferredRegister;
//import net.neoforged.neoforge.registries.DeferredHolder;
//
//import java.util.HashMap;
//import java.util.Map;
//import java.util.function.Supplier;
//
//public class ModEntities {
//    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, Animalia.MODID);
//    public static final DeferredRegister<Item> SPAWN_EGGS = DeferredRegister.create(Registries.ITEM, Animalia.MODID);
//    public static final DeferredRegister<Item> BUCKETS = DeferredRegister.create(Registries.ITEM, Animalia.MODID);
//    public static final Map<String, DeferredHolder<Item, Item>> BUCKET_MAP= new HashMap<>();
//    public static final DeferredRegister<Item> EGG_ITEMS = DeferredRegister.create(Registries.ITEM, Animalia.MODID);
//    public static final Map<String, DeferredHolder<Item, Item>> EGG_ITEM_MAP = new HashMap<>();
//    public static final Map<DeferredHolder<EntityType<?>, ? extends EntityType<? extends LivingEntity>>, Supplier<AttributeSupplier>> ATTRIBUTE_SUPPLIERS = new HashMap<>();
//
//    public static final DeferredHolder<EntityType<?>, EntityType<ToothfishEntity>> DISSOSTICHUS_ELEGINOIDES = registerEntityType("dissostichus_eleginoides", ToothfishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.9f, 0.9f, ToothfishEntity::setAttributes, 0x4D5267, 0xA5A8B0, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<ToothfishEntity>> ELEGINOPS_MACLOVINUS = registerEntityType("eleginops_maclovinus", ToothfishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 1f, 1f, ToothfishEntity::setAttributes, 0x927A60, 0xFDEDD4, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CongolliEntity>> PSEUDAPHRITIS_URVILLII = registerEntityType("pseudaphritis_urvillii", CongolliEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.5f, 0.3f, CongolliEntity::setAttributes, 0xceaf63, 0x384436, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<ToothfishEntity>> PERCOPHIS_BRASILIENSIS = registerEntityType("percophis_brasiliensis", ToothfishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.5f, 0.5f, ToothfishEntity::setAttributes, 0x6e5540, 0xfff0cd, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<PogonophryneEntity>> POGONOPHRYNE_MARMORATA = registerEntityType("pogonophryne_marmorata", PogonophryneEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.5f, 0.4f, PogonophryneEntity::setAttributes, 0x8d7045, 0x54150c, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<ChaenocephalusEntity>> CHAENOCEPHALUS_ACERATUS = registerEntityType("chaenocephalus_aceratus", ChaenocephalusEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.5f, 0.4f, ChaenocephalusEntity::setAttributes, 0x403e1d, 0xcbccbb, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<ChaenocephalusEntity>> CYGNODRACO_MAWSONI = registerEntityType("cygnodraco_mawsoni", ChaenocephalusEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.5f, 0.4f, ChaenocephalusEntity::setAttributes, 0xb8c4e1, 0x6b4858, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<SynbranchusEntity>> SYNBRANCHUS_MARMORATUS = registerEntityType("synbranchus_marmoratus", SynbranchusEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.9f, 0.5f, SynbranchusEntity::setAttributes, 0xa39023, 0x2e2110, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<SynbranchusEntity>> CHAUDHURIA_CAUDATA = registerEntityType("chaudhuria_caudata", SynbranchusEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.6f, 0.5f, SynbranchusEntity::setAttributes, 0x977757, 0x9f604e, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<MastacembelusEntity>> MASTACEMBELUS_ARMATUS = registerEntityType("mastacembelus_armatus", MastacembelusEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.7f, 0.3f, MastacembelusEntity::setAttributes, 0xbd8741, 0x4c392b, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<MastacembelusEntity>> MASTACEMBELUS_ERYTHROTAENIA = registerEntityType("mastacembelus_erythrotaenia", MastacembelusEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.7f, 0.3f, MastacembelusEntity::setAttributes, 0x394046, 0xb7241d, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<MastacembelusEntity>> MACROGNATHUS_SIAMENSIS = registerEntityType("macrognathus_siamensis", MastacembelusEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.4f, 0.3f, MastacembelusEntity::setAttributes, 0x483e34, 0xdcc96c, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<MastacembelusEntity>> MASTACEMBELUS_BRICHARDI = registerEntityType("mastacembelus_brichardi", MastacembelusEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.4f, 0.3f, MastacembelusEntity::setAttributes, 0xe6c2e8, 0xf5f0ff, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<MastacembelusEntity>> SINOBDELLA_SINENSIS = registerEntityType("sinobdella_sinensis", MastacembelusEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.4f, 0.3f, MastacembelusEntity::setAttributes, 0xf2d5af, 0x614a3c, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RakthamichthysEntity>> RAKTHAMICHTHYS_INDICUS = registerEntityType("rakthamichthys_indicus", RakthamichthysEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.3f, 0.2f, RakthamichthysEntity::setAttributes, 0xab2f1e, 0xea7f49, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<IndostomusEntity>> INDOSTOMUS_PARADOXUS = registerEntityType("indostomus_paradoxus", IndostomusEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.3f, 0.2f, IndostomusEntity::setAttributes, 0x744926, 0xf8efd0, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RoosterfishEntity>> NEMATISTIUS_PECTORALIS = registerEntityType("nematistius_pectoralis", RoosterfishEntity::new, ModMobCategories.ANIMALIA_FISH, 0.8f, 0.6f, RoosterfishEntity::setAttributes, 0x7d8a90, 0x282629, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<ToxotesEntity>> TOXOTES_CHATAREUS = registerEntityType("toxotes_chatareus", ToxotesEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.6f, 0.6f, ToxotesEntity::setAttributes, 0xd6d6d6, 0x111110, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> LEPTOBRAMA_MUELLERI = registerEntityType("leptobrama_muelleri", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_SCHOOL_FISH, 0.6f, 0.6f, RegSchoolingEntity::setAttributes, 0xf6f6f0, 0x25282e, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<BettaEntity>> BETTA_SPLENDENS = registerEntityType("betta_splendens", BettaEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.3f, 0.3f, BettaEntity::setAttributes, 0xF12D03, 0x608EE9, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> SCATOPHAGUS_ARGUS = registerEntityType("scatophagus_argus", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.5f, 0.5f, RegSchoolingEntity::setAttributes, 0xbdc682, 0x1c201b, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> POMACANTHUS_IMPERATOR = registerEntityType("pomacanthus_imperator", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.5f, 0.5f, RegSchoolingEntity::setAttributes, 0x1f56f7, 0xf5f74b, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> NASO_BREVIROSTRIS = registerEntityType("naso_brevirostris", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.5f, 0.5f, RegSchoolingEntity::setAttributes, 0x718e91, 0x8b9aa0, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> ACANTHURUS_LEUCOSTERNON = registerEntityType("acanthurus_leucosternon", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.5f, 0.5f, RegSchoolingEntity::setAttributes, 0x3379ff, 0x263b63, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> ACANTHURUS_ACHILLES = registerEntityType("acanthurus_achilles", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.5f, 0.5f, RegSchoolingEntity::setAttributes, 0x3d3232, 0xff4905, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> ACANTHURUS_JAPONICUS = registerEntityType("acanthurus_japonicus", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.5f, 0.5f, RegSchoolingEntity::setAttributes, 0x8a6940, 0xffe500, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> ACANTHURUS_COERULEUS = registerEntityType("acanthurus_coeruleus", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.5f, 0.5f, RegSchoolingEntity::setAttributes, 0x056fd4, 0x002d87, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> ACANTHURUS_SOHAL = registerEntityType("acanthurus_sohal", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.5f, 0.5f, RegSchoolingEntity::setAttributes, 0xcac2f5, 0x262126, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> ACANTHURUS_LINEATUS = registerEntityType("acanthurus_lineatus", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.5f, 0.5f, RegSchoolingEntity::setAttributes, 0xfed210, 0x90dcff, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<GrazeSchoolingEntity>> PARACANTHURUS_HEPATUS = registerEntityType("paracanthurus_hepatus", GrazeSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.5f, 0.5f, GrazeSchoolingEntity::setAttributes, 0x3b69ff, 0x030208, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<GrazeSchoolingEntity>> ZANCLUS_CORNUTUS = registerEntityType("zanclus_cornutus", GrazeSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, GrazeSchoolingEntity::setAttributes, 0x151b1b, 0xf6fafa, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> CHELMON_ROSTRATUS = registerEntityType("chelmon_rostratus", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, RegSchoolingEntity::setAttributes, 0xee872f, 0xd8e1e8, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> CHAETODON_AURIGA = registerEntityType("chaetodon_auriga", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, RegSchoolingEntity::setAttributes, 0x393424, 0xffeb64, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> CENTROPYGE_BOYLEI = registerEntityType("centropyge_boylei", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, RegSchoolingEntity::setAttributes, 0xe71b00, 0xfcfcff, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> CENTROPYGE_LORICULA = registerEntityType("centropyge_loricula", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, RegSchoolingEntity::setAttributes, 0xff2700, 0x0c0c0c, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> CENTROPYGE_VENUSTA = registerEntityType("centropyge_venusta", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, RegSchoolingEntity::setAttributes, 0xfffc95, 0x230fdc, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> FORCIPIGER_FLAVISSIMUS = registerEntityType("forcipiger_flavissimus", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, RegSchoolingEntity::setAttributes, 0xffef48, 0x080a09, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> FORCIPIGER_LONGIROSTRIS = registerEntityType("forcipiger_longirostris", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, RegSchoolingEntity::setAttributes, 0xf8ca16, 0x231129, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> SIGANUS_VULPINUS = registerEntityType("siganus_vulpinus", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, RegSchoolingEntity::setAttributes, 0xf4e609, 0x0c0805, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<GrazeSchoolingEntity>> ZEBRASOMA_VELIFER = registerEntityType("zebrasoma_velifer", GrazeSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.6f, GrazeSchoolingEntity::setAttributes, 0x4d3d25, 0xb68e0b, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<GrazeSchoolingEntity>> ZEBRASOMA_FLAVESCENS = registerEntityType("zebrasoma_flavescens", GrazeSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, GrazeSchoolingEntity::setAttributes, 0xdabd04, 0xfffbb4, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CavefishEntity>> GITCHAK_NAKANA = registerEntityType("gitchak_nakana", CavefishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.5f, 0.5f, CavefishEntity::setAttributes, 0xc55522, 0xe71f11, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CavefishEntity>> CYPRINODON_DIABOLIS = registerEntityType("cyprinodon_diabolis", CavefishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.5f, 0.5f, CavefishEntity::setAttributes, 0x322f6d, 0x8599cd, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CavefishEntity>> AMBLYOPSIS_HOOSIERI = registerEntityType("amblyopsis_hoosieri", CavefishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.5f, 0.5f, CavefishEntity::setAttributes, 0xedcebc, 0xe6977a, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CavefishEntity>> KRYPTOGLANIS_SHAJII = registerEntityType("kryptoglanis_shajii", CavefishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.5f, 0.5f, CavefishEntity::setAttributes, 0xdb729d, 0xfcedf1, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CavefishEntity>> SINOCYCLOCHEILUS_LONGICORNUS = registerEntityType("sinocyclocheilus_longicornus", CavefishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.5f, 0.5f, CavefishEntity::setAttributes, 0xe4c08c, 0xc16b54, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CavefishEntity>> SINOCYCLOCHEILUS_ANATIROSTRIS = registerEntityType("sinocyclocheilus_anatirostris", CavefishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.5f, 0.5f, CavefishEntity::setAttributes, 0xecbca4, 0xa25547, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CavefishEntity>> SINOCYCLOCHEILUS_HYALINUS = registerEntityType("sinocyclocheilus_hyalinus", CavefishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.5f, 0.5f, CavefishEntity::setAttributes, 0xf6edd3, 0xd4c599, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<AenigmachannaEntity>> AENIGMACHANNA_GOLLUM = registerEntityType("aenigmachanna_gollum", AenigmachannaEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.4f, 0.4f, AenigmachannaEntity::setAttributes, 0xbe6435, 0x512500, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CavefishEntity>> NEOLISSOCHILUS_PNAR = registerEntityType("neolissochilus_pnar", CavefishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.4f, 0.4f, CavefishEntity::setAttributes, 0xcab2db, 0xca93ae, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CavefishEntity>> SATAN_EURYSTOMUS = registerEntityType("satan_eurystomus", CavefishEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.4f, 0.4f, CavefishEntity::setAttributes, 0xe5c79e, 0xbd8d4b, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<SeahorseEntity>> HIPPOCAMPUS_INGENS = registerEntityType("hippocampus_ingens", SeahorseEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.9f, SeahorseEntity::setAttributes, 0xf8b239, 0xa9761c, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<SeahorseEntity>> HIPPOCAMPUS_REIDI = registerEntityType("hippocampus_reidi", SeahorseEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.9f, SeahorseEntity::setAttributes, 0xffcc66, 0x1c130f, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<BovichtusEntity>> BOVICHTUS_VARIEGATUS = registerEntityType("bovichtus_variegatus", BovichtusEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.4f, 0.4f, BovichtusEntity::setAttributes, 0xb49689, 0x4d403e, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<HeterocongerEntity>> HETEROCONGER_HASSI = registerEntityType("heteroconger_hassi", HeterocongerEntity::new, ModMobCategories.ANIMALIA_SCHOOL_FISH, 0.4f, 0.4f, HeterocongerEntity::setAttributes, 0xe7dfc0, 0x272935, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<HeterocongerEntity>> HETEROCONGER_LUTEOLUS = registerEntityType("heteroconger_luteolus", HeterocongerEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, HeterocongerEntity::setAttributes, 0xb08d27, 0x755a0c, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<HeterocongerEntity>> HETEROCONGER_POLYZONA = registerEntityType("heteroconger_polyzona", HeterocongerEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, HeterocongerEntity::setAttributes, 0xf5efe3, 0x000400, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<HeterocongerEntity>> GORGASIA_PRECLARA = registerEntityType("gorgasia_preclara", HeterocongerEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, HeterocongerEntity::setAttributes, 0xe38309, 0xf3dcc1, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<HeterocongerEntity>> GORGASIA_BARNESI = registerEntityType("gorgasia_barnesi", HeterocongerEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, HeterocongerEntity::setAttributes, 0x92756f, 0xe4d5d5, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<HeterocongerEntity>> GORGASIA_JAPONICA = registerEntityType("gorgasia_japonica", HeterocongerEntity::new, ModMobCategories.ANIMALIA_FISH, 0.4f, 0.4f, HeterocongerEntity::setAttributes, 0x321007, 0xfcfff6, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> SARDINOPS_SAGAX = registerEntityType("sardinops_sagax", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.6f, 0.6f, RegSchoolingEntity::setAttributes, 0xd0d19e, 0x171908, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> SARDINOPS_MELANOSTICTA = registerEntityType("sardinops_melanosticta", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.6f, 0.6f, RegSchoolingEntity::setAttributes, 0xd4dfe2, 0x24303c, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> SARDINA_PILCHARDUS = registerEntityType("sardina_pilchardus", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.6f, 0.6f, RegSchoolingEntity::setAttributes, 0xececec, 0x4a6264, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<RegSchoolingEntity>> DUSSUMIERIA_ACUTA = registerEntityType("dussumieria_acuta", RegSchoolingEntity::new, ModMobCategories.ANIMALIA_FISH, 0.6f, 0.6f, RegSchoolingEntity::setAttributes, 0xffffff, 0x317598, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<BovichtusEntity>> CONGIOPODUS_TORVUS = registerEntityType("congiopodus_torvus", BovichtusEntity::new, ModMobCategories.ANIMALIA_BOTTOM_DWELLER_FISH, 0.6f, 0.6f, BovichtusEntity::setAttributes, 0x7d6d41, 0x3d351c, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<TautogaEntity>> TAUTOGA_ONITIS = registerEntityType("tautoga_onitis", TautogaEntity::new, ModMobCategories.ANIMALIA_FISH, 0.6f, 0.6f, TautogaEntity::setAttributes, 0x251d16, 0xe2ded9, true);
////
////    public static final DeferredHolder<EntityType<?>, EntityType<PangasianodonEntity>> PANGASIANODON_GIGAS = registerEntityType("pangasianodon_gigas", PangasianodonEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.9f, 0.9f, PangasianodonEntity::setAttributes, 0x384643, 0xb4ccc0, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<HydrocynusEntity>> HYDROCYNUS_GOLIATH = registerEntityType("hydrocynus_goliath", HydrocynusEntity::new, ModMobCategories.ANIMALIA_FRESHWATER_FISH, 0.9f, 0.9f, HydrocynusEntity::setAttributes, 0xb7b075, 0xc83226, true);
////    //fish spawn group until more sharks
////    public static final DeferredHolder<EntityType<?>, EntityType<SpinnerSharkEntity>> CARCHARHINUS_BREVIPINNA = registerEntityType("carcharhinus_brevipinna", SpinnerSharkEntity::new, ModMobCategories.ANIMALIA_FISH, 0.9f, 0.9f, SpinnerSharkEntity::setAttributes, 0x130e0d, 0xf5f3f3, true);
////
////    //Non Fish
////    public static final DeferredHolder<EntityType<?>, EntityType<CrayfishEntity>> PROCAMBARUS_CLARKII = registerEntityType("procambarus_clarkii", CrayfishEntity::new, ModMobCategories.ANIMALIA_WATER_INVERTEBRATE, 0.5f, 0.3f, CrayfishEntity::setAttributes, 0x932a2a, 0x202522, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CrayfishEntity>> PROCAMBARUS_ALLENI = registerEntityType("procambarus_alleni", CrayfishEntity::new, ModMobCategories.ANIMALIA_WATER_INVERTEBRATE, 0.5f, 0.3f, CrayfishEntity::setAttributes, 0xdb743a, 0x26a5c6, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CrayfishEntity>> PROCAMBARUS_VIRGINALIS = registerEntityType("procambarus_virginalis", CrayfishEntity::new, ModMobCategories.ANIMALIA_WATER_INVERTEBRATE, 0.5f, 0.3f, CrayfishEntity::setAttributes, 0x332b20, 0x8a7346, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<CrayfishEntity>> PROCAMBARUS_LUCIFUGUS = registerEntityType("procambarus_lucifugus", CrayfishEntity::new, ModMobCategories.ANIMALIA_WATER_INVERTEBRATE, 0.5f, 0.3f, CrayfishEntity::setAttributes, 0xab9782, 0xbbb8c9, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<WalkingCrustaceanEntity>> MUNIDOPSIS_POLYMORPHA = registerEntityType("munidopsis_polymorpha", WalkingCrustaceanEntity::new, ModMobCategories.ANIMALIA_WATER_INVERTEBRATE, 0.5f, 0.3f, WalkingCrustaceanEntity::setAttributes, 0xf0dbbc, 0xf5f2ec, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<PelagicInvertSwimmerEntity>> XIBALBANUS_TULUMENSIS = registerEntityType("xibalbanus_tulumensis", PelagicInvertSwimmerEntity::new, ModMobCategories.ANIMALIA_WATER_INVERTEBRATE, 0.5f, 0.3f, PelagicInvertSwimmerEntity::setAttributes, 0xe4e5de, 0x967869, true);
////    public static final DeferredHolder<EntityType<?>, EntityType<ProteusEntity>> PROTEUS_ANGUINUS = registerEntityType("proteus_anguinus", ProteusEntity::new, ModMobCategories.ANIMALIA_AQUATIC_CRITTER, 0.5f, 0.3f, ProteusEntity::setAttributes, 0xe0c3be, 0xd7565f, true);
//
//
//    //Actual Land animals
////    public static final DeferredHolder<EntityType<?>, EntityType<PangolinEntity>> SMUTSIA_GIGANTEA = registerEntityType("smutsia_gigantea", PangolinEntity::new, ModMobCategories.ANIMALIA_LAND, 1f, 1f, PangolinEntity::setAttributes, 0x8e6b3c, 0xffc06a);
////    public static final DeferredHolder<EntityType<?>, EntityType<HyemoschusEntity>> HYEMOSCHUS_AQUATICUS = registerEntityType("hyemoschus_aquaticus", HyemoschusEntity::new, ModMobCategories.ANIMALIA_LAND, 1f, 1f, HyemoschusEntity::setAttributes, 0x553933, 0xe0dbd9);
//    public static final DeferredHolder<EntityType<?>, EntityType<CrossarchusEntity>> CROSSARCHUS_OBSCURUS = registerEntityType("crossarchus_obscurus", CrossarchusEntity::new, ModMobCategories.ANIMALIA_LAND, 1f, 1f, CrossarchusEntity::setAttributes, 0xbd9067, 0x593d2b);
//    public static final DeferredHolder<EntityType<?>, EntityType<CrossarchusEntity>> CROSSARCHUS_PLATYCEPHALUS = registerEntityType("crossarchus_platycephalus", CrossarchusEntity::new, ModMobCategories.ANIMALIA_LAND, 1f, 1f, CrossarchusEntity::setAttributes, 0x1f1e1d, 0x918976);
////    public static final DeferredHolder<EntityType<?>, EntityType<MuntiacusEntity>> MUNTIACUS_MUNTJAK = registerEntityType("muntiacus_muntjak", MuntiacusEntity::new, ModMobCategories.ANIMALIA_LAND, 1f, 1f, MuntiacusEntity::setAttributes, 0x843919, 0x561504);
////    public static final DeferredHolder<EntityType<?>, EntityType<MoschusEntity>> MOSCHUS_MOSCHIFERUS = registerEntityType("moschus_moschiferus", MoschusEntity::new, ModMobCategories.ANIMALIA_LAND, 1f, 1f, MoschusEntity::setAttributes, 0x857764, 0xd6c7ae);
////    public static final DeferredHolder<EntityType<?>, EntityType<ElaphodusEntity>> ELAPHODUS_CEPHALOPHUS = registerEntityType("elaphodus_cephalophus", ElaphodusEntity::new, ModMobCategories.ANIMALIA_LAND, 1f, 1f, ElaphodusEntity::setAttributes, 0x413634, 0x4c322c);
////    public static final DeferredHolder<EntityType<?>, EntityType<GalictisEntity>> GALICTIS_VITTATA = registerEntityType("galictis_vittata", GalictisEntity::new, ModMobCategories.ANIMALIA_LAND, 1f, 1f, GalictisEntity::setAttributes, 0xe0e0e0, 0x1f1e1c);
////    public static final DeferredHolder<EntityType<?>, EntityType<GalictisEntity>> GALICTIS_CUJA = registerEntityType("galictis_cuja", GalictisEntity::new, ModMobCategories.ANIMALIA_LAND, 1f, 1f, GalictisEntity::setAttributes, 0xcacab6, 0x38322b);
////    public static final DeferredHolder<EntityType<?>, EntityType<AilurusFulgensEntity>> AILURUS_FULGENS = registerEntityType("ailurus_fulgens", AilurusFulgensEntity::new, ModMobCategories.ANIMALIA_LAND, 1f, 1f, AilurusFulgensEntity::setAttributes, 0xc25937, 0xe3c7af);
////    public static final DeferredHolder<EntityType<?>, EntityType<HystrixCristataEntity>> HYSTRIX_CRISTATA = registerEntityType("hystrix_cristata", HystrixCristataEntity::new, ModMobCategories.ANIMALIA_LAND, 1f, 1f, HystrixCristataEntity::setAttributes, 0x141010, 0xd7e1e3);
////    public static final DeferredHolder<EntityType<?>, EntityType<PenguinEntity>> EUDYPTULA_MINOR = registerEntityType("eudyptula_minor", (type, level) -> new PenguinEntity(type, level, PenguinEntity.Species.EUDYPTULA_MINOR), ModMobCategories.ANIMALIA_LAND, 0.8f, 1f, PenguinEntity::setAttributes, 0x1a3443, 0xf5f7f8);
////    public static final DeferredHolder<EntityType<?>, EntityType<PenguinEntity>> EUDYPTES_MOSELEYI = registerEntityType("eudyptes_moseleyi", (type, level) -> new PenguinEntity(type, level, PenguinEntity.Species.EUDYPTES_MOSELEYI), ModMobCategories.ANIMALIA_LAND, 0.8f, 1f, PenguinEntity::setAttributes, 0x25242c, 0xf0dc8b);
//
//    //Buggies
//    public static final DeferredHolder<EntityType<?>, EntityType<MillipedeEntity>> INVERSOTYPHLUS_AMMIRANDUS = registerEntityType("inversotyphlus_ammirandus", MillipedeEntity::new, ModMobCategories.ANIMALIA_INVERTEBRATE, 1f, 0.6f, MillipedeEntity::setAttributes, 0xda8c37, 0x3d2414);
//
//
//
//    public static final DeferredHolder<EntityType<?>, EntityType<WaterSpitProjectile>> WATER_SPIT = ENTITY_TYPES.register("water_spit",
//            () -> EntityType.Builder.<WaterSpitProjectile>of(WaterSpitProjectile::new, MobCategory.MISC).sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10).build("water_spit"));
//    public static final DeferredHolder<EntityType<?>, EntityType<QuillProjectile>> QUILL = ENTITY_TYPES.register("quill",
//            () -> EntityType.Builder.<QuillProjectile>of(QuillProjectile::new, MobCategory.MISC).sized(0.5F, 0.5F).clientTrackingRange(4).updateInterval(20).build("quill"));
//
//    public static final DeferredHolder<EntityType<?>, EntityType<AnimaliaGenericEgg>> MEDIUM_EGG = registerEggType("medium_egg", 0.3f, 0.4f);
//
//    //Supplier Helper Methods
//    public static <T extends Mob> DeferredHolder<EntityType<?>, EntityType<T>> registerEntityType
//    (String name, EntityType.EntityFactory<T> factory, MobCategory category, float width, float height, Supplier<AttributeSupplier> attributes, int eggBc, int eggHc) {
//        DeferredHolder<EntityType<?>, EntityType<T>> type = ENTITY_TYPES.register(name, () -> EntityType.Builder.of(factory, category).sized(width, height).build(name));
//        ATTRIBUTE_SUPPLIERS.put(type, attributes);
//        SPAWN_EGGS.register(name + "_spawn_egg", () -> new AnimaliaSpawnEggItem(type, eggBc, eggHc, new Item.Properties()));
//        return type;
//    }
//
//    public static <T extends Mob> DeferredHolder<EntityType<?>, EntityType<T>> registerEntityType
//            (String name, EntityType.EntityFactory<T> factory, MobCategory category, float width, float height, Supplier<AttributeSupplier> attributes, int eggBc, int eggHc, boolean bucketable) {
//        DeferredHolder<EntityType<?>, EntityType<T>> type = registerEntityType(name, factory, category, width, height, attributes, eggBc, eggHc);
//        if(bucketable) {
//            DeferredHolder<Item, Item> bucket = registerBucket(name + "_bucket", type);
//            BUCKET_MAP.put(name, bucket);
//        }
//        return type;
//    }
//
//    public static DeferredHolder<EntityType<?>, EntityType<AnimaliaGenericEgg>> registerEggType(String name, float width, float height) {
//        DeferredHolder<EntityType<?>, EntityType<AnimaliaGenericEgg>> type = ENTITY_TYPES.register(name, () -> EntityType.Builder.<AnimaliaGenericEgg>of(AnimaliaGenericEgg::new, MobCategory.MISC).sized(width, height).build(name));
//        ATTRIBUTE_SUPPLIERS.put(type, AnimaliaGenericEgg::setAttributes);
//        EGG_ITEM_MAP.put(name, EGG_ITEMS.register(name, () -> new GenericEntityEggItem(type, new Item.Properties().stacksTo(1))));
//        return type;
//    }
//
//    //These should not need to be touched
//    public static void register(IEventBus eventBus) {
//        ENTITY_TYPES.register(eventBus);
//        SPAWN_EGGS.register(eventBus);
//        BUCKETS.register(eventBus);
//        EGG_ITEMS.register(eventBus);
//    }
//
//    public static DeferredHolder<Item, Item> registerBucket(String name, Supplier<? extends EntityType<?>> type) {
//        return BUCKETS.register(name, () -> new AnimaliaBucketItem(type, () -> Fluids.WATER, () -> SoundEvents.BUCKET_EMPTY_FISH, new Item.Properties().stacksTo(1).craftRemainder(Items.BUCKET)));
//    }
//
//
//}
