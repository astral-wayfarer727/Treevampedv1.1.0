package astro.treevamped.datagen;

import astro.treevamped.blocks.ModBlocks;
import astro.treevamped.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.BlockStateModelGenerator;
import net.minecraft.client.data.ItemModelGenerator;
import net.minecraft.client.data.Models;
import net.minecraft.client.data.TexturedModel;

public class TreevampedModelProvider extends FabricModelProvider {
    public TreevampedModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        //Maple Woodset
        blockStateModelGenerator.createLogTexturePool(ModBlocks.MAPLE_LOG).log(ModBlocks.MAPLE_LOG).wood(ModBlocks.MAPLE_WOOD);
        blockStateModelGenerator.createLogTexturePool(ModBlocks.STRIPPED_MAPLE_LOG).log(ModBlocks.STRIPPED_MAPLE_LOG).wood(ModBlocks.STRIPPED_MAPLE_WOOD);

        blockStateModelGenerator.registerSingleton(ModBlocks.MAPLE_LEAVES, TexturedModel.LEAVES);
        blockStateModelGenerator.registerSingleton(ModBlocks.DARK_MAPLE_LEAVES, TexturedModel.LEAVES);

        BlockStateModelGenerator.BlockTexturePool maplePlankPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MAPLE_PLANKS);
        maplePlankPool.stairs(ModBlocks.MAPLE_STAIRS);
        maplePlankPool.slab(ModBlocks.MAPLE_SLAB);
        maplePlankPool.fence(ModBlocks.MAPLE_FENCE);
        maplePlankPool.fenceGate(ModBlocks.MAPLE_FENCE_GATE);
        maplePlankPool.pressurePlate(ModBlocks.MAPLE_PRESSURE_PLATE);
        maplePlankPool.button(ModBlocks.MAPLE_BUTTON);
        blockStateModelGenerator.registerDoor(ModBlocks.MAPLE_DOOR);
        blockStateModelGenerator.registerOrientableTrapdoor(ModBlocks.MAPLE_TRAPDOOR);

        //Beech Woodset
        blockStateModelGenerator.createLogTexturePool(ModBlocks.BEECH_LOG).log(ModBlocks.BEECH_LOG).wood(ModBlocks.BEECH_WOOD);
        blockStateModelGenerator.createLogTexturePool(ModBlocks.STRIPPED_BEECH_LOG).log(ModBlocks.STRIPPED_BEECH_LOG).wood(ModBlocks.STRIPPED_BEECH_WOOD);

        blockStateModelGenerator.registerSingleton(ModBlocks.BEECH_LEAVES, TexturedModel.LEAVES);

        BlockStateModelGenerator.BlockTexturePool beechPlankPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.BEECH_PLANKS);
        beechPlankPool.stairs(ModBlocks.BEECH_STAIRS);
        beechPlankPool.slab(ModBlocks.BEECH_SLAB);
        beechPlankPool.fence(ModBlocks.BEECH_FENCE);
        beechPlankPool.fenceGate(ModBlocks.BEECH_FENCE_GATE);
        beechPlankPool.pressurePlate(ModBlocks.BEECH_PRESSURE_PLATE);
        beechPlankPool.button(ModBlocks.BEECH_BUTTON);
        blockStateModelGenerator.registerDoor(ModBlocks.BEECH_DOOR);
        blockStateModelGenerator.registerOrientableTrapdoor(ModBlocks.BEECH_TRAPDOOR);

        //Mushroom Woodset
        BlockStateModelGenerator.BlockTexturePool mushroomPlankPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MUSHROOM_PLANKS);
        mushroomPlankPool.stairs(ModBlocks.MUSHROOM_STAIRS);
        mushroomPlankPool.slab(ModBlocks.MUSHROOM_SLAB);
        mushroomPlankPool.pressurePlate(ModBlocks.MUSHROOM_PRESSURE_PLATE);
        mushroomPlankPool.button(ModBlocks.MUSHROOM_BUTTON);
        BlockStateModelGenerator.BlockTexturePool mushroomMosaicPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.MUSHROOM_MOSAIC);
        mushroomMosaicPool.stairs(ModBlocks.MUSHROOM_MOSAIC_STAIRS);
        mushroomMosaicPool.slab(ModBlocks.MUSHROOM_MOSAIC_SLAB);
        blockStateModelGenerator.registerDoor(ModBlocks.MUSHROOM_DOOR);
        blockStateModelGenerator.registerOrientableTrapdoor(ModBlocks.MUSHROOM_TRAPDOOR);

        //Wood Extra
        blockStateModelGenerator.registerSingleton(ModBlocks.COLUMNAR_OAK_LEAVES, TexturedModel.LEAVES);
        blockStateModelGenerator.registerTintedBlockAndItem(ModBlocks.OPEN_BIRCH_LEAVES, TexturedModel.LEAVES, -12012264);
        blockStateModelGenerator.registerSingleton(ModBlocks.COPPER_BEECH_LEAVES, TexturedModel.LEAVES);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.CANOPY_MUSIC_DISC, Models.GENERATED);
    }
}
