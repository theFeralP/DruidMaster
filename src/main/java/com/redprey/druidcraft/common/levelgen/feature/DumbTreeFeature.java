package com.redprey.druidcraft.common.levelgen.feature;

import com.mojang.serialization.Codec;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;

public class DumbTreeFeature extends Feature<TreeConfiguration> {
    public DumbTreeFeature(Codec<TreeConfiguration> p_65786_) {
        super(p_65786_);
    }

    @Override
    public boolean place(FeaturePlaceContext<TreeConfiguration> featurePlaceContext) {
        return false;
    }
}
