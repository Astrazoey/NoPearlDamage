package com.astrazoey.nopearldamage.registry;

import com.astrazoey.nopearldamage.CommonClass;
import com.astrazoey.nopearldamage.Constants;
import com.astrazoey.nopearldamage.CrackedEnderPearlItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

import java.util.function.Function;

public class NoPearlDamageItems {

    public static final CrackedEnderPearlItem CRACKED_PEARL = register("cracked_pearl", CrackedEnderPearlItem::new,
            new Item.Properties().stacksTo(CommonClass.getConfig().crackedPearlStackSize));

    public static CrackedEnderPearlItem register(String name, Function<Item.Properties, CrackedEnderPearlItem> itemFactory, Item.Properties settings) {
        // Create the item key.
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));

        // Create the item instance.
        CrackedEnderPearlItem item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    /**
     * Forces static initialization of this class, registering the items.
     * Creative tab registration is loader-specific and happens in each loader module.
     */
    public static void initialize() {
    }

}
