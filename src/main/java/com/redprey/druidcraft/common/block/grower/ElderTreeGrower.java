package com.redprey.druidcraft.common.block.grower;

import com.redprey.druidcraft.core.registry.DruidFeatures;
import net.minecraft.core.Holder;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.jetbrains.annotations.Nullable;

public class ElderTreeGrower extends AbstractTreeGrower {

    @Nullable
    @Override
    protected Holder<? extends ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource randsource, boolean beehive) {
        return  DruidFeatures.DruidConfiguredFeatures.ELDER_TREE.getHolder().get();
    }
}
