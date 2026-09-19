package astro.treevamped.mixin;

import astro.treevamped.world.TreevampedCFeatures;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.SaplingGenerator;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BiomeTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import net.minecraft.world.gen.feature.ConfiguredFeature;
import net.minecraft.world.gen.feature.TreeConfiguredFeatures;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(SaplingGenerator.class)
public class SaplingMixin {

    @Inject(
            method = {
                    "Lnet/minecraft/block/SaplingGenerator;generate(Lnet/minecraft/server/world/ServerWorld;Lnet/minecraft/world/gen/chunk/ChunkGenerator;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/random/Random;)Z"
            },
            at = {@At("HEAD")},
            cancellable = true
    )

    private void generateAlternateTree(ServerWorld world, ChunkGenerator chunkGenerator, BlockPos pos, BlockState state, Random random, CallbackInfoReturnable<Boolean> cir) {
        RegistryKey<ConfiguredFeature<?, ?>> registryKey2 = this.getTreeFeature(world, pos, state);
        if (registryKey2 != null) {
            RegistryEntry<ConfiguredFeature<?, ?>> registryEntry2 =
                    world.getRegistryManager().getOrThrow(RegistryKeys.CONFIGURED_FEATURE).getOptional(registryKey2).orElse(null);
            if (registryEntry2 == null) {
                cir.setReturnValue(false);
            } else {
                ConfiguredFeature<?, ?> configuredFeature2 = registryEntry2.value();
                BlockState blockState2 = world.getFluidState(pos).getBlockState();
                world.setBlockState(pos, blockState2, 4);
                if (configuredFeature2.generate(world, chunkGenerator, random, pos)) {
                    if (world.getBlockState(pos) == blockState2) {
                        world.updateListeners(pos, state, blockState2, 2);
                    }

                    cir.setReturnValue(true);
                } else {
                    world.setBlockState(pos, state, 4);
                    cir.setReturnValue(false);
                }
            }
        }
    }
    private @Nullable RegistryKey<ConfiguredFeature<?, ?>> getTreeFeature(ServerWorld world, BlockPos pos, BlockState blockState) {
        Biome biomeTag = world.getBiome(pos).value();
        Registry<Biome> biomes = world.getRegistryManager().getOrThrow(RegistryKeys.BIOME);
        var biome = world.getBiome(pos).getKeyOrValue().orThrow();

        // Oak Biome Variants
        if ((biome == BiomeKeys.SWAMP || biome == BiomeKeys.MANGROVE_SWAMP) && blockState.isOf(Blocks.OAK_SAPLING)) {
            return TreeConfiguredFeatures.SWAMP_OAK;
        }
        if ((biomes.getEntry(biomeTag).isIn(BiomeTags.IS_SAVANNA)) && blockState.isOf(Blocks.OAK_SAPLING)) {
            return TreevampedCFeatures.SAVANNA_OAK;
        }
        if ((biome == BiomeKeys.DESERT || biomes.getEntry(biomeTag).isIn(BiomeTags.IS_BADLANDS)) && blockState.isOf(Blocks.OAK_SAPLING)) {
            return TreevampedCFeatures.WEAK_OAK;
        }
        if (biome == BiomeKeys.FLOWER_FOREST && blockState.isOf(Blocks.OAK_SAPLING)) {
            return TreevampedCFeatures.FLOWER_OAK;
        }

        // Jungle Biome Variants
        if ((biome == BiomeKeys.MANGROVE_SWAMP) && blockState.isOf(Blocks.JUNGLE_SAPLING)) {
            return TreevampedCFeatures.MANGROVE_JUNGLE_TREE;
        }
        if ((biome == BiomeKeys.LUKEWARM_OCEAN || biome == BiomeKeys.DEEP_LUKEWARM_OCEAN
        || biome == BiomeKeys.WARM_OCEAN) && blockState.isOf(Blocks.JUNGLE_SAPLING)) {
            return TreevampedCFeatures.BEACH_JUNGLE;
        }

        else return null;
    }
}
