package com.mrbysco.densetrees.data;

import com.mrbysco.densetrees.data.assets.DenseLanguageProvider;
import com.mrbysco.densetrees.data.assets.DenseModelProvider;
import com.mrbysco.densetrees.data.data.DenseBiomeModifiers;
import com.mrbysco.densetrees.data.data.DenseBlockLoot;
import com.mrbysco.densetrees.data.data.DenseBlockTagProvider;
import com.mrbysco.densetrees.data.data.DenseItemTagProvider;
import com.mrbysco.densetrees.data.data.DenseRecipeProvider;
import com.mrbysco.densetrees.world.DensePlacedFeatures;
import com.mrbysco.densetrees.world.DenseTreeFeatures;
import com.mrbysco.densetrees.world.DenseTreePlacements;
import com.mrbysco.densetrees.world.DenseVegetationFeatures;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@EventBusSubscriber
public class DenseDatagen {
	@SubscribeEvent
	static void onGatherRegistries(GatherDataRegistryEntriesEvent event) {
		event.recipe(DenseRecipeProvider::new);
		event.lootTable(new LootTableProvider.SubProviderEntry(DenseBlockLoot::new, LootContextParamSets.BLOCK));
		event.add(Registries.FEATURE, context -> {
			DenseVegetationFeatures.bootstrap(context);
			DenseTreeFeatures.bootstrap(context);
		});
		event.add(Registries.PLACED_FEATURE, context -> {
			DensePlacedFeatures.bootstrap(context);
			DenseTreePlacements.bootstrap(context);
		});
		event.add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, DenseBiomeModifiers::bootstrap);
	}

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(DenseBlockTagProvider::new);
		event.createProvider(DenseItemTagProvider::new);

		event.createProvider(DenseLanguageProvider::new);
		event.createProvider(DenseModelProvider::new);
	}
}
