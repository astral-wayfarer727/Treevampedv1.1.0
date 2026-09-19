package astro.treevamped.world;

import astro.treevamped.Treevamped;
import astro.treevamped.blocks.ModBlocks;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Pool;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.intprovider.ConstantIntProvider;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.util.math.intprovider.WeightedListIntProvider;
import net.minecraft.world.gen.feature.*;
import net.minecraft.world.gen.feature.size.TwoLayersFeatureSize;
import net.minecraft.world.gen.foliage.CherryFoliagePlacer;
import net.minecraft.world.gen.foliage.SpruceFoliagePlacer;
import net.minecraft.world.gen.stateprovider.BlockStateProvider;
import net.minecraft.world.gen.treedecorator.AttachedToLeavesTreeDecorator;
import net.minecraft.world.gen.trunk.CherryTrunkPlacer;
import net.minecraft.world.gen.trunk.StraightTrunkPlacer;

import java.util.List;

import static net.minecraft.util.math.Direction.DOWN;

public class TreevampedCFeatures {
    public static final RegistryKey<ConfiguredFeature<?, ?>> MAPLE_KEY = registerKey("maple");
    public static final RegistryKey<ConfiguredFeature<?, ?>> RARE_MAPLE_KEY = registerKey("rare_maple");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BEECH_KEY = registerKey("beech");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SUPER_BEECH_KEY = registerKey("super_beech");

    public static final RegistryKey<ConfiguredFeature<?, ?>> COLUMNAR_OAK = registerKey("columnar_oak");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BEACH_JUNGLE = registerKey("small_beach_jungle");
    public static final RegistryKey<ConfiguredFeature<?, ?>> FLOWER_OAK = registerKey("flower_oak_bees_0002_leaf_litter");
    public static final RegistryKey<ConfiguredFeature<?, ?>> MANGROVE_JUNGLE_TREE = registerKey("mangrove_jungle_tree");
    public static final RegistryKey<ConfiguredFeature<?, ?>> OPEN_BEECH = registerKey("open_beech");
    public static final RegistryKey<ConfiguredFeature<?, ?>> OPEN_BIRCH = registerKey("open_birch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ROUND_BIRCH = registerKey("round_birch");
    public static final RegistryKey<ConfiguredFeature<?, ?>> ROUND_BEECH = registerKey("round_beech");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SAVANNA_OAK = registerKey("savanna_oak");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_DARK_OAK = registerKey("small_dark_oak");
    public static final RegistryKey<ConfiguredFeature<?, ?>> SMALL_PALE_OAK = registerKey("small_pale_oak");
    public static final RegistryKey<ConfiguredFeature<?, ?>> WEAK_OAK = registerKey("weak_oak");

    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {
        //Regular Maple Tree Configured Feature
        register(context, MAPLE_KEY, Feature.TREE, new TreeFeatureConfig.Builder(
            BlockStateProvider.of(ModBlocks.MAPLE_LOG),
                new CherryTrunkPlacer(
                    10,
                    2,
                    1,
                    new WeightedListIntProvider(
                        Pool.<IntProvider>builder().add(ConstantIntProvider.create(2), 2).add(ConstantIntProvider.create(3), 1).build()
                    ),
                    UniformIntProvider.create(2, 4),
                    UniformIntProvider.create(-4, -3),
                    UniformIntProvider.create(-1, 0)
                ),
            BlockStateProvider.of(ModBlocks.MAPLE_LEAVES),
                new CherryFoliagePlacer(
                    ConstantIntProvider.create(4), ConstantIntProvider.create(0), ConstantIntProvider.create(5),
                        1.0F, 1.0F, 0.16666667F, 0.33333334F),
                new TwoLayersFeatureSize(1, 0, 2))
                .decorators(
                        List.of(
                                new AttachedToLeavesTreeDecorator(
                                        1.0F,
                                        0,
                                        0,
                                        BlockStateProvider.of(ModBlocks.MAPLE_LEAVES),
                                        1,
                                        List.of(Direction.DOWN)
                                )
                        )
                ).build());

        //Rare Maple Tree Configured Feature
        register(context, RARE_MAPLE_KEY, Feature.TREE, new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.MAPLE_LOG),
                new StraightTrunkPlacer(8, 1, 0),

                BlockStateProvider.of(ModBlocks.DARK_MAPLE_LEAVES),
                new CherryFoliagePlacer(
                        ConstantIntProvider.create(4), ConstantIntProvider.create(0), ConstantIntProvider.create(4),
                        1.0F, 1.0F, 0.25F, 0.0F),
                new TwoLayersFeatureSize(1, 0, 1))
                .decorators(
                        List.of(
                                new AttachedToLeavesTreeDecorator(
                                        0.9F,
                                        0,
                                        0,
                                        BlockStateProvider.of(ModBlocks.DARK_MAPLE_LEAVES),
                                        1,
                                        List.of(Direction.UP)
                                )
                        )
                )
                .build());

        //Beech Tree Configured Feature
        register(context, BEECH_KEY, Feature.TREE, new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.BEECH_LOG),
                new StraightTrunkPlacer(12, 3, 1),

                BlockStateProvider.of(ModBlocks.BEECH_LEAVES),
                new SpruceFoliagePlacer(ConstantIntProvider.create(2), ConstantIntProvider.create(1), UniformIntProvider.create(6, 8)),
                new TwoLayersFeatureSize(2, 1, 2))
                .decorators(
                        List.of(
                                new AttachedToLeavesTreeDecorator(
                                        0.9F,
                                        0,
                                        0,
                                        BlockStateProvider.of(ModBlocks.BEECH_LEAVES),
                                        1,
                                        List.of(Direction.UP, DOWN)
                                )
                        )
                )
                .build());

        //Super Beech Tree Configured Feature
        register(context, SUPER_BEECH_KEY, Feature.TREE, new TreeFeatureConfig.Builder(
                BlockStateProvider.of(ModBlocks.BEECH_LOG),
                new StraightTrunkPlacer(18, 3, 2),

                BlockStateProvider.of(ModBlocks.BEECH_LEAVES),
                new SpruceFoliagePlacer(ConstantIntProvider.create(2), ConstantIntProvider.create(1), UniformIntProvider.create(9, 12)),
                new TwoLayersFeatureSize(2, 1, 2))
                .decorators(
                        List.of(
                                new AttachedToLeavesTreeDecorator(
                                        0.9F,
                                        0,
                                        0,
                                        BlockStateProvider.of(ModBlocks.BEECH_LEAVES),
                                        1,
                                        List.of(Direction.UP, DOWN)
                                )
                        )
                )
                .build());
    }

    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Treevamped.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key,new ConfiguredFeature<>(feature, configuration));
    }
}