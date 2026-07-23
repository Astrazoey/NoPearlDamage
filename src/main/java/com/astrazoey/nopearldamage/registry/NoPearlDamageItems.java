package com.astrazoey.nopearldamage.registry;

import com.astrazoey.nopearldamage.Config;
import com.astrazoey.nopearldamage.CrackedEnderPearlItem;
import com.astrazoey.nopearldamage.NoPearlDamage;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.CreativeModeTabs;
import java.util.function.Function;

public class NoPearlDamageItems {

    public static final CrackedEnderPearlItem CRACKED_PEARL = register("cracked_pearl", CrackedEnderPearlItem::new, new Item.Properties());

    public static CrackedEnderPearlItem register(String name, Function<Item.Properties, CrackedEnderPearlItem> itemFactory, Item.Properties settings) {
        // Create the item key.
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(NoPearlDamage.MOD_ID, name));

        // Create the item instance.
        CrackedEnderPearlItem item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static void registerItems() {
        //Registry.register(Registries.ITEM, Identifier.of(NoPearlDamage.MOD_ID, "cracked_pearl"), CRACKED_PEARL);

    }

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries ->
                entries.insertAfter(Items.ENDER_PEARL, CRACKED_PEARL));
    }

}
