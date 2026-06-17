package com.redprey.druidcraft.core.registry;

import com.mojang.datafixers.util.Pair;
import com.redprey.druidcraft.common.block.ModifyBushBlock;
import com.redprey.druidcraft.common.block.grower.ElderTreeGrower;
import com.redprey.druidcraft.core.Druidcraft;
import com.teamabnormals.blueprint.common.block.sign.BlueprintStandingSignBlock;
import com.teamabnormals.blueprint.common.block.sign.BlueprintWallSignBlock;
import com.teamabnormals.blueprint.common.block.wood.*;
import com.teamabnormals.blueprint.core.util.PropertyUtil;
import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.PressurePlateBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;
import com.teamabnormals.blueprint.common.block.*;

import java.util.function.ToIntFunction;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DruidBlocks {
	public static final BlockSubRegistryHelper HELPER = Druidcraft.REGISTRY_HELPER.getBlockSubHelper();

    public static final RegistryObject<Block> BLUE_BERRY_BUSH = HELPER.createBlockNoItem("blue_berry_bush", () -> new ModifyBushBlock(DruidItems.BLUE_BERRIES,DruidItems.BLUE_BERRY_PIPS,false,DruidProperties.BLUE_BERRIES));
    public static final RegistryObject<Block> POTTED_BLUE_BERRIES = HELPER.createBlockNoItem("potted_blue_berries", () -> new FlowerPotBlock(BLUE_BERRY_BUSH.get(), PropertyUtil.flowerPot()));
    public static final RegistryObject<Block> BLUE_BERRY_BASKET = HELPER.createCompatBlock("berry_good", "blue_berry_basket", () -> new BlueprintDirectionalBlock(Block.Properties.of(Material.WOOD, MaterialColor.TERRACOTTA_BLUE).strength(1.5F).sound(SoundType.WOOD)), CreativeModeTab.TAB_DECORATIONS);

	public static final RegistryObject<Block> STRIPPED_ELDER_LOG = HELPER.createBlock("stripped_elder_log", () -> new StrippedLogBlock(DruidProperties.ELDER.log()), CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Block> STRIPPED_ELDER = HELPER.createBlock("stripped_elder", () -> new StrippedWoodBlock(DruidProperties.ELDER.log()), CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Block> ELDER_LOG = HELPER.createBlock("elder_log", () -> new LogBlock(STRIPPED_ELDER_LOG, DruidProperties.ELDER.log()), CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Block> ELDER = HELPER.createBlock("elder", () -> new WoodBlock(STRIPPED_ELDER, DruidProperties.ELDER.log()), CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Block> ELDER_LEAVES = HELPER.createBlock("elder_leaves", () -> new BlueprintLeavesBlock(DruidProperties.ELDER.leaves()), CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Block> ELDER_SAPLING = HELPER.createBlock("elder_sapling", () -> new BlueprintSaplingBlock(new ElderTreeGrower(), DruidProperties.ELDER.sapling()), CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Block> POTTED_ELDER_SAPLING = HELPER.createBlockNoItem("potted_elder_sapling", () -> new FlowerPotBlock(ELDER_SAPLING.get(), PropertyUtil.flowerPot()));
	public static final RegistryObject<Block> ELDER_PLANKS = HELPER.createBlock("elder_planks", () -> new PlanksBlock(DruidProperties.ELDER.planks()), CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Block> ELDER_STAIRS = HELPER.createBlock("elder_stairs", () -> new WoodStairBlock(ELDER_PLANKS.get().defaultBlockState(), DruidProperties.ELDER.planks()), CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Block> ELDER_SLAB = HELPER.createBlock("elder_slab", () -> new WoodSlabBlock(DruidProperties.ELDER.planks()), CreativeModeTab.TAB_BUILDING_BLOCKS);
	public static final RegistryObject<Block> ELDER_PRESSURE_PLATE = HELPER.createBlock("elder_pressure_plate", () -> new WoodPressurePlateBlock(PressurePlateBlock.Sensitivity.EVERYTHING, DruidProperties.ELDER.pressurePlate()), CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Block> ELDER_BUTTON = HELPER.createBlock("elder_button", () -> new BlueprintWoodButtonBlock(DruidProperties.ELDER.button()), CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Block> ELDER_FENCE = HELPER.createFuelBlock("elder_fence", () -> new WoodFenceBlock(DruidProperties.ELDER.planks()), 300, CreativeModeTab.TAB_DECORATIONS);
	public static final RegistryObject<Block> ELDER_FENCE_GATE = HELPER.createFuelBlock("elder_fence_gate", () -> new WoodFenceGateBlock(DruidProperties.ELDER.planks()), 300, CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Block> ELDER_DOOR = HELPER.createBlock("elder_door", () -> new WoodDoorBlock(DruidProperties.ELDER.door()), CreativeModeTab.TAB_REDSTONE);
	public static final RegistryObject<Block> ELDER_TRAPDOOR = HELPER.createBlock("elder_trapdoor", () -> new WoodTrapDoorBlock(DruidProperties.ELDER.trapdoor()), CreativeModeTab.TAB_REDSTONE);
	public static final Pair<RegistryObject<BlueprintStandingSignBlock>, RegistryObject<BlueprintWallSignBlock>> ELDER_SIGNS = HELPER.createSignBlock("elder", MaterialColor.TERRACOTTA_MAGENTA);

	public static final class DruidProperties {
		public static final PropertyUtil.WoodSetProperties DARKWOOD = PropertyUtil.WoodSetProperties.builder(MaterialColor.TERRACOTTA_BROWN).build();
		public static final PropertyUtil.WoodSetProperties ELDER = PropertyUtil.WoodSetProperties.builder(MaterialColor.TERRACOTTA_WHITE).build();

		public static final Block.Properties BLUE_BERRIES = Block.Properties.of(Material.PLANT).randomTicks().noCollission().sound(SoundType.SWEET_BERRY_BUSH);

		public static ToIntFunction<BlockState> getLightValueLit(int lightValue) {
			return (state) -> state.getValue(BlockStateProperties.LIT) ? lightValue : 0;
		}

		public static ToIntFunction<BlockState> getMaxLightValue() {
			return (state) -> 15;
		}

		public static ToIntFunction<BlockState> getLowerLightValue() {
			return (state) -> 10;
		}
	}
}

