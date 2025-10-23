package com.astrazoey.nopearldamage.registry;

import com.astrazoey.nopearldamage.Config;
import com.astrazoey.nopearldamage.CrackedEnderPearlItem;
import com.astrazoey.nopearldamage.NoPearlDamage;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.registry.Registry;

import java.util.function.Function;

public class NoPearlDamageItems implements ModInitializer {

    public static final CrackedEnderPearlItem CRACKED_PEARL = register("cracked_pearl", CrackedEnderPearlItem::new, new Item.Settings());

    public static CrackedEnderPearlItem register(String name, Function<CrackedEnderPearlItem.Settings, CrackedEnderPearlItem> itemFactory, Item.Settings settings) {
        // Create the item key.
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(NoPearlDamage.MOD_ID, name));

        // Create the item instance.
        CrackedEnderPearlItem item = itemFactory.apply(settings.registryKey(itemKey));

        // Register the item.
        Registry.register(Registries.ITEM, itemKey, item);

        return item;
    }

    // public static final CrackedEnderPearlItem CRACKED_PEARL = new CrackedEnderPearlItem(new Item.Settings().maxCount(Config.crackedPearlStackSize));
    private static void addItemsToMiscTabItemGroup(FabricItemGroupEntries entries) {
        entries.add(CRACKED_PEARL);
    }

    public static void registerItems() {
        //Registry.register(Registries.ITEM, Identifier.of(NoPearlDamage.MOD_ID, "cracked_pearl"), CRACKED_PEARL);

    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(NoPearlDamageItems::addItemsToMiscTabItemGroup);
    }

    @Override
    public void onInitialize() {
        NoPearlDamageItems.initialize();
    }

}
