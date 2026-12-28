//package net.lemon.animalia.registry.spawning;
//
//import net.lemon.animalia.registry.ModEntities;
//import net.lemon.animalia.registry.ModTags;
//import net.minecraft.tags.BiomeTags;
//import net.minecraft.world.entity.EntityType;
//import net.minecraft.world.level.biome.Biomes;
//import net.neoforged.neoforge.common.Tags;
//import net.neoforged.neoforge.registries.DeferredHolder;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//public class ModSpawns {
//    public static final List<SpawnEntry> ENTRIES = new ArrayList<>();
//    private static final Map<String, Integer> NAMES = new HashMap<>();
//
//    /***
//     * Parameter definitions:
//     * Type - the mob to spawn
//     * weight - a ratio against other mobs in the same biome. more weight = more slots on the wheel to land on
//     * minGroup/maxGroup - spawning group size
//     * selector - this is what biomes they spawn in. can be tags and individual biomes.
//     * The Y level and time based spawns are defined in the entity classes themselves by ActivityTime and SpawnBand
//     */
//    static {
//        add(ModEntities.DISSOSTICHUS_ELEGINOIDES, 5, 1, 2,
//                BiomeSelector.in(ModTags.Biomes.POLAR_OCEAN));
//        add(ModEntities.ELEGINOPS_MACLOVINUS, 8, 1, 3,
//                BiomeSelector.in(Biomes.FROZEN_RIVER, Biomes.SNOWY_BEACH));
//        add(ModEntities.PSEUDAPHRITIS_URVILLII, 8, 1, 2,
//                BiomeSelector.in(Biomes.FROZEN_RIVER));
//        add(ModEntities.PERCOPHIS_BRASILIENSIS, 6, 1, 2,
//                BiomeSelector.in(Biomes.LUKEWARM_OCEAN, Biomes.COLD_OCEAN));
//        add(ModEntities.POGONOPHRYNE_MARMORATA, 4, 1, 1,
//                BiomeSelector.in(ModTags.Biomes.POLAR_OCEAN));
//        add(ModEntities.CHAENOCEPHALUS_ACERATUS, 6, 1, 2,
//                BiomeSelector.in(ModTags.Biomes.POLAR_OCEAN));
//        add(ModEntities.CYGNODRACO_MAWSONI, 4, 1, 2,
//                BiomeSelector.in(ModTags.Biomes.POLAR_OCEAN));
//        add(ModEntities.SYNBRANCHUS_MARMORATUS, 5, 1, 1,
//                BiomeSelector.in(Tags.Biomes.IS_SWAMP));
//        add(ModEntities.CHAUDHURIA_CAUDATA, 4, 1, 1,
//                BiomeSelector.in(Biomes.MANGROVE_SWAMP));
//        add(ModEntities.MASTACEMBELUS_ARMATUS, 5, 1, 1,
//                BiomeSelector.in(Tags.Biomes.IS_SWAMP).or(Biomes.RIVER));
//        add(ModEntities.MASTACEMBELUS_ERYTHROTAENIA, 4, 1, 1,
//                BiomeSelector.in(Biomes.MANGROVE_SWAMP));
//        add(ModEntities.MACROGNATHUS_SIAMENSIS, 6, 1, 2,
//                BiomeSelector.in(Biomes.MANGROVE_SWAMP, Biomes.RIVER));
//        add(ModEntities.MASTACEMBELUS_BRICHARDI, 4, 1, 1,
//                BiomeSelector.in(Biomes.RIVER));
//        add(ModEntities.SINOBDELLA_SINENSIS, 5, 1, 1,
//                BiomeSelector.in(Biomes.RIVER));
//        add(ModEntities.RAKTHAMICHTHYS_INDICUS, 3, 1, 1,
//                BiomeSelector.in(Biomes.LUSH_CAVES, Biomes.DRIPSTONE_CAVES));
//        add(ModEntities.NEMATISTIUS_PECTORALIS, 2, 1, 1,
//                BiomeSelector.in(Biomes.LUKEWARM_OCEAN));
//        add(ModEntities.TOXOTES_CHATAREUS, 3, 1, 2,
//                BiomeSelector.in(Biomes.MANGROVE_SWAMP));
//        add(ModEntities.BETTA_SPLENDENS, 8, 1, 1,
//                BiomeSelector.in(Biomes.MANGROVE_SWAMP));
//        add(ModEntities.SCATOPHAGUS_ARGUS, 6, 2, 6,
//                BiomeSelector.in(Biomes.MANGROVE_SWAMP, Biomes.RIVER));
//        add(ModEntities.NASO_BREVIROSTRIS, 2, 1, 4,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.POMACANTHUS_IMPERATOR, 3, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.ZANCLUS_CORNUTUS, 4, 2, 6,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.PARACANTHURUS_HEPATUS, 3, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.CHELMON_ROSTRATUS, 4, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.CHAETODON_AURIGA, 3, 1, 3,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.SIGANUS_VULPINUS, 3, 1, 4,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.ZEBRASOMA_FLAVESCENS, 3, 2, 4,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.ZEBRASOMA_VELIFER, 2, 1, 3,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.PANGASIANODON_GIGAS, 2, 1, 1,
//                BiomeSelector.in(Biomes.MANGROVE_SWAMP));
//        add(ModEntities.HYDROCYNUS_GOLIATH, 2, 1, 1,
//                BiomeSelector.in(Biomes.RIVER));
//        add(ModEntities.INDOSTOMUS_PARADOXUS, 3, 1, 3,
//                BiomeSelector.in(Biomes.MANGROVE_SWAMP));
//        add(ModEntities.AMBLYOPSIS_HOOSIERI, 6, 1, 1,
//                BiomeSelector.in(Biomes.DRIPSTONE_CAVES));
//        add(ModEntities.SATAN_EURYSTOMUS, 3, 1, 1,
//                BiomeSelector.in(Biomes.DRIPSTONE_CAVES));
//        add(ModEntities.NEOLISSOCHILUS_PNAR, 3, 1, 1,
//                BiomeSelector.in(Biomes.LUSH_CAVES));
//        add(ModEntities.SINOCYCLOCHEILUS_LONGICORNUS, 3, 1, 1,
//                BiomeSelector.in(Biomes.LUSH_CAVES));
//        add(ModEntities.SINOCYCLOCHEILUS_HYALINUS, 3, 1, 1,
//                BiomeSelector.in(Biomes.LUSH_CAVES));
//        add(ModEntities.SINOCYCLOCHEILUS_ANATIROSTRIS, 2, 1, 1,
//                BiomeSelector.in(Biomes.LUSH_CAVES));
//        add(ModEntities.GITCHAK_NAKANA, 2, 1, 1,
//                BiomeSelector.in(Biomes.LUSH_CAVES));
//        add(ModEntities.KRYPTOGLANIS_SHAJII, 1, 1, 1,
//                BiomeSelector.in(Biomes.LUSH_CAVES));
//        add(ModEntities.CYPRINODON_DIABOLIS, 1, 2, 4,
//                BiomeSelector.in(Biomes.DRIPSTONE_CAVES));
//        add(ModEntities.AENIGMACHANNA_GOLLUM, 2, 1, 1,
//                BiomeSelector.in(Tags.Biomes.IS_CAVE));
//        add(ModEntities.LEPTOBRAMA_MUELLERI, 4, 8, 16,
//                BiomeSelector.in(Biomes.LUKEWARM_OCEAN));
//        add(ModEntities.HIPPOCAMPUS_INGENS, 2, 1, 3,
//                BiomeSelector.in(Biomes.LUKEWARM_OCEAN));
//        add(ModEntities.HIPPOCAMPUS_REIDI, 2, 1, 3,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.BOVICHTUS_VARIEGATUS, 4, 1, 2,
//                BiomeSelector.in(Biomes.SNOWY_BEACH));
//        add(ModEntities.HETEROCONGER_HASSI, 2, 4, 7,
//                BiomeSelector.in(Biomes.LUKEWARM_OCEAN));
//        add(ModEntities.HETEROCONGER_POLYZONA, 2, 4, 7,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.HETEROCONGER_LUTEOLUS, 3, 4, 7,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.GORGASIA_PRECLARA, 3, 1, 5,
//                BiomeSelector.in(Biomes.LUKEWARM_OCEAN));
//        add(ModEntities.GORGASIA_BARNESI, 3, 1, 5,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.GORGASIA_JAPONICA, 3, 3, 5,
//                BiomeSelector.in(Biomes.OCEAN));
//        add(ModEntities.ACANTHURUS_LEUCOSTERNON, 3, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.ACANTHURUS_JAPONICUS, 3, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.ACANTHURUS_SOHAL, 3, 1, 1,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.ACANTHURUS_COERULEUS, 6, 2, 4,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.ACANTHURUS_LINEATUS, 3, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.ACANTHURUS_ACHILLES, 3, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.FORCIPIGER_FLAVISSIMUS, 4, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.FORCIPIGER_LONGIROSTRIS, 2, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.CENTROPYGE_VENUSTA, 3, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.CENTROPYGE_LORICULA, 3, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.CENTROPYGE_BOYLEI, 1, 1, 2,
//                BiomeSelector.in(Biomes.WARM_OCEAN));
//        add(ModEntities.CARCHARHINUS_BREVIPINNA, 2, 1, 1,
//                BiomeSelector.in(Biomes.WARM_OCEAN, Biomes.DEEP_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN, Biomes.OCEAN));
//        add(ModEntities.DUSSUMIERIA_ACUTA, 3, 8, 16,
//                BiomeSelector.in(Biomes.DEEP_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN, Biomes.OCEAN));
//        add(ModEntities.SARDINA_PILCHARDUS, 3, 8, 16,
//                BiomeSelector.in(Biomes.DEEP_OCEAN, Biomes.OCEAN));
//        add(ModEntities.SARDINOPS_MELANOSTICTA, 3, 8, 16,
//                BiomeSelector.in(Biomes.DEEP_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN, Biomes.OCEAN));
//        add(ModEntities.SARDINOPS_SAGAX, 3, 8, 16,
//                BiomeSelector.in(Biomes.DEEP_OCEAN, Biomes.LUKEWARM_OCEAN, Biomes.DEEP_LUKEWARM_OCEAN, Biomes.OCEAN));
//        add(ModEntities.CONGIOPODUS_TORVUS, 2, 2, 3,
//                BiomeSelector.in(Biomes.LUKEWARM_OCEAN, Biomes.OCEAN));
//        add(ModEntities.TAUTOGA_ONITIS, 3, 1, 3,
//                BiomeSelector.in(Biomes.OCEAN, Biomes.DEEP_OCEAN));
//
//        add(ModEntities.PROCAMBARUS_CLARKII, 6, 1, 2,
//                BiomeSelector.in(Tags.Biomes.IS_SWAMP).or(Biomes.RIVER));
//        add(ModEntities.PROCAMBARUS_ALLENI, 5, 1, 2,
//                BiomeSelector.in(Tags.Biomes.IS_SWAMP));
//        add(ModEntities.PROCAMBARUS_VIRGINALIS, 4, 1, 1,
//                BiomeSelector.in(Biomes.RIVER));
//        add(ModEntities.PROCAMBARUS_LUCIFUGUS, 3, 1, 1,
//                BiomeSelector.in(Tags.Biomes.IS_CAVE));
//        add(ModEntities.XIBALBANUS_TULUMENSIS, 3, 1, 1,
//                BiomeSelector.in(Tags.Biomes.IS_CAVE));
//        add(ModEntities.PROTEUS_ANGUINUS, 2, 1, 1,
//                BiomeSelector.in(Biomes.DRIPSTONE_CAVES, Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_GRAVELLY_HILLS));
//        add(ModEntities.MUNIDOPSIS_POLYMORPHA, 5, 1, 3,
//                BiomeSelector.in(BiomeTags.IS_BEACH));
//
//        //land
//        add(ModEntities.SMUTSIA_GIGANTEA, 3, 1, 1,
//                BiomeSelector.in(BiomeTags.IS_SAVANNA));
//        add(ModEntities.HYEMOSCHUS_AQUATICUS, 2, 1, 1,
//                BiomeSelector.in(BiomeTags.IS_JUNGLE));
//        add(ModEntities.CROSSARCHUS_PLATYCEPHALUS, 3, 1, 4,
//                BiomeSelector.in(BiomeTags.IS_JUNGLE));
//        add(ModEntities.CROSSARCHUS_OBSCURUS, 3, 1, 3,
//                BiomeSelector.in(BiomeTags.IS_SAVANNA));
//        add(ModEntities.MUNTIACUS_MUNTJAK, 2, 1, 3,
//                BiomeSelector.in(BiomeTags.IS_JUNGLE));
//        add(ModEntities.MOSCHUS_MOSCHIFERUS, 2, 1, 2,
//                BiomeSelector.in(BiomeTags.IS_TAIGA));
//        add(ModEntities.ELAPHODUS_CEPHALOPHUS, 2, 1, 3,
//                BiomeSelector.in(BiomeTags.IS_TAIGA));
//        add(ModEntities.GALICTIS_CUJA, 2, 1, 3,
//                BiomeSelector.in(Biomes.WINDSWEPT_HILLS, Biomes.WINDSWEPT_FOREST, Biomes.WINDSWEPT_SAVANNA, Biomes.WINDSWEPT_GRAVELLY_HILLS));
//        add(ModEntities.GALICTIS_VITTATA, 2, 1, 3,
//                BiomeSelector.in(Biomes.SAVANNA, Biomes.FOREST, Biomes.BIRCH_FOREST));
//        add(ModEntities.AILURUS_FULGENS, 2, 1, 3,
//                BiomeSelector.in(Biomes.BAMBOO_JUNGLE));
//        add(ModEntities.HYSTRIX_CRISTATA, 2, 1, 3,
//                BiomeSelector.in(BiomeTags.IS_SAVANNA));
//        add(ModEntities.INVERSOTYPHLUS_AMMIRANDUS, 2, 1, 1,
//                BiomeSelector.in(BiomeTags.IS_OVERWORLD));
//        add(ModEntities.EUDYPTULA_MINOR, 2, 1, 2,
//                BiomeSelector.in(BiomeTags.IS_BEACH).colderThan(0.5F));
//        add(ModEntities.EUDYPTES_MOSELEYI, 2, 1, 2,
//                BiomeSelector.in(BiomeTags.IS_BEACH).colderThan(0.5F));
//
//    }
//
//    private static void add(DeferredHolder<EntityType<?>, ? extends EntityType<?>> type, int weight, int minGroup, int maxGroup, BiomeSelector selector) {
//        String base = type.getId().getPath();
//        int count = NAMES.merge(base, 1, Integer::sum);
//        String name = count == 1 ? base : base + "_" + count;
//        ENTRIES.add(new SpawnEntry(name, type, weight, minGroup, maxGroup, selector));
//    }
//
//    public record SpawnEntry(String name, DeferredHolder<EntityType<?>, ? extends EntityType<?>> type, int weight, int minGroup, int maxGroup, BiomeSelector selector) { }
//}