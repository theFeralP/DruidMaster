package com.redprey.druidcraft.core.other;

import com.redprey.druidcraft.core.DruidConfig;
import com.redprey.druidcraft.core.Druidcraft;
import com.redprey.druidcraft.core.registry.DruidItems;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Druidcraft.MODID)
public class DruidEvents {
    @SubscribeEvent
    public static void rightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack stack = event.getItemStack();
        if (DruidConfig.COMMON.berriesRequirePips.get() && stack.is(DruidItems.BLUE_BERRIES.get())) {
            event.setUseItem(Event.Result.DENY);
        }
    }
}
