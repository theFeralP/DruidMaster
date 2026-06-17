package com.redprey.druidcraft.core.other;

import com.google.common.collect.ImmutableMap;
import com.redprey.druidcraft.core.Druidcraft;
import com.redprey.druidcraft.core.registry.DruidBlocks;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.MissingMappingsEvent;
import net.minecraftforge.registries.MissingMappingsEvent.Mapping;

import java.util.List;
import java.util.Map;
@Mod.EventBusSubscriber(modid = Druidcraft.MODID)
public class DruidMappingEvents {
    @SubscribeEvent
    public static void onMissingMappings(MissingMappingsEvent event) {
        List<Mapping<Block>> blockMappings = event.getMappings(ForgeRegistries.Keys.BLOCKS, Druidcraft.MODID);

        Map<ResourceLocation, Block> blockRemapping = ImmutableMap.<ResourceLocation, Block>builder()
                .put(location("blue_berry_bush_pips"), DruidBlocks.BLUE_BERRY_BUSH.get())
                .build();

        for (Mapping<Block> mapping : blockMappings) {
            Block block = blockRemapping.get(mapping.getKey());
            if (block != null && ForgeRegistries.BLOCKS.getKey(block) != null) {
                mapping.remap(block);
            }
        }
    }

    public static ResourceLocation location(String name) {
        return new ResourceLocation(Druidcraft.MODID, name);
    }
}
