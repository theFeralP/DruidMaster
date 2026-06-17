package com.redprey.druidcraft.core.data.server;

import com.redprey.druidcraft.core.Druidcraft;
import com.redprey.druidcraft.core.other.tags.DruidItemTags;
import com.redprey.druidcraft.core.registry.DruidItems;
import com.teamabnormals.blueprint.core.other.tags.BlueprintItemTags;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.tags.BlockTagsProvider;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.ExistingFileHelper;

public class DruidItemTagsProvider extends ItemTagsProvider {
    public DruidItemTagsProvider(DataGenerator generator, BlockTagsProvider blockTags, ExistingFileHelper helper) {
        super(generator, blockTags, Druidcraft.MODID, helper);
    }

    @Override
    public void addTags() {
        this.tag(DruidItemTags.SEEDS_BLUE_BERRY).add(DruidItems.BLUE_BERRY_PIPS.get());
        this.tag(Tags.Items.SEEDS).addTag(DruidItemTags.SEEDS_BLUE_BERRY);
        this.tag(BlueprintItemTags.CHICKEN_FOOD).add(DruidItems.BLUE_BERRY_PIPS.get());
    }

}
