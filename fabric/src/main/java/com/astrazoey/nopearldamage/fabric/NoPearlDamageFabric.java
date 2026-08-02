package com.astrazoey.nopearldamage.fabric;

import com.astrazoey.nopearldamage.CommonClass;
import com.astrazoey.nopearldamage.registry.NoPearlDamageItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

public class NoPearlDamageFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();

        // Add the cracked pearl to the creative tab, after the ender pearl
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries ->
                entries.insertAfter(Items.ENDER_PEARL, NoPearlDamageItems.CRACKED_PEARL));
    }
}
