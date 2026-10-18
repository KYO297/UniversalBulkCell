package com.KYO297.UniversalBulkCell.Setup;

import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;

import static appeng.core.AppEng.makeId;
import static com.KYO297.UniversalBulkCell.UniversalBulkCell.MODID;
import static net.minecraft.resources.ResourceLocation.fromNamespaceAndPath;

public class ItemModelProvider extends net.minecraftforge.client.model.generators.ItemModelProvider {
    public ItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        singleTexture(fromNamespaceAndPath(MODID, "universal_bulk_cell").getPath(),
                mcLoc("item/generated"),
                "layer0",
                makeId("item/universal_bulk_cell")).texture("layer1", "item/cell_led");
    }
}
