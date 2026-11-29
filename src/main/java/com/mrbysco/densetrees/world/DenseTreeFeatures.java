package com.mrbysco.densetrees.world;

import com.google.common.collect.ImmutableList;
import com.mrbysco.densetrees.DenseTrees;
import com.mrbysco.densetrees.registry.DenseRegistry;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BlockStateProviders;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.data.worldgen.features.VegetationFeatures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.WeightedList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.util.valueproviders.WeightedListInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.FallenTreeFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.HugeFungusFeature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.ThreeLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.AcaciaFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BushFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.CherryFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.DarkOakFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FancyFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.MegaJungleFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.MegaPineFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.PineFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.RandomSpreadFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.SpruceFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.rootplacers.AboveRootPlacement;
import net.minecraft.world.level.levelgen.feature.rootplacers.MangroveRootPlacement;
import net.minecraft.world.level.levelgen.feature.rootplacers.MangroveRootPlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.feature.treedecorators.AlterGroundDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.AttachedToLeavesDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.BeehiveDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.CocoaDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.CreakingHeartDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.LeaveVineDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.PaleMossDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.PlaceOnGroundDecorator;
import net.minecraft.world.level.levelgen.feature.treedecorators.TrunkVineDecorator;
import net.minecraft.world.level.levelgen.feature.trunkplacers.BendingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.CherryTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.DarkOakTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.FancyTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.ForkingTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.GiantTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.MegaJungleTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.UpwardsBranchingTrunkPlacer;

import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;

public class DenseTreeFeatures {
	private static final BeehiveDecorator BEEHIVE_0002 = new BeehiveDecorator(0.002F);
	private static final BeehiveDecorator BEEHIVE_001 = new BeehiveDecorator(0.01F);
	private static final BeehiveDecorator BEEHIVE_002 = new BeehiveDecorator(0.02F);
	private static final BeehiveDecorator BEEHIVE_005 = new BeehiveDecorator(0.05F);
	private static final BeehiveDecorator BEEHIVE = new BeehiveDecorator(1.0F);

	public static final ResourceKey<Feature> DENSE_OAK = createFeatureKey("dense_oak");
	public static final ResourceKey<Feature> DENSE_DARK_OAK = createFeatureKey("dense_dark_oak");
	public static final ResourceKey<Feature> DENSE_BIRCH = createFeatureKey("dense_birch");
	public static final ResourceKey<Feature> DENSE_ACACIA = createFeatureKey("dense_acacia");
	public static final ResourceKey<Feature> DENSE_SPRUCE = createFeatureKey("dense_spruce");
	public static final ResourceKey<Feature> DENSE_PINE = createFeatureKey("dense_pine");
	public static final ResourceKey<Feature> DENSE_JUNGLE_TREE = createFeatureKey("dense_jungle_tree");
	public static final ResourceKey<Feature> DENSE_FANCY_OAK = createFeatureKey("dense_fancy_oak");
	public static final ResourceKey<Feature> DENSE_JUNGLE_TREE_NO_VINE = createFeatureKey("dense_jungle_tree_no_vine");
	public static final ResourceKey<Feature> DENSE_MEGA_JUNGLE_TREE = createFeatureKey("dense_mega_jungle_tree");
	public static final ResourceKey<Feature> DENSE_MEGA_SPRUCE = createFeatureKey("dense_mega_spruce");
	public static final ResourceKey<Feature> DENSE_MEGA_PINE = createFeatureKey("dense_mega_pine");
	public static final ResourceKey<Feature> DENSE_SUPER_BIRCH_BEES_0002 = createFeatureKey("dense_super_birch_bees_0002");
	public static final ResourceKey<Feature> DENSE_SUPER_BIRCH_BEES = createFeatureKey("dense_super_birch_bees");
	public static final ResourceKey<Feature> DENSE_SWAMP_OAK = createFeatureKey("dense_swamp_oak");
	public static final ResourceKey<Feature> DENSE_JUNGLE_BUSH = createFeatureKey("dense_jungle_bush");
	public static final ResourceKey<Feature> DENSE_AZALEA_TREE = createFeatureKey("dense_azalea_tree");
	public static final ResourceKey<Feature> DENSE_MANGROVE = createFeatureKey("dense_mangrove");
	public static final ResourceKey<Feature> DENSE_TALL_MANGROVE = createFeatureKey("dense_tall_mangrove");
	public static final ResourceKey<Feature> DENSE_OAK_BEES_0002_LEAF_LITTER = createFeatureKey("dense_oak_bees_0002");
	public static final ResourceKey<Feature> DENSE_OAK_BEES_002 = createFeatureKey("dense_oak_bees_002");
	public static final ResourceKey<Feature> DENSE_OAK_BEES_005 = createFeatureKey("dense_oak_bees_005");
	public static final ResourceKey<Feature> DENSE_BIRCH_BEES_0002 = createFeatureKey("dense_birch_bees_0002");
	public static final ResourceKey<Feature> DENSE_BIRCH_BEES_002 = createFeatureKey("dense_birch_bees_002");
	public static final ResourceKey<Feature> DENSE_BIRCH_BEES_005 = createFeatureKey("dense_birch_bees_005");
	public static final ResourceKey<Feature> DENSE_FANCY_OAK_BEES_0002_LEAF_LITTER = createFeatureKey("dense_fancy_oak_bees_0002");
	public static final ResourceKey<Feature> DENSE_FANCY_OAK_BEES_002 = createFeatureKey("dense_fancy_oak_bees_002");
	public static final ResourceKey<Feature> DENSE_FANCY_OAK_BEES_005 = createFeatureKey("dense_fancy_oak_bees_005");
	public static final ResourceKey<Feature> DENSE_FANCY_OAK_BEES = createFeatureKey("dense_fancy_oak_bees");
	public static final ResourceKey<Feature> DENSE_CHERRY = createFeatureKey("dense_cherry");
	public static final ResourceKey<Feature> DENSE_CHERRY_BEES_005 = createFeatureKey("dense_cherry_bees_005");
	public static final ResourceKey<Feature> DENSE_PALE_OAK = createFeatureKey("dense_pale_oak");
	public static final ResourceKey<Feature> DENSE_PALE_OAK_BONEMEAL = createFeatureKey("dense_pale_oak_bonemeal");
	public static final ResourceKey<Feature> DENSE_PALE_OAK_CREAKING = createFeatureKey("dense_pale_oak_creaking");
	public static final ResourceKey<Feature> DENSE_OAK_LEAF_LITTER = createFeatureKey("dense_oak_leaf_litter");
	public static final ResourceKey<Feature> DENSE_DARK_OAK_LEAF_LITTER = createFeatureKey("dense_dark_oak_leaf_litter");
	public static final ResourceKey<Feature> DENSE_BIRCH_LEAF_LITTER = createFeatureKey("dense_birch_leaf_litter");
	public static final ResourceKey<Feature> DENSE_FANCY_OAK_LEAF_LITTER = createFeatureKey("dense_fancy_oak_leaf_litter");
	public static final ResourceKey<Feature> DENSE_FALLEN_OAK_TREE = createFeatureKey("dense_fallen_oak_tree");
	public static final ResourceKey<Feature> DENSE_FALLEN_JUNGLE_TREE = createFeatureKey("dense_fallen_jungle_tree");
	public static final ResourceKey<Feature> DENSE_FALLEN_SPRUCE_TREE = createFeatureKey("dense_fallen_spruce_tree");
	public static final ResourceKey<Feature> DENSE_FALLEN_BIRCH_TREE = createFeatureKey("dense_fallen_birch_tree");
	public static final ResourceKey<Feature> DENSE_FALLEN_SUPER_BIRCH_TREE = createFeatureKey("dense_fallen_super_birch_tree");

	public static final ResourceKey<Feature> DENSE_CRIMSON_FUNGUS = createFeatureKey("dense_crimson_fungus");
	public static final ResourceKey<Feature> DENSE_CRIMSON_FUNGUS_PLANTED = createFeatureKey("dense_crimson_fungus_planted");
	public static final ResourceKey<Feature> DENSE_WARPED_FUNGUS = createFeatureKey("dense_warped_fungus");
	public static final ResourceKey<Feature> DENSE_WARPED_FUNGUS_PLANTED = createFeatureKey("dense_warped_fungus_planted");

	public static ResourceKey<Feature> createFeatureKey(String key) {
		return ResourceKey.create(Registries.FEATURE, DenseTrees.modLoc(key));
	}

	public static void bootstrap(BootstrapContext<Feature> context) {
		HolderGetter<Block> blocks = context.lookup(Registries.BLOCK);
		HolderGetter<BlockStateProvider> blockStateProviders = context.lookup(Registries.BLOCK_STATE_PROVIDER);
		PlaceOnGroundDecorator sparseLeafLitter = new PlaceOnGroundDecorator(
				96, 4, 2, Holder.direct(new WeightedStateProvider(VegetationFeatures.leafLitterPatchBuilder(1, 3)))
		);
		PlaceOnGroundDecorator thickLeafLitter = new PlaceOnGroundDecorator(
				150, 2, 2, Holder.direct(new WeightedStateProvider(VegetationFeatures.leafLitterPatchBuilder(1, 4)))
		);

		Holder<BlockStateProvider> belowTrunkProvider = blockStateProviders.getOrThrow(BlockStateProviders.SOIL_BENEATH_TREE);
		context.register(DENSE_OAK, createOak(belowTrunkProvider).build());
		context.register(DENSE_DARK_OAK, (new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_DARK_OAK_LOG.get()), new DarkOakTrunkPlacer(6, 2, 1), BlockStateProvider.of(Blocks.DARK_OAK_LEAVES), new DarkOakFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0)), new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty()), belowTrunkProvider)).ignoreVines().build());
		context.register(DENSE_BIRCH, createBirch(belowTrunkProvider).build());
		context.register(DENSE_ACACIA, (new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_ACACIA_LOG.get()), new ForkingTrunkPlacer(5, 2, 2), BlockStateProvider.of(Blocks.ACACIA_LEAVES), new AcaciaFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)), new TwoLayersFeatureSize(1, 0, 2), belowTrunkProvider)).ignoreVines().build());
		context.register(DENSE_SPRUCE, (new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_SPRUCE_LOG.get()), new StraightTrunkPlacer(5, 2, 1), BlockStateProvider.of(Blocks.SPRUCE_LEAVES), new SpruceFoliagePlacer(UniformInt.of(2, 3), UniformInt.of(0, 2), UniformInt.of(1, 2)), new TwoLayersFeatureSize(2, 0, 2), belowTrunkProvider)).ignoreVines().build());
		context.register(DENSE_PINE, (new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_SPRUCE_LOG.get()), new StraightTrunkPlacer(6, 4, 0), BlockStateProvider.of(Blocks.SPRUCE_LEAVES), new PineFoliagePlacer(ConstantInt.of(1), ConstantInt.of(1), UniformInt.of(3, 4)), new TwoLayersFeatureSize(2, 0, 2), belowTrunkProvider)).ignoreVines().build());
		context.register(DENSE_JUNGLE_TREE, createJungleTree(belowTrunkProvider).decorators(ImmutableList.of(new CocoaDecorator(0.2F), TrunkVineDecorator.INSTANCE, new LeaveVineDecorator(0.25F))).ignoreVines().build());
		context.register(DENSE_FANCY_OAK, createFancyOak(belowTrunkProvider).build());
		context.register(DENSE_JUNGLE_TREE_NO_VINE, createJungleTree(belowTrunkProvider).ignoreVines().build());
		context.register(DENSE_MEGA_JUNGLE_TREE, (new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_JUNGLE_LOG.get()), new MegaJungleTrunkPlacer(10, 2, 19), BlockStateProvider.of(Blocks.JUNGLE_LEAVES), new MegaJungleFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 2), new TwoLayersFeatureSize(1, 1, 2), belowTrunkProvider)).decorators(ImmutableList.of(TrunkVineDecorator.INSTANCE, new LeaveVineDecorator(0.25F))).build());
		Holder<BlockStateProvider> podzol = blockStateProviders.getOrThrow(BlockStateProviders.PODZOL_BENEATH_TREE);
		context.register(DENSE_MEGA_SPRUCE, new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_SPRUCE_LOG.get()), new GiantTrunkPlacer(13, 2, 14), BlockStateProvider.of(Blocks.SPRUCE_LEAVES), new MegaPineFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0), UniformInt.of(13, 17)), new TwoLayersFeatureSize(1, 1, 2), belowTrunkProvider).decorators(List.of(new AlterGroundDecorator(podzol))).build());
		context.register(DENSE_MEGA_PINE, new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_SPRUCE_LOG.get()), new GiantTrunkPlacer(13, 2, 14), BlockStateProvider.of(Blocks.SPRUCE_LEAVES), new MegaPineFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0), UniformInt.of(3, 7)), new TwoLayersFeatureSize(1, 1, 2), belowTrunkProvider).decorators(List.of(new AlterGroundDecorator(podzol))).build());
		context.register(DENSE_SUPER_BIRCH_BEES_0002, createSuperBirch(belowTrunkProvider).decorators(ImmutableList.of(BEEHIVE_0002)).build());
		context.register(DENSE_SUPER_BIRCH_BEES, createSuperBirch(belowTrunkProvider).decorators(ImmutableList.of(BEEHIVE)).build());
		context.register(DENSE_SWAMP_OAK, createStraightBlobTree(DenseRegistry.DENSE_OAK_LOG.get(), Blocks.OAK_LEAVES, 5, 3, 0, 3, belowTrunkProvider).decorators(ImmutableList.of(new LeaveVineDecorator(0.25F))).build());
		context.register(DENSE_JUNGLE_BUSH, (new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_JUNGLE_LOG.get()), new StraightTrunkPlacer(1, 0, 0), BlockStateProvider.of(Blocks.OAK_LEAVES), new BushFoliagePlacer(ConstantInt.of(2), ConstantInt.of(1), 2), new TwoLayersFeatureSize(0, 0, 0), belowTrunkProvider)).build());
		context.register(DENSE_AZALEA_TREE, new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_OAK_LOG.get()), new BendingTrunkPlacer(4, 2, 0, 3, UniformInt.of(1, 2)), new WeightedStateProvider(WeightedList.<BlockState>builder().add(Blocks.AZALEA_LEAVES.defaultBlockState(), 3).add(Blocks.FLOWERING_AZALEA_LEAVES.defaultBlockState(), 1)), new RandomSpreadFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), ConstantInt.of(2), 50), new TwoLayersFeatureSize(1, 0, 1), belowTrunkProvider).belowTrunkProvider(BlockStateProvider.holderOf(Blocks.ROOTED_DIRT)).build());

		context.register(
				DENSE_MANGROVE,
				new TreeFeature.Builder(
						BlockStateProvider.of(DenseRegistry.DENSE_MANGROVE_LOG.get()),
						new UpwardsBranchingTrunkPlacer(
								2, 1, 4, UniformInt.of(1, 4), 0.5F, UniformInt.of(0, 1), blocks.getOrThrow(BlockTags.MANGROVE_LOGS_CAN_GROW_THROUGH)
						),
						BlockStateProvider.of(Blocks.MANGROVE_LEAVES),
						new RandomSpreadFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), ConstantInt.of(2), 70),
						Optional.of(
								new MangroveRootPlacer(
										UniformInt.of(1, 3),
										BlockStateProvider.holderOf(Blocks.MANGROVE_ROOTS),
										Optional.of(new AboveRootPlacement(BlockStateProvider.holderOf(Blocks.MOSS_CARPET), 0.5F)),
										new MangroveRootPlacement(
												blocks.getOrThrow(BlockTags.MANGROVE_ROOTS_CAN_GROW_THROUGH),
												HolderSet.direct(Block::builtInRegistryHolder, Blocks.MUD, Blocks.MUDDY_MANGROVE_ROOTS),
												BlockStateProvider.holderOf(Blocks.MUDDY_MANGROVE_ROOTS),
												8,
												15,
												0.2F
										)
								)
						),
						new TwoLayersFeatureSize(2, 0, 2),
						belowTrunkProvider
				)
						.decorators(
								List.of(
										new LeaveVineDecorator(0.125F),
										new AttachedToLeavesDecorator(
												0.14F, 1, 0, blockStateProviders.getOrThrow(BlockStateProviders.MANGROVE_PROPAGULE), 2, List.of(Direction.DOWN)
										),
										BEEHIVE_001
								)
						)
						.ignoreVines()
						.build()
		);
		context.register(
				DENSE_TALL_MANGROVE,
				new TreeFeature.Builder(
						BlockStateProvider.of(DenseRegistry.DENSE_MANGROVE_LOG.get()),
						new UpwardsBranchingTrunkPlacer(
								4, 1, 9, UniformInt.of(1, 6), 0.5F, UniformInt.of(0, 1), blocks.getOrThrow(BlockTags.MANGROVE_LOGS_CAN_GROW_THROUGH)
						),
						BlockStateProvider.of(Blocks.MANGROVE_LEAVES),
						new RandomSpreadFoliagePlacer(ConstantInt.of(3), ConstantInt.of(0), ConstantInt.of(2), 70),
						Optional.of(
								new MangroveRootPlacer(
										UniformInt.of(3, 7),
										BlockStateProvider.holderOf(Blocks.MANGROVE_ROOTS),
										Optional.of(new AboveRootPlacement(BlockStateProvider.holderOf(Blocks.MOSS_CARPET), 0.5F)),
										new MangroveRootPlacement(
												blocks.getOrThrow(BlockTags.MANGROVE_ROOTS_CAN_GROW_THROUGH),
												HolderSet.direct(Block::builtInRegistryHolder, Blocks.MUD, Blocks.MUDDY_MANGROVE_ROOTS),
												BlockStateProvider.holderOf(Blocks.MUDDY_MANGROVE_ROOTS),
												8,
												15,
												0.2F
										)
								)
						),
						new TwoLayersFeatureSize(3, 0, 2),
						belowTrunkProvider
				)
						.decorators(
								List.of(
										new LeaveVineDecorator(0.125F),
										new AttachedToLeavesDecorator(
												0.14F, 1, 0, blockStateProviders.getOrThrow(BlockStateProviders.MANGROVE_PROPAGULE), 2, List.of(Direction.DOWN)
										),
										BEEHIVE_001
								)
						)
						.ignoreVines()
						.build()
		);
		context.register(DENSE_OAK_BEES_0002_LEAF_LITTER, createOak(belowTrunkProvider).decorators(List.of(BEEHIVE_0002, sparseLeafLitter, thickLeafLitter)).build());
		context.register(DENSE_OAK_BEES_002, createOak(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(DENSE_OAK_BEES_005, createOak(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());
		context.register(DENSE_BIRCH_BEES_0002, createBirch(belowTrunkProvider).decorators(List.of(BEEHIVE_0002)).build());
		context.register(DENSE_BIRCH_BEES_002, createBirch(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(DENSE_BIRCH_BEES_005, createBirch(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());
		context.register(DENSE_FANCY_OAK_BEES_0002_LEAF_LITTER, createFancyOak(belowTrunkProvider).decorators(List.of(BEEHIVE_0002, sparseLeafLitter, thickLeafLitter)).build());
		context.register(DENSE_FANCY_OAK_BEES_002, createFancyOak(belowTrunkProvider).decorators(List.of(BEEHIVE_002)).build());
		context.register(DENSE_FANCY_OAK_BEES_005, createFancyOak(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());
		context.register(DENSE_FANCY_OAK_BEES, createFancyOak(belowTrunkProvider).decorators(List.of(BEEHIVE)).build());
		context.register(DENSE_CHERRY, cherry(belowTrunkProvider).build());
		context.register(DENSE_CHERRY_BEES_005, cherry(belowTrunkProvider).decorators(List.of(BEEHIVE_005)).build());
		context.register(DENSE_PALE_OAK, (new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_PALE_OAK_LOG.get()), new DarkOakTrunkPlacer(6, 2, 1), BlockStateProvider.of(Blocks.PALE_OAK_LEAVES), new DarkOakFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0)), new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty()), belowTrunkProvider)).decorators(ImmutableList.of(new PaleMossDecorator(0.15F, 0.4F, 0.8F))).ignoreVines().build());
		context.register(DENSE_PALE_OAK_BONEMEAL, (new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_PALE_OAK_LOG.get()), new DarkOakTrunkPlacer(6, 2, 1), BlockStateProvider.of(Blocks.PALE_OAK_LEAVES), new DarkOakFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0)), new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty()), belowTrunkProvider)).ignoreVines().build());
		context.register(DENSE_PALE_OAK_CREAKING, (new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_PALE_OAK_LOG.get()), new DarkOakTrunkPlacer(6, 2, 1), BlockStateProvider.of(Blocks.PALE_OAK_LEAVES), new DarkOakFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0)), new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty()), belowTrunkProvider)).decorators(ImmutableList.of(new PaleMossDecorator(0.15F, 0.4F, 0.8F), new CreakingHeartDecorator(1.0F))).ignoreVines().build());
		context.register(DENSE_OAK_LEAF_LITTER, createOak(belowTrunkProvider).decorators(ImmutableList.of(sparseLeafLitter, thickLeafLitter)).build());
		context.register(DENSE_DARK_OAK_LEAF_LITTER, createDarkOak(belowTrunkProvider).ignoreVines().decorators(ImmutableList.of(sparseLeafLitter, thickLeafLitter)).build());
		context.register(DENSE_BIRCH_LEAF_LITTER, createBirch(belowTrunkProvider).decorators(ImmutableList.of(sparseLeafLitter, thickLeafLitter)).build());
		context.register(DENSE_FANCY_OAK_LEAF_LITTER, createFancyOak(belowTrunkProvider).decorators(List.of(sparseLeafLitter, thickLeafLitter)).build());
		context.register(DENSE_FALLEN_OAK_TREE, createFallenDenseOak(belowTrunkProvider).build());
		context.register(DENSE_FALLEN_BIRCH_TREE, createFallenDenseBirch(8).build());
		context.register(DENSE_FALLEN_SUPER_BIRCH_TREE, createFallenDenseBirch(15).build());
		context.register(DENSE_FALLEN_JUNGLE_TREE, createFallenDenseJungle(belowTrunkProvider).build());
		context.register(DENSE_FALLEN_SPRUCE_TREE, createFallenDenseSpruce(belowTrunkProvider).build());


		BlockPredicate blockpredicate = BlockPredicate.matchesBlocks(Blocks.OAK_SAPLING, Blocks.SPRUCE_SAPLING, Blocks.BIRCH_SAPLING, Blocks.JUNGLE_SAPLING, Blocks.ACACIA_SAPLING, Blocks.CHERRY_SAPLING, Blocks.DARK_OAK_SAPLING, Blocks.MANGROVE_PROPAGULE, Blocks.DANDELION, Blocks.TORCHFLOWER, Blocks.POPPY, Blocks.BLUE_ORCHID, Blocks.ALLIUM, Blocks.AZURE_BLUET, Blocks.RED_TULIP, Blocks.ORANGE_TULIP, Blocks.WHITE_TULIP, Blocks.PINK_TULIP, Blocks.OXEYE_DAISY, Blocks.CORNFLOWER, Blocks.WITHER_ROSE, Blocks.LILY_OF_THE_VALLEY, Blocks.BROWN_MUSHROOM, Blocks.RED_MUSHROOM, Blocks.WHEAT, Blocks.SUGAR_CANE, Blocks.ATTACHED_PUMPKIN_STEM, Blocks.ATTACHED_MELON_STEM, Blocks.PUMPKIN_STEM, Blocks.MELON_STEM, Blocks.LILY_PAD, Blocks.NETHER_WART, Blocks.COCOA, Blocks.CARROTS, Blocks.POTATOES, Blocks.CHORUS_PLANT, Blocks.CHORUS_FLOWER, Blocks.TORCHFLOWER_CROP, Blocks.PITCHER_CROP, Blocks.BEETROOTS, Blocks.SWEET_BERRY_BUSH, Blocks.WARPED_FUNGUS, Blocks.CRIMSON_FUNGUS, Blocks.WEEPING_VINES, Blocks.WEEPING_VINES_PLANT, Blocks.TWISTING_VINES, Blocks.TWISTING_VINES_PLANT, Blocks.CAVE_VINES, Blocks.CAVE_VINES_PLANT, Blocks.SPORE_BLOSSOM, Blocks.AZALEA, Blocks.FLOWERING_AZALEA, Blocks.MOSS_CARPET, Blocks.PINK_PETALS, Blocks.BIG_DRIPLEAF, Blocks.BIG_DRIPLEAF_STEM, Blocks.SMALL_DRIPLEAF);
		context.register(DENSE_CRIMSON_FUNGUS, new HugeFungusFeature(Blocks.CRIMSON_NYLIUM.defaultBlockState(), DenseRegistry.DENSE_CRIMSON_STEM.get().defaultBlockState(), Blocks.NETHER_WART_BLOCK.defaultBlockState(), Blocks.SHROOMLIGHT.defaultBlockState(), blockpredicate, false));
		context.register(DENSE_CRIMSON_FUNGUS_PLANTED, new HugeFungusFeature(Blocks.CRIMSON_NYLIUM.defaultBlockState(), DenseRegistry.DENSE_CRIMSON_STEM.get().defaultBlockState(), Blocks.NETHER_WART_BLOCK.defaultBlockState(), Blocks.SHROOMLIGHT.defaultBlockState(), blockpredicate, true));
		context.register(DENSE_WARPED_FUNGUS, new HugeFungusFeature(Blocks.WARPED_NYLIUM.defaultBlockState(), DenseRegistry.DENSE_WARPED_STEM.get().defaultBlockState(), Blocks.WARPED_WART_BLOCK.defaultBlockState(), Blocks.SHROOMLIGHT.defaultBlockState(), blockpredicate, false));
		context.register(DENSE_WARPED_FUNGUS_PLANTED, new HugeFungusFeature(Blocks.WARPED_NYLIUM.defaultBlockState(), DenseRegistry.DENSE_WARPED_STEM.get().defaultBlockState(), Blocks.WARPED_WART_BLOCK.defaultBlockState(), Blocks.SHROOMLIGHT.defaultBlockState(), blockpredicate, true));
	}

	private static TreeFeature.Builder createStraightBlobTree(
			Block log, Block oakLeaves, int baseHeight, int heightRandA, int heightRandB, int blobRadius, Holder<BlockStateProvider> belowTrunkProvider
	) {
		return new TreeFeature.Builder(
				BlockStateProvider.of(log),
				new StraightTrunkPlacer(baseHeight, heightRandA, heightRandB),
				BlockStateProvider.of(oakLeaves),
				new BlobFoliagePlacer(ConstantInt.of(blobRadius), ConstantInt.of(0), 3),
				new TwoLayersFeatureSize(1, 0, 1),
				belowTrunkProvider
		);
	}

	private static TreeFeature.Builder createOak(Holder<BlockStateProvider> belowTrunkProvider) {
		return createStraightBlobTree(DenseRegistry.DENSE_OAK_LOG.get(), Blocks.OAK_LEAVES, 4, 2, 0, 2, belowTrunkProvider).ignoreVines();
	}


	private static TreeFeature.Builder createDarkOak(Holder<BlockStateProvider> belowTrunkProvider) {
		return new TreeFeature.Builder(
				BlockStateProvider.of(DenseRegistry.DENSE_DARK_OAK_LOG.get()),
				new DarkOakTrunkPlacer(6, 2, 1),
				BlockStateProvider.of(Blocks.DARK_OAK_LEAVES),
				new DarkOakFoliagePlacer(ConstantInt.of(0), ConstantInt.of(0)),
				new ThreeLayersFeatureSize(1, 1, 0, 1, 2, OptionalInt.empty()),
				belowTrunkProvider
		);
	}

	private static TreeFeature.Builder createBirch(Holder<BlockStateProvider> belowTrunkProvider) {
		return createStraightBlobTree(DenseRegistry.DENSE_BIRCH_LOG.get(), Blocks.BIRCH_LEAVES, 5, 2, 0, 2, belowTrunkProvider).ignoreVines();
	}

	private static TreeFeature.Builder createSuperBirch(Holder<BlockStateProvider> belowTrunkProvider) {
		return createStraightBlobTree(DenseRegistry.DENSE_BIRCH_LOG.get(), Blocks.BIRCH_LEAVES, 5, 2, 6, 2, belowTrunkProvider).ignoreVines();
	}

	private static TreeFeature.Builder createJungleTree(Holder<BlockStateProvider> belowTrunkProvider) {
		return createStraightBlobTree(DenseRegistry.DENSE_JUNGLE_LOG.get(), Blocks.JUNGLE_LEAVES, 4, 8, 0, 2, belowTrunkProvider);
	}

	private static TreeFeature.Builder createFancyOak(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_OAK_LOG.get()), new FancyTrunkPlacer(3, 11, 0), BlockStateProvider.of(Blocks.OAK_LEAVES), new FancyFoliagePlacer(ConstantInt.of(2), ConstantInt.of(4), 4), new TwoLayersFeatureSize(0, 0, 0, OptionalInt.of(4)), belowTrunkProvider)).ignoreVines();
	}


	private static TreeFeature.Builder cherry(Holder<BlockStateProvider> belowTrunkProvider) {
		return (new TreeFeature.Builder(BlockStateProvider.of(DenseRegistry.DENSE_CHERRY_LOG.get()), new CherryTrunkPlacer(7, 1, 0, new WeightedListInt(WeightedList.<IntProvider>builder().add(ConstantInt.of(1), 1).add(ConstantInt.of(2), 1).add(ConstantInt.of(3), 1).build()), UniformInt.of(2, 4), UniformInt.of(-4, -3), UniformInt.of(-1, 0)), BlockStateProvider.of(Blocks.CHERRY_LEAVES), new CherryFoliagePlacer(ConstantInt.of(4), ConstantInt.of(0), ConstantInt.of(5), 0.25F, 0.5F, 0.16666667F, 0.33333334F), new TwoLayersFeatureSize(1, 0, 2), belowTrunkProvider)).ignoreVines();
	}


	private static FallenTreeFeature.Builder createFallenDenseOak(Holder<BlockStateProvider> belowTrunkProvider) {
		return createFallenDenseTrees(DenseRegistry.DENSE_OAK_LOG.get(), 4, 7)
				.stumpDecorator(TrunkVineDecorator.INSTANCE);
	}

	private static FallenTreeFeature.Builder createFallenDenseBirch(int maxLength) {
		return createFallenDenseTrees(DenseRegistry.DENSE_BIRCH_LOG.get(), 5, maxLength);
	}

	private static FallenTreeFeature.Builder createFallenDenseJungle(Holder<BlockStateProvider> belowTrunkProvider) {
		return createFallenDenseTrees(DenseRegistry.DENSE_JUNGLE_LOG.get(), 4, 11)
				.stumpDecorator(TrunkVineDecorator.INSTANCE);
	}

	private static FallenTreeFeature.Builder createFallenDenseSpruce(Holder<BlockStateProvider> belowTrunkProvider) {
		return createFallenDenseTrees(DenseRegistry.DENSE_SPRUCE_LOG.get(), 6, 10);
	}

	private static FallenTreeFeature.Builder createFallenDenseTrees(Block logBlock, int minLength, int maxLength) {
		return TreeFeatures.createFallenTrees(logBlock, minLength, maxLength);
	}
}
