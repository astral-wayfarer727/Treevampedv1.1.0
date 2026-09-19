package astro.treevamped.mixin;

import astro.treevamped.world.tree.TreevampedSaplingGenerators;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.SaplingBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.chunk.ChunkGenerator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SaplingBlock.class)
public class DarkAndPaleOakMixin {
    @Inject(method = "generate", at = @At("HEAD"), cancellable = true)
    private void newDarkOakGenerator(ServerWorld world, BlockPos pos, BlockState state, Random random, CallbackInfo ci) {
        Block currentBlock = (Block) (Object) this;

        if (currentBlock == Blocks.DARK_OAK_SAPLING) {
            ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
            TreevampedSaplingGenerators.NEW_DARK_OAK.generate(world, chunkGenerator, pos, state, random);
            ci.cancel();
        }
    }

    @Inject(method = "generate", at = @At("HEAD"), cancellable = true)
    private void newPaleOakGenerator(ServerWorld world, BlockPos pos, BlockState state, Random random, CallbackInfo ci) {
        Block currentBlock = (Block) (Object) this;

        if (currentBlock == Blocks.PALE_OAK_SAPLING) {
            ChunkGenerator chunkGenerator = world.getChunkManager().getChunkGenerator();
            TreevampedSaplingGenerators.NEW_PALE_OAK.generate(world, chunkGenerator, pos, state, random);
            ci.cancel();
        }
    }
}