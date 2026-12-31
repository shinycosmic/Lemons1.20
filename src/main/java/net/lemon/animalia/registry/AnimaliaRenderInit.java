package net.lemon.animalia.registry;

import net.lemon.animalia.Animalia;
import net.lemon.animalia.entity.bases.helpers.AnimaliaEntityEggVar;
import net.lemon.animalia.entity.bases.helpers.ISizeMult;
import net.lemon.animalia.entity.model.AnimaliaCustomModel;
import net.lemon.animalia.entity.render.*;
import net.lemon.animalia.entity.render.AnimaliaCustomRenderer;
import net.lemon.animalia.entity.render.bases.AnimaliaGenericEggRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.registries.DeferredHolder;
import software.bernie.geckolib.animatable.GeoAnimatable;

import java.util.HashMap;
import java.util.Map;

public class AnimaliaRenderInit {
    private static final Map<EntityType<?>, Assets> FILES = new HashMap<>();

    public static void init() {
        //put render initializers here
        for (AnimaliaEntityEggVar variant : AnimaliaEntityEggVar.values()) {
            EntityRenderers.register(variant.getType(), AnimaliaGenericEggRenderer::new);
        }

        creature(ModEntities.DISSOSTICHUS_ELEGINOIDES).geo("chileanseabass").texture("chileanseabass").anim("notothen").baby("babynotothen", "babygenericnotothen");
        creature(ModEntities.ELEGINOPS_MACLOVINUS).model("eleginops").texture("eleginops").baby("babynotothen", "babygenericnotothen");
        //        EntityRenderers.register(ModEntities.PSEUDAPHRITIS_URVILLII.get(), PseudaphritisUrvilliiRenderer::new);
//        EntityRenderers.register(ModEntities.BETTA_SPLENDENS.get(), BettaSplendensRenderer::new);
        creature(ModEntities.PERCOPHIS_BRASILIENSIS).geo("percophisbrasiliensis").anim("percophis").baby("babynotothen", "babygenericnotothen");
        //        EntityRenderers.register(ModEntities.SYNBRANCHUS_MARMORATUS.get(), SynbranchusMarmoratusRenderer::new);
//        EntityRenderers.register(ModEntities.CHAUDHURIA_CAUDATA.get(), ChaudhuriaCaudataRenderer::new);
//        EntityRenderers.register(ModEntities.MASTACEMBELUS_ERYTHROTAENIA.get(), MastacembelusErythrotaeniaRenderer::new);
//        EntityRenderers.register(ModEntities.MASTACEMBELUS_ARMATUS.get(), MastacembelusArmatusRenderer::new);
//        EntityRenderers.register(ModEntities.MASTACEMBELUS_BRICHARDI.get(), MastacembelusBrichardiRenderer::new);
//        EntityRenderers.register(ModEntities.MACROGNATHUS_SIAMENSIS.get(), MacrognathusSiamensisRenderer::new);
//        EntityRenderers.register(ModEntities.SINOBDELLA_SINENSIS.get(), SinobdellaSinensisRenderer::new);
//        EntityRenderers.register(ModEntities.RAKTHAMICHTHYS_INDICUS.get(), RakthamichthysIndicusRenderer::new);
//        EntityRenderers.register(ModEntities.NEMATISTIUS_PECTORALIS.get(), NematistiusPectoralisRenderer::new);
//        EntityRenderers.register(ModEntities.TOXOTES_CHATAREUS.get(), ToxotesChatareusRenderer::new);
//        EntityRenderers.register(ModEntities.POGONOPHRYNE_MARMORATA.get(), PogonophryneMarmorataRenderer::new);
//        EntityRenderers.register(ModEntities.CHAENOCEPHALUS_ACERATUS.get(), ChaenocephalusAceratusRenderer::new);
//        EntityRenderers.register(ModEntities.CYGNODRACO_MAWSONI.get(), CygnodracoMawsoniRenderer::new);
//        EntityRenderers.register(ModEntities.SCATOPHAGUS_ARGUS.get(), ScatophagusArgusRenderer::new);
//        EntityRenderers.register(ModEntities.PROCAMBARUS_VIRGINALIS.get(), ProcambarusRenderer::new);
//        EntityRenderers.register(ModEntities.PROCAMBARUS_ALLENI.get(), ProcambarusRenderer::new);
//        EntityRenderers.register(ModEntities.PROCAMBARUS_CLARKII.get(), ProcambarusRenderer::new);
//        EntityRenderers.register(ModEntities.PROCAMBARUS_LUCIFUGUS.get(), ProcambarusRenderer::new);
//        EntityRenderers.register(ModEntities.PANGASIANODON_GIGAS.get(), PangasianodonGigasRenderer::new);
//        EntityRenderers.register(ModEntities.POMACANTHUS_IMPERATOR.get(), PomacanthusImperatorRenderer::new);
//        EntityRenderers.register(ModEntities.NASO_BREVIROSTRIS.get(), NasoBrevirostrisRenderer::new);
//        EntityRenderers.register(ModEntities.ZANCLUS_CORNUTUS.get(), ZanclusCornutusRenderer::new);
//        EntityRenderers.register(ModEntities.PARACANTHURUS_HEPATUS.get(), ParacanthurusHepatusRenderer::new);
//        EntityRenderers.register(ModEntities.CHELMON_ROSTRATUS.get(), ChelmonRostratusRenderer::new);
//        EntityRenderers.register(ModEntities.CHAETODON_AURIGA.get(), ChaetodonAurigaRenderer::new);
//        EntityRenderers.register(ModEntities.SIGANUS_VULPINUS.get(), SiganusVulpinusRenderer::new);
//        EntityRenderers.register(ModEntities.ZEBRASOMA_VELIFER.get(), ZebrasomaVeliferRenderer::new);
//        EntityRenderers.register(ModEntities.ZEBRASOMA_FLAVESCENS.get(), ZebrasomaFlavescensRenderer::new);
//        EntityRenderers.register(ModEntities.HYDROCYNUS_GOLIATH.get(), HydrocynusGoliathRenderer::new);
//        EntityRenderers.register(ModEntities.INDOSTOMUS_PARADOXUS.get(), IndostomusParadoxusRenderer::new);
//        EntityRenderers.register(ModEntities.AMBLYOPSIS_HOOSIERI.get(), CavefishRenderer::new);
//        EntityRenderers.register(ModEntities.GITCHAK_NAKANA.get(), CavefishRenderer::new);
//        EntityRenderers.register(ModEntities.KRYPTOGLANIS_SHAJII.get(), CavefishRenderer::new);
//        EntityRenderers.register(ModEntities.SINOCYCLOCHEILUS_ANATIROSTRIS.get(), CavefishRenderer::new);
//        EntityRenderers.register(ModEntities.SINOCYCLOCHEILUS_HYALINUS.get(), CavefishRenderer::new);
//        EntityRenderers.register(ModEntities.SINOCYCLOCHEILUS_LONGICORNUS.get(), CavefishRenderer::new);
//        EntityRenderers.register(ModEntities.CYPRINODON_DIABOLIS.get(), CavefishRenderer::new);
//        EntityRenderers.register(ModEntities.AENIGMACHANNA_GOLLUM.get(), AenigmachannaRenderer::new);
//        EntityRenderers.register(ModEntities.LEPTOBRAMA_MUELLERI.get(), LeptobramaMuelleriRenderer::new);
//        EntityRenderers.register(ModEntities.HIPPOCAMPUS_INGENS.get(), HippocampusIngensRenderer::new);
//        EntityRenderers.register(ModEntities.HIPPOCAMPUS_REIDI.get(), HippocampusIngensRenderer::new);
//        EntityRenderers.register(ModEntities.BOVICHTUS_VARIEGATUS.get(), BovichtusVariegatusRenderer::new);
//        EntityRenderers.register(ModEntities.HETEROCONGER_HASSI.get(), HeterocongerRenderer::new);
//        EntityRenderers.register(ModEntities.HETEROCONGER_POLYZONA.get(), HeterocongerRenderer::new);
//        EntityRenderers.register(ModEntities.HETEROCONGER_LUTEOLUS.get(), HeterocongerRenderer::new);
//        EntityRenderers.register(ModEntities.GORGASIA_JAPONICA.get(), HeterocongerRenderer::new);
//        EntityRenderers.register(ModEntities.GORGASIA_BARNESI.get(), HeterocongerRenderer::new);
//        EntityRenderers.register(ModEntities.GORGASIA_PRECLARA.get(), HeterocongerRenderer::new);
//        EntityRenderers.register(ModEntities.ACANTHURUS_LEUCOSTERNON.get(), AcanthurusRenderer::new);
//        EntityRenderers.register(ModEntities.ACANTHURUS_ACHILLES.get(), AcanthurusRenderer::new);
//        EntityRenderers.register(ModEntities.ACANTHURUS_COERULEUS.get(), AcanthurusRenderer::new);
//        EntityRenderers.register(ModEntities.ACANTHURUS_SOHAL.get(), AcanthurusSlenderRenderer::new);
//        EntityRenderers.register(ModEntities.ACANTHURUS_JAPONICUS.get(), AcanthurusRenderer::new);
//        EntityRenderers.register(ModEntities.ACANTHURUS_LINEATUS.get(), AcanthurusSlenderRenderer::new);
//        EntityRenderers.register(ModEntities.FORCIPIGER_LONGIROSTRIS.get(), ForcipigerRenderer::new);
//        EntityRenderers.register(ModEntities.FORCIPIGER_FLAVISSIMUS.get(), ForcipigerRenderer::new);
//        EntityRenderers.register(ModEntities.NEOLISSOCHILUS_PNAR.get(), CavefishRenderer::new);
//        EntityRenderers.register(ModEntities.SATAN_EURYSTOMUS.get(), CavefishRenderer::new);
//        EntityRenderers.register(ModEntities.CENTROPYGE_LORICULA.get(), CentropygeRenderer::new);
//        EntityRenderers.register(ModEntities.CENTROPYGE_VENUSTA.get(), CentropygeRenderer::new);
//        EntityRenderers.register(ModEntities.CENTROPYGE_BOYLEI.get(), CentropygeRobustRenderer::new);
//        EntityRenderers.register(ModEntities.XIBALBANUS_TULUMENSIS.get(), PelagicInvertSwimmerRenderer::new);
//        EntityRenderers.register(ModEntities.CARCHARHINUS_BREVIPINNA.get(), CarcharhinusBrevipinnaRenderer::new);
//        EntityRenderers.register(ModEntities.PROTEUS_ANGUINUS.get(), ProteusAnguinusRenderer::new);
//        EntityRenderers.register(ModEntities.MUNIDOPSIS_POLYMORPHA.get(), MunidopsisRenderer::new);
//        EntityRenderers.register(ModEntities.DUSSUMIERIA_ACUTA.get(), SardineRenderer::new);
//        EntityRenderers.register(ModEntities.SARDINOPS_MELANOSTICTA.get(), SardineRenderer::new);
//        EntityRenderers.register(ModEntities.SARDINOPS_SAGAX.get(), SardineRenderer::new);
//        EntityRenderers.register(ModEntities.SARDINA_PILCHARDUS.get(), SardineRenderer::new);
//        EntityRenderers.register(ModEntities.CONGIOPODUS_TORVUS.get(), CongiopodusTorvusRenderer::new);
//        EntityRenderers.register(ModEntities.TAUTOGA_ONITIS.get(), TautogaOnitisRenderer::new);

//        //Land
//        EntityRenderers.register(ModEntities.SMUTSIA_GIGANTEA.get(), SmutsiaGiganteaRenderer::new);
//        EntityRenderers.register(ModEntities.HYEMOSCHUS_AQUATICUS.get(), HyemoschusAquaticusRenderer::new);
        creature(ModEntities.CROSSARCHUS_OBSCURUS).model("crossarchus").baby("babymongoose", "babymongoose");
        creature(ModEntities.CROSSARCHUS_PLATYCEPHALUS).model("crossarchus").baby("babymongoose", "babymongoose");
//        EntityRenderers.register(ModEntities.MUNTIACUS_MUNTJAK.get(), MuntiacusMuntjakRenderer::new);
//        EntityRenderers.register(ModEntities.MOSCHUS_MOSCHIFERUS.get(), MoschusMoschiferusRenderer::new);
//        EntityRenderers.register(ModEntities.ELAPHODUS_CEPHALOPHUS.get(), ElaphodusCephalophusRenderer::new);
//        EntityRenderers.register(ModEntities.GALICTIS_CUJA.get(), GalictisRenderer::new);
//        EntityRenderers.register(ModEntities.GALICTIS_VITTATA.get(), GalictisRenderer::new);
//        EntityRenderers.register(ModEntities.AILURUS_FULGENS.get(), AilurusFulgensRenderer::new);
//        EntityRenderers.register(ModEntities.HYSTRIX_CRISTATA.get(), HystrixCristataRenderer::new);
        creature(ModEntities.INVERSOTYPHLUS_AMMIRANDUS);
//        EntityRenderers.register(ModEntities.EUDYPTULA_MINOR.get(), PenguinRenderer::new);
//        EntityRenderers.register(ModEntities.EUDYPTES_MOSELEYI.get(), PenguinRenderer::new);


        EntityRenderers.register(ModEntities.WATER_SPIT.get(), WaterSpitRenderer::new);
        EntityRenderers.register(ModEntities.QUILL.get(), QuillRenderer::new);

    }

    public static Assets assets(Entity entity) {
        return FILES.get(entity.getType());
    }

    private static <T extends LivingEntity & GeoAnimatable & ISizeMult> Assets creature(DeferredHolder<EntityType<?>, EntityType<T>> type) {
        Assets files = new Assets(type.getId().getPath());
        FILES.put(type.get(), files);
        EntityRenderers.register(type.get(), context -> new AnimaliaCustomRenderer<>(context, new AnimaliaCustomModel<>()));
        return files;
    }

    public static class Assets {
        private final String id;
        private ResourceLocation geo;
        private ResourceLocation anim;
        private ResourceLocation texture;
        private ResourceLocation babyGeo;
        private ResourceLocation babyAnim;
        private ResourceLocation babyTexture;

        private Assets(String id) {
            this.id = id;
            this.model(id).texture(id);
        }

        public Assets geo(String name) {
            this.geo = path("geo/" + name + ".geo.json");
            return this;
        }

        public Assets anim(String name) {
            this.anim = path("animations/" + name + ".animation.json");
            return this;
        }

        public Assets texture(String name) {
            this.texture = path("textures/entity/" + name + ".png");
            return this;
        }

        public Assets model(String name) {
            return this.geo(name).anim(name);
        }

        public Assets baby(String model) {
            return this.baby(model, "baby" + this.id);
        }

        public Assets baby(String model, String texture) {
            this.babyGeo = path("geo/" + model + ".geo.json");
            this.babyAnim = path("animations/" + model + ".animation.json");
            this.babyTexture = path("textures/entity/" + texture + ".png");
            return this;
        }

        public ResourceLocation getGeo(Entity entity) {
            return isBaby(entity) && this.babyGeo != null ? this.babyGeo : this.geo;
        }

        public ResourceLocation getAnim(Entity entity) {
            return isBaby(entity) && this.babyAnim != null ? this.babyAnim : this.anim;
        }

        public ResourceLocation getTexture(Entity entity) {
            return isBaby(entity) && this.babyTexture != null ? this.babyTexture : this.texture;
        }

        private static boolean isBaby(Entity entity) {
            return entity instanceof LivingEntity living && living.isBaby();
        }

        private static ResourceLocation path(String path) {
            return ResourceLocation.fromNamespaceAndPath(Animalia.MODID, path);
        }
    }
}
