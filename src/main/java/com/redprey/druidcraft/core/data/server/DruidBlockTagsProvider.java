package com.redprey.druidcraft.core.data.server;

import com.redprey.druidcraft.core.Druidcraft;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.tags.BlockTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.ExistingFileHelper;

import static com.redprey.druidcraft.core.registry.DruidBlocks.BLUE_BERRY_BASKET;

public class DruidBlockTagsProvider extends BlockTagsProvider {
    public DruidBlockTagsProvider(DataGenerator generator, ExistingFileHelper existingFileHelper) {
        super(generator, Druidcraft.MODID, existingFileHelper);
    }

    @Override
    public void addTags() {
        this.tag(BlockTags.MINEABLE_WITH_AXE).add(BLUE_BERRY_BASKET.get());
    }
}
