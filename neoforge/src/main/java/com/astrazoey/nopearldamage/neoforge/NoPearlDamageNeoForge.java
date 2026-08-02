package com.astrazoey.nopearldamage.neoforge;

import com.astrazoey.nopearldamage.CommonClass;
import com.astrazoey.nopearldamage.Constants;
import com.astrazoey.nopearldamage.registry.NoPearlDamageItems;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(Constants.MOD_ID)
public class NoPearlDamageNeoForge {

    public NoPearlDamageNeoForge(IEventBus modEventBus) {
        // Statically initialize in the register event, as per the project convention.
        // This mirrors how Fabric's ModInitializer#onInitialize triggers CommonClass.init().
        modEventBus.addListener(this::onRegister);

        // Creative tab registration (BuildCreativeModeTabContentsEvent is a mod bus event)
        modEventBus.addListener(this::buildCreativeTab);
    }

    private void onRegister(RegisterEvent event) {
        CommonClass.init();
    }

    private void buildCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.insertAfter(
                    new ItemStack(Items.ENDER_PEARL),
                    new ItemStack(NoPearlDamageItems.CRACKED_PEARL),
                    CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS
            );
        }
    }
}
