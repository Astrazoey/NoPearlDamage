package com.astrazoey.nopearldamage;

import com.astrazoey.nopearldamage.registry.NoPearlDamageItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.entry.LootTableEntry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import net.minecraft.util.Identifier;

public class NoPearlDamage implements ModInitializer {

	public static final Logger LOGGER = LogManager.getLogger("nopearldamage");
	public static final String MOD_ID = "nopearldamage";

	//Loot Tables
	public static Identifier ENDERMAN_LOOT = Identifier.of(MOD_ID, "cracked_pearls");
	private static final Identifier ENDERMAN_LOOT_ID = Identifier.of("minecraft", "entities/enderman");

	@Override
	public void onInitialize() {
		Config.load();
        NoPearlDamageItems.initialize();

		//Add Cracked pearls to endermen
		LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
			if (ENDERMAN_LOOT_ID.equals(key.getValue())) {
				LootPool.Builder poolBuilder = LootPool.builder()
						.with(LootTableEntry.builder(RegistryKey.of(RegistryKeys.LOOT_TABLE, ENDERMAN_LOOT)));
				tableBuilder.pool(poolBuilder);
			}
		});

	}
}
