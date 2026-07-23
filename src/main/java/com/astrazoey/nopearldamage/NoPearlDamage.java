package com.astrazoey.nopearldamage;

import com.astrazoey.nopearldamage.registry.NoPearlDamageItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.NestedLootTable;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class NoPearlDamage implements ModInitializer {

	public static final Logger LOGGER = LogManager.getLogger("nopearldamage");
	public static final String MOD_ID = "nopearldamage";

	//Loot Tables
	public static Identifier ENDERMAN_LOOT = Identifier.fromNamespaceAndPath(MOD_ID, "cracked_pearls");
	private static final Identifier ENDERMAN_LOOT_ID = Identifier.fromNamespaceAndPath("minecraft", "entities/enderman");

	@Override
	public void onInitialize() {
		Config.load();
        NoPearlDamageItems.initialize();

		//Add Cracked pearls to endermen
		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			if (ENDERMAN_LOOT_ID.equals(key.identifier())) {
				LootPool.Builder poolBuilder = LootPool.lootPool()
						.add(NestedLootTable.lootTableReference(ResourceKey.create(Registries.LOOT_TABLE, ENDERMAN_LOOT)));
				tableBuilder.withPool(poolBuilder);
			}
		});

	}
}
