package com.KYO297.UniversalBulkCell.Setup;

import appeng.items.storage.BasicStorageCell;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static com.KYO297.UniversalBulkCell.UniversalBulkCell.CELL;
import static com.KYO297.UniversalBulkCell.UniversalBulkCell.MODID;

@Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {
    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register(BasicStorageCell::getColor, CELL.get());
    }
}