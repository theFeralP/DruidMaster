package com.redprey.druidcraft.core;

import com.redprey.druidcraft.core.data.server.DruidBlockTagsProvider;
import com.redprey.druidcraft.core.other.DruidCompat;
import com.redprey.druidcraft.core.registry.DruidFeatures;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import net.minecraft.data.DataGenerator;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Druidcraft.MODID)
public class Druidcraft {
    public static final String MODID = "druidcraft"; // define la id del mod


    public static final RegistryHelper REGISTRY_HELPER = new RegistryHelper(MODID);

    public Druidcraft() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
		ModLoadingContext context = ModLoadingContext.get();
        MinecraftForge.EVENT_BUS.register(this);
        REGISTRY_HELPER.register(bus);

        DruidFeatures.FEATURES.register(bus);
        DruidFeatures.DruidConfiguredFeatures.CONFIGURED_FEATURES.register(bus);
        DruidFeatures.DruidPlacedFeatures.PLACED_FEATURES.register(bus);

        bus.addListener(this::commonSetup);
		bus.addListener(this::dataSetup);
        // Register the commonSetup method for modloading
        //bus.addListener(this::clientSetup);
        /*DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
			bus.addListener(this::registerLayerDefinitions);
			bus.addListener(this::registerRenderers);
		});*/
		context.registerConfig(ModConfig.Type.COMMON, DruidConfig.COMMON_SPEC);
	}
    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(DruidCompat::registerCompat);
        /*event.enqueueWork(() -> {
            DruidCompat.registerCompat();
            DruidPotions.registerBrewingRecipes();
            DruidEntityTypes.registerSpawns();
        });*/
    }

    /*private void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            DruidClientCompat.registerRenderLayers();
            DruidClientCompat.registerBlockColors();
        });
    }*/

    private void dataSetup(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        ExistingFileHelper helper = event.getExistingFileHelper();

        boolean includeServer = event.includeServer();
        DruidBlockTagsProvider blockTags = new DruidBlockTagsProvider(generator, helper);
        generator.addProvider(includeServer, blockTags);
        /*generator.addProvider(includeServer, new DruidItemTagsProvider(generator, blockTags, helper));
        generator.addProvider(includeServer, new DruidRecipeProvider(generator));
        generator.addProvider(includeServer, new DruidLootTableProvider(generator));
        generator.addProvider(includeServer, new DruidLootModifierProvider(generator));
        generator.addProvider(includeServer, new DruidAdvancementModifierProvider(generator));*/

        boolean includeClient = event.includeClient();
        /*generator.addProvider(includeClient, new DruidBlockStateProvider(generator, helper));
        generator.addProvider(includeClient, new DruidItemModelProvider(generator, helper));
        generator.addProvider(includeClient, new DruidLanguageProvider(generator));
        generator.addProvider(includeClient, new DruidSoundDefinitionsProvider(generator, helper));*/

        /*boolean includeServer = event.includeServer();
        DruidBlockTagsProvider blockTags = new DruidBlockTagsProvider(generator, helper);
        generator.addProvider(includeServer, blockTags);
        generator.addProvider(includeServer, new DruidItemTagsProvider(generator, blockTags, helper));
        generator.addProvider(includeServer, new DruidBiomeTagsProvider(generator, helper));
        generator.addProvider(includeServer, new DruidBannerPatternTagsProvider(generator, helper));
        generator.addProvider(includeServer, new DruidPaintingVariantTagsProvider(generator, helper));
        generator.addProvider(includeServer, new DruidStructureTagsProvider(generator, helper));
        generator.addProvider(includeServer, new DruidEntityTypeTagsProvider(generator, helper));
        generator.addProvider(includeServer, new DruidRecipeProvider(generator));
        generator.addProvider(includeServer, new DruidAdvancementProvider(generator, helper));
        generator.addProvider(includeServer, new DruidLootTableProvider(generator));
        generator.addProvider(includeServer, new DruidAdvancementModifierProvider(generator));
        generator.addProvider(includeServer, new DruidModdedBiomeSliceProvider(generator));
        generator.addProvider(includeServer, DruidBiomeModifierProvider.create(generator, helper));

        boolean includeClient = event.includeClient();
        generator.addProvider(includeClient, new DruidItemModelProvider(generator, helper));
        generator.addProvider(includeClient, new DruidBlockStateProvider(generator, helper));*/
    }

    /*@OnlyIn(Dist.CLIENT)
    private void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(DruidModelLayers.SNAIL, SnailModel::createBodyLayer);
        event.registerLayerDefinition(DruidModelLayers.TURKEY, TurkeyModel::createBodyLayer);
    }*/

    /*@OnlyIn(Dist.CLIENT)
    private void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(DruidEntityTypes.SNAIL.get(), SnailRenderer::new);
        event.registerEntityRenderer(DruidEntityTypes.TURKEY.get(), TurkeyRenderer::new);
        event.registerEntityRenderer(DruidEntityTypes.TURKEY_EGG.get(), TurkeyEggRenderer::new);
    }*/
}
