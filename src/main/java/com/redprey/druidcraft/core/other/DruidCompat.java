package com.redprey.druidcraft.core.other;

import com.redprey.druidcraft.core.DruidConfig;
import com.redprey.druidcraft.core.registry.DruidBlocks;
import com.redprey.druidcraft.core.registry.DruidItems;
import com.teamabnormals.blueprint.core.util.DataUtil;

public class DruidCompat {
    public static void registerCompat() {
        registerAnimalFoods();
        registerCompostables();
        registerFlammables();
    }

    private static void registerAnimalFoods() {
        DataUtil.addParrotFood(DruidItems.BLUE_BERRY_PIPS.get());
    }

    private static void registerCompostables() {
        DataUtil.registerCompostable(DruidBlocks.BLUE_BERRY_BASKET.get(), 1.0F);

        DataUtil.registerCompostable(DruidItems.BLUE_BERRY_PIPS.get(), 0.30F);
    }

    private static void registerFlammables() {
        DataUtil.registerFlammable(DruidBlocks.BLUE_BERRY_BASKET.get(), 5, 20);
    }
}
