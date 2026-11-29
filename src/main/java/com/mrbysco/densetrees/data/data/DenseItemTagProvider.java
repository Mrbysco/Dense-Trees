package com.mrbysco.densetrees.data.data;

import com.mrbysco.densetrees.DenseTrees;
import com.mrbysco.densetrees.registry.DenseRegistry;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class DenseItemTagProvider extends ItemTagsProvider {
	public DenseItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
		super(output, lookupProvider, DenseTrees.MOD_ID);
	}

	@Override
	public void addTags(HolderLookup.Provider lookupProvider) {
		this.tag(ItemTags.OAK_LOGS).add(DenseRegistry.DENSE_OAK_LOG_ITEM.key());
		this.tag(ItemTags.SPRUCE_LOGS).add(DenseRegistry.DENSE_SPRUCE_LOG_ITEM.key());
		this.tag(ItemTags.BIRCH_LOGS).add(DenseRegistry.DENSE_BIRCH_LOG_ITEM.key());
		this.tag(ItemTags.JUNGLE_LOGS).add(DenseRegistry.DENSE_JUNGLE_LOG_ITEM.key());
		this.tag(ItemTags.ACACIA_LOGS).add(DenseRegistry.DENSE_ACACIA_LOG_ITEM.key());
		this.tag(ItemTags.DARK_OAK_LOGS).add(DenseRegistry.DENSE_DARK_OAK_LOG_ITEM.key());
		this.tag(ItemTags.MANGROVE_LOGS).add(DenseRegistry.DENSE_MANGROVE_LOG_ITEM.key());
		this.tag(ItemTags.CHERRY_LOGS).add(DenseRegistry.DENSE_CHERRY_LOG_ITEM.key());
		this.tag(ItemTags.PALE_OAK_LOGS).add(DenseRegistry.DENSE_PALE_OAK_LOG_ITEM.key());
		this.tag(ItemTags.CRIMSON_STEMS).add(DenseRegistry.DENSE_CRIMSON_STEM_ITEM.key());
		this.tag(ItemTags.WARPED_STEMS).add(DenseRegistry.DENSE_WARPED_STEM_ITEM.key());
		this.tag(ItemTags.NON_FLAMMABLE_WOOD).add(DenseRegistry.DENSE_CRIMSON_STEM_ITEM.key(), DenseRegistry.DENSE_WARPED_STEM_ITEM.key());
	}
}
