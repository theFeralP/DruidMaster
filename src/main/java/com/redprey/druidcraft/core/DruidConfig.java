package com.redprey.druidcraft.core;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.ModList;
import org.apache.commons.lang3.tuple.Pair;

// esta clase, se encarga de modificar los items de ballas por medio de un archivo de configuración
public class DruidConfig {
    public static class Common {
        public final ForgeConfigSpec.ConfigValue<Boolean> berriesRequirePips;

        Common(ForgeConfigSpec.Builder builder) {
            builder.push("tweaks");
            builder.push("blue_berries");
            berriesRequirePips = builder.comment("If All Berry Bushes require pips to place, to prevent accidental placement").define("All Berries require pips", ModList.get().isLoaded("berry_good"));
            builder.pop();
            builder.pop();
        }
    }

    static final ForgeConfigSpec COMMON_SPEC;
    public static final DruidConfig.Common COMMON;

    static {
        final Pair<Common, ForgeConfigSpec> specPair = new ForgeConfigSpec.Builder().configure(DruidConfig.Common::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }
}
