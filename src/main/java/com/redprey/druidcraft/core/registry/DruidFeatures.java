package com.redprey.druidcraft.core.registry;

import com.google.common.collect.ImmutableList;
import com.redprey.druidcraft.common.levelgen.feature.ElderTreeFeature;
import com.redprey.druidcraft.core.Druidcraft;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.function.Supplier;

import static net.minecraft.data.worldgen.placement.PlacementUtils.register;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DruidFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(ForgeRegistries.FEATURES, Druidcraft.MODID);

    public static final RegistryObject<Feature<TreeConfiguration>> ELDER_TREE = FEATURES.register("elder_tree", () -> new ElderTreeFeature(TreeConfiguration.CODEC));


    public static final class Configs {
        // se incluyen las configureciones para los arboles, BUSCAR EN LOS MAPPINGS PARA MAS INFO
        // parte del video donde se explica esto:
        public static final TreeConfiguration ELDER_TREE_CONFIG = createElderTree().build();

        private static TreeConfiguration.TreeConfigurationBuilder createElderTree() {
            return createCustomTree(BlockStateProvider.simple(DruidBlocks.ELDER_LOG.get()), new StraightTrunkPlacer(3, 1, 1), BlockStateProvider.simple(DruidBlocks.ELDER_LEAVES.get()));
        }

        private static TreeConfiguration.TreeConfigurationBuilder createCustomTree(BlockStateProvider logProvider, TrunkPlacer trunkPlacer, BlockStateProvider leavesProvider) {
            return new TreeConfiguration.TreeConfigurationBuilder(logProvider, trunkPlacer, leavesProvider, new BlobFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0), 0), new TwoLayersFeatureSize(0, 0, 0)).ignoreVines();
        }

    }
    
    public static final class DruidConfiguredFeatures {
        public static final DeferredRegister<ConfiguredFeature<?, ?>> CONFIGURED_FEATURES = DeferredRegister.create(Registry.CONFIGURED_FEATURE_REGISTRY, Druidcraft.MODID);

        public static final RegistryObject<ConfiguredFeature<TreeConfiguration, ?>> ELDER_TREE = register("elder_tree", () -> new ConfiguredFeature<>(DruidFeatures.ELDER_TREE.get(), Configs.ELDER_TREE_CONFIG));
        //public static final RegistryObject<ConfiguredFeature<RandomPatchConfiguration, ?>> PATCH_BLUE_BERRY_BUSH = register("patch_blue_berry_bush", () -> new ConfiguredFeature<>(Feature.RANDOM_PATCH, FeatureUtils.simplePatchConfiguration(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(DruidBlocks.BLUE_BERRY_BUSH.get().defaultBlockState().setValue(ModifyBushBlock.AGE, 3))), List.of(Blocks.GRASS_BLOCK))));

        private static <FC extends FeatureConfiguration, F extends Feature<FC>> RegistryObject<ConfiguredFeature<FC, ?>> register(String name, Supplier<ConfiguredFeature<FC, F>> feature) {
            return CONFIGURED_FEATURES.register(name, feature);
        }
    }

    public static final class DruidPlacedFeatures {
        public static final DeferredRegister<PlacedFeature> PLACED_FEATURES = DeferredRegister.create(Registry.PLACED_FEATURE_REGISTRY, Druidcraft.MODID);

        public static final RegistryObject<PlacedFeature> ELDER_TREE = register("elder_tree", DruidConfiguredFeatures.ELDER_TREE, PlacementUtils.filteredByBlockSurvival(Blocks.OAK_SAPLING));

        private static ImmutableList<PlacementModifier> treePlacement(PlacementModifier modifier, PlacementModifier... extraModifiers) {
            return ImmutableList.<PlacementModifier>builder().add(modifier).add(InSquarePlacement.spread()).add(VegetationPlacements.TREE_THRESHOLD).add(PlacementUtils.HEIGHTMAP_OCEAN_FLOOR).add(BiomeFilter.biome()).add(extraModifiers).build();
        }

        private static RegistryObject<PlacedFeature> register(String name, RegistryObject<? extends ConfiguredFeature<?, ?>> feature, PlacementModifier... placementModifiers) {
            return register(name, feature, List.of(placementModifiers));
        }

        @SuppressWarnings("unchecked")
        private static RegistryObject<PlacedFeature> register(String name, RegistryObject<? extends ConfiguredFeature<?, ?>> feature, List<PlacementModifier> placementModifiers) {
            return PLACED_FEATURES.register(name, () -> new PlacedFeature((Holder<ConfiguredFeature<?, ?>>) feature.getHolder().get(), ImmutableList.copyOf(placementModifiers)));
        }

        // aqui se registrna los biomas donde se generaŕan los features
    }
}
