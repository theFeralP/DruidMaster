package com.redprey.druidcraft.core.registry;

import com.mojang.datafixers.util.Pair;
import com.redprey.druidcraft.core.Druidcraft;
import com.teamabnormals.blueprint.core.util.registry.AbstractSubRegistryHelper;
import com.teamabnormals.blueprint.core.util.registry.ItemSubRegistryHelper;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.RegistryObject;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DruidItems {
    public static final ItemSubRegistryHelper HELPER = Druidcraft.REGISTRY_HELPER.getItemSubHelper();

    //public static final Pair<RegistryObject<Item>, RegistryObject<Item>> MAPLE_BOAT = HELPER.createBoatAndChestBoatItem("maple", DruidBlocks.MAPLE_PLANKS);
    //public static final RegistryObject<Item> MAPLE_FURNACE_BOAT = HELPER.createItem("maple_furnace_boat", ModList.get().isLoaded("boatload") ? DruidBoatTypes.MAPLE_FURNACE_BOAT : () -> new Item(new Item.Properties().tab(AbstractSubRegistryHelper.areModsLoaded("boatload") ? CreativeModeTab.TAB_TRANSPORTATION : null)));
    //public static final RegistryObject<Item> LARGE_MAPLE_BOAT = HELPER.createItem("large_maple_boat", ModList.get().isLoaded("boatload") ? DruidBoatTypes.LARGE_MAPLE_BOAT : () -> new Item(new Item.Properties().tab(AbstractSubRegistryHelper.areModsLoaded("boatload") ? CreativeModeTab.TAB_TRANSPORTATION : null)));

    //public static final RegistryObject<Item> SAP_BOTTLE = HELPER.createItem("sap_bottle", () -> new Item((new Item.Properties()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16).tab(CreativeModeTab.TAB_MATERIALS)));
    public static final RegistryObject<Item> ELDER_FLOWER_SYRUP = HELPER.createItem("elder_flower_syrup", () -> new HoneyBottleItem((new Item.Properties()).craftRemainder(Items.GLASS_BOTTLE).stacksTo(16).tab(CreativeModeTab.TAB_FOOD).food(DruidFoods.ELDER_FLOWER_SYRUP)));
    public static final RegistryObject<Item> BLUE_BERRIES = HELPER.createItem("blue_berries", AbstractSubRegistryHelper.areModsLoaded("berry_good") ? () -> new Item((new Item.Properties()).tab(CreativeModeTab.TAB_FOOD).food(DruidFoods.BLUE_BERRIES)) : () -> new ItemNameBlockItem(DruidBlocks.BLUE_BERRY_BUSH.get(), (new Item.Properties()).tab(CreativeModeTab.TAB_FOOD).food(DruidFoods.BLUE_BERRIES)));
    public static final RegistryObject<Item> BLUE_BERRY_PIPS = HELPER.createItem("blue_berry_pips", AbstractSubRegistryHelper.areModsLoaded("berry_good") ? () -> new ItemNameBlockItem(DruidBlocks.BLUE_BERRY_BUSH.get(), (new Item.Properties()).tab(CreativeModeTab.TAB_MISC)) : () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> APPLE_ELDER_BERRY_CRUMBLE = HELPER.createItem("apple_elder_berry_crumble", () -> new Item((new Item.Properties()).tab(CreativeModeTab.TAB_FOOD).food(DruidFoods.APPLE_ELDER_BERRY_CRUMBLE)));
    public static final RegistryObject<Item> BLUE_BERRY_MUFFIN = HELPER.createItem("blue_berry_muffin", () -> new Item((new Item.Properties()).tab(CreativeModeTab.TAB_FOOD).food(DruidFoods.BLUE_BERRY_MUFFIN)));
    public static final RegistryObject<Item> ELDER_BERRIES = HELPER.createItem("elder_berries", () -> new Item((new Item.Properties()).tab(CreativeModeTab.TAB_FOOD).food(DruidFoods.ELDER_BERRIES)));

    /*public static final RegistryObject<Item> SNAIL_SHELL_PIECE = HELPER.createItem("snail_shell_piece", () -> new Item((new Item.Properties()).tab(CreativeModeTab.TAB_MATERIALS)));
    public static final RegistryObject<Item> SNAIL_SHELL_CHESTPLATE = HELPER.createItem("snail_shell_chestplate", () -> new SnailShellChestplateItem(DruidTiers.SNAIL_SHELL, EquipmentSlot.CHEST, (new Item.Properties()).tab(CreativeModeTab.TAB_COMBAT)));

    public static final RegistryObject<Item> TURKEY_EGG = HELPER.createItem("turkey_egg", () -> new TurkeyEggItem(new Item.Properties().stacksTo(16).tab(CreativeModeTab.TAB_MISC)));
    public static final RegistryObject<Item> TURKEY_PIECE = HELPER.createItem("turkey_piece", () -> new Item((new Item.Properties()).tab(CreativeModeTab.TAB_FOOD).food(DruidFoods.TURKEY)));
    public static final RegistryObject<Item> COOKED_TURKEY_PIECE = HELPER.createItem("cooked_turkey_piece", () -> new Item((new Item.Properties()).tab(CreativeModeTab.TAB_FOOD).food(DruidFoods.COOKED_TURKEY)));

    public static final RegistryObject<Item> MAPLE_LEAF_BANNER_PATTERN = HELPER.createItem("maple_leaf_banner_pattern", () -> new BannerPatternItem(DruidBannerPatternTags.PATTERN_ITEM_MAPLE_LEAF, new Item.Properties().tab(CreativeModeTab.TAB_MISC).stacksTo(1)));
    public static final RegistryObject<Item> SWIRL_BANNER_PATTERN = HELPER.createItem("swirl_banner_pattern", () -> new BannerPatternItem(DruidBannerPatternTags.PATTERN_ITEM_SWIRL, new Item.Properties().tab(CreativeModeTab.TAB_MISC).stacksTo(1)));

    public static final RegistryObject<ForgeSpawnEggItem> SNAIL_SPAWN_EGG = HELPER.createSpawnEggItem("snail", DruidEntityTypes.SNAIL::get, 7355937, 14727558);
    public static final RegistryObject<ForgeSpawnEggItem> TURKEY_SPAWN_EGG = HELPER.createSpawnEggItem("turkey", DruidEntityTypes.TURKEY::get, 6765623, 5019859);*/

    public static class DruidFoods {
        public static final FoodProperties BLUE_BERRIES = (new FoodProperties.Builder()).nutrition(2).saturationMod(0.1F).build();
        public static final FoodProperties ELDER_BERRIES = (new FoodProperties.Builder()).nutrition(2).saturationMod(0.1F).effect(() -> new MobEffectInstance(MobEffects.HUNGER, 600, 0), 0.5F).build();
        public static final FoodProperties APPLE_ELDER_BERRY_CRUMBLE = (new FoodProperties.Builder()).nutrition(7).saturationMod(0.7F).build();
        public static final FoodProperties BLUE_BERRY_MUFFIN = (new FoodProperties.Builder()).nutrition(6).saturationMod(0.4F).build();
        public static final FoodProperties ELDER_FLOWER_SYRUP = (new FoodProperties.Builder()).nutrition(3).saturationMod(0.6F).build();
        public static final FoodProperties ELDER_SYRUP_BOTTLE = (new FoodProperties.Builder()).nutrition(3).saturationMod(0.6F).build();
    }
}
