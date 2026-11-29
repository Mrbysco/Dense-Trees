package com.mrbysco.densetrees.world;

import com.mrbysco.densetrees.DenseTrees;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.RandomSelectorFeature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;

public class DenseVegetationFeatures {
	public static final ResourceKey<Feature> DENSE_DARK_FOREST_VEGETATION = createFeatureKey("dense_dark_forest_vegetation");
	public static final ResourceKey<Feature> DENSE_TREES_FLOWER_FOREST = createFeatureKey("dense_trees_flower_forest");
	public static final ResourceKey<Feature> DENSE_MEADOW_TREES = createFeatureKey("dense_meadow_trees");
	public static final ResourceKey<Feature> DENSE_TREES_TAIGA = createFeatureKey("dense_trees_taiga");
	public static final ResourceKey<Feature> DENSE_TREES_GROVE = createFeatureKey("dense_trees_grove");
	public static final ResourceKey<Feature> DENSE_TREES_SAVANNA = createFeatureKey("dense_trees_savanna");
	public static final ResourceKey<Feature> DENSE_BIRCH_TALL = createFeatureKey("dense_birch_tall");
	public static final ResourceKey<Feature> DENSE_TREES_WINDSWEPT_HILLS = createFeatureKey("dense_trees_windswept_hills");
	public static final ResourceKey<Feature> DENSE_TREES_WATER = createFeatureKey("dense_trees_water");
	public static final ResourceKey<Feature> DENSE_TREES_BIRCH_AND_OAK_LEAF_LITTER = createFeatureKey("dense_trees_birch_and_oak_leaf_litter");
	public static final ResourceKey<Feature> DENSE_TREES_PLAINS = createFeatureKey("dense_trees_plains");
	public static final ResourceKey<Feature> DENSE_TREES_SPARSE_JUNGLE = createFeatureKey("dense_trees_sparse_jungle");
	public static final ResourceKey<Feature> DENSE_TREES_OLD_GROWTH_SPRUCE_TAIGA = createFeatureKey("dense_trees_old_growth_spruce_taiga");
	public static final ResourceKey<Feature> DENSE_TREES_OLD_GROWTH_PINE_TAIGA = createFeatureKey("dense_trees_old_growth_pine_taiga");
	public static final ResourceKey<Feature> DENSE_TREES_JUNGLE = createFeatureKey("dense_trees_jungle");
	public static final ResourceKey<Feature> DENSE_MANGROVE_VEGETATION = createFeatureKey("dense_mangrove_vegetation");
	public static final ResourceKey<Feature> DENSE_PALE_GARDEN_VEGETATION = createFeatureKey("dense_pale_garden_vegetation");

	public static ResourceKey<Feature> createFeatureKey(String key) {
		return ResourceKey.create(Registries.FEATURE, DenseTrees.modLoc(key));
	}

	public static void bootstrap(BootstrapContext<Feature> context) {
		HolderGetter<Feature> featureGetter = context.lookup(Registries.FEATURE);
		HolderGetter<PlacedFeature> placedGetter = context.lookup(Registries.PLACED_FEATURE);

		context.register(DENSE_DARK_FOREST_VEGETATION, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(featureGetter.getOrThrow(TreeFeatures.HUGE_BROWN_MUSHROOM)), 0.025F), new WeightedPlacedFeature(PlacementUtils.inlinePlaced(featureGetter.getOrThrow(TreeFeatures.HUGE_RED_MUSHROOM)), 0.05F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_DARK_OAK_CHECKED), 0.6666667F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_BIRCH_CHECKED), 0.2F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_FANCY_OAK_CHECKED), 0.1F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_OAK_CHECKED)));
		context.register(DENSE_TREES_FLOWER_FOREST, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_BIRCH_BEES_002), 0.2F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_FANCY_OAK_BEES_002), 0.1F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_OAK_BEES_002)));
		context.register(DENSE_MEADOW_TREES, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_FANCY_OAK_BEES), 0.5F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_SUPER_BIRCH_BEES)));
		context.register(DENSE_TREES_TAIGA, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_PINE_CHECKED), 0.33333334F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_SPRUCE_CHECKED)));
		context.register(DENSE_TREES_GROVE, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_PINE_ON_SNOW), 0.33333334F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_SPRUCE_ON_SNOW)));
		context.register(DENSE_TREES_SAVANNA, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_ACACIA_CHECKED), 0.8F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_OAK_CHECKED)));
		context.register(DENSE_BIRCH_TALL, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_SUPER_BIRCH_BEES_0002), 0.5F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_BIRCH_BEES_0002_PLACED)));
		context.register(DENSE_TREES_WINDSWEPT_HILLS, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_SPRUCE_CHECKED), 0.666F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_FANCY_OAK_CHECKED), 0.1F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_OAK_CHECKED)));
		context.register(DENSE_TREES_WATER, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_FANCY_OAK_CHECKED), 0.1F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_OAK_CHECKED)));
		context.register(DENSE_TREES_BIRCH_AND_OAK_LEAF_LITTER, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_FALLEN_BIRCH_TREE), 0.0025F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_BIRCH_BEES_0002_LEAF_LITTER), 0.2F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_FANCY_OAK_BEES_0002_LEAF_LITTER), 0.1F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_FALLEN_OAK_TREE), 0.0125F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_OAK_BEES_0002_LEAF_LITTER)));
		context.register(DENSE_TREES_PLAINS, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(PlacementUtils.inlinePlaced(featureGetter.getOrThrow(DenseTreeFeatures.DENSE_FANCY_OAK_BEES_005)), 0.33333334F)), PlacementUtils.inlinePlaced(featureGetter.getOrThrow(DenseTreeFeatures.DENSE_OAK_BEES_005))));
		context.register(DENSE_TREES_SPARSE_JUNGLE, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_FANCY_OAK_CHECKED), 0.1F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_JUNGLE_BUSH), 0.5F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_JUNGLE_TREE_CHECKED)));
		context.register(DENSE_TREES_OLD_GROWTH_SPRUCE_TAIGA, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_MEGA_SPRUCE_CHECKED), 0.33333334F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_PINE_CHECKED), 0.33333334F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_SPRUCE_CHECKED)));
		context.register(DENSE_TREES_OLD_GROWTH_PINE_TAIGA, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_MEGA_SPRUCE_CHECKED), 0.025641026F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_MEGA_PINE_CHECKED), 0.30769232F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_PINE_CHECKED), 0.33333334F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_SPRUCE_CHECKED)));
		context.register(DENSE_TREES_JUNGLE, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_FANCY_OAK_CHECKED), 0.1F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_JUNGLE_BUSH), 0.5F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_MEGA_JUNGLE_TREE_CHECKED), 0.33333334F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_JUNGLE_TREE_CHECKED)));
		context.register(DENSE_MANGROVE_VEGETATION, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_TALL_MANGROVE_CHECKED), 0.85F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_MANGROVE_CHECKED)));
		context.register(DENSE_PALE_GARDEN_VEGETATION, new RandomSelectorFeature(List.of(new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_PALE_OAK_CREAKING_CHECKED), 0.1F), new WeightedPlacedFeature(placedGetter.getOrThrow(DenseTreePlacements.DENSE_PALE_OAK_CHECKED), 0.9F)), placedGetter.getOrThrow(DenseTreePlacements.DENSE_PALE_OAK_CHECKED)));

	}
}
