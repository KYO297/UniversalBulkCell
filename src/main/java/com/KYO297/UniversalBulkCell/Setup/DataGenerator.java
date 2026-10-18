package com.KYO297.UniversalBulkCell.Setup;


import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static com.KYO297.UniversalBulkCell.UniversalBulkCell.MODID;

@Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerator {
    @SubscribeEvent
    public static void onGatherData(GatherDataEvent dataEvent) {
        final var pack = dataEvent.getGenerator().getVanillaPack(true);
        final var existingFileHelper = dataEvent.getExistingFileHelper();
        pack.addProvider(packOutput -> new ItemModelProvider(packOutput, existingFileHelper));
    }
}
