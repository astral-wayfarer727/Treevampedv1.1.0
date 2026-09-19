package astro.treevamped.datagen;

import astro.treevamped.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class TreevampedLootTablesProvider extends FabricBlockLootTableProvider
{
    protected TreevampedLootTablesProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        //Maple Woodset
        addDrop(ModBlocks.MAPLE_LOG);
        addDrop(ModBlocks.STRIPPED_MAPLE_LOG);
        addDrop(ModBlocks.MAPLE_WOOD);
        addDrop(ModBlocks.STRIPPED_MAPLE_WOOD);
        addDrop(ModBlocks.MAPLE_SAPLING);
        addDrop(ModBlocks.POTTED_MAPLE_SAPLING, pottedPlantDrops(ModBlocks.MAPLE_SAPLING));
        addDrop(ModBlocks.MAPLE_PLANKS);
        addDrop(ModBlocks.MAPLE_STAIRS);
        addDrop(ModBlocks.MAPLE_SLAB, slabDrops(ModBlocks.MAPLE_SLAB));
        addDrop(ModBlocks.MAPLE_FENCE);
        addDrop(ModBlocks.MAPLE_FENCE_GATE);
        addDrop(ModBlocks.MAPLE_DOOR, doorDrops(ModBlocks.MAPLE_DOOR));
        addDrop(ModBlocks.MAPLE_TRAPDOOR);
        addDrop(ModBlocks.MAPLE_PRESSURE_PLATE);
        addDrop(ModBlocks.MAPLE_BUTTON);

        //Beech Woodset
        addDrop(ModBlocks.BEECH_LOG);
        addDrop(ModBlocks.STRIPPED_BEECH_LOG);
        addDrop(ModBlocks.BEECH_WOOD);
        addDrop(ModBlocks.STRIPPED_BEECH_WOOD);
        addDrop(ModBlocks.BEECH_SAPLING);
        addDrop(ModBlocks.POTTED_BEECH_SAPLING, pottedPlantDrops(ModBlocks.BEECH_SAPLING));
        addDrop(ModBlocks.BEECH_PLANKS);
        addDrop(ModBlocks.BEECH_STAIRS);
        addDrop(ModBlocks.BEECH_SLAB, slabDrops(ModBlocks.BEECH_SLAB));
        addDrop(ModBlocks.BEECH_FENCE);
        addDrop(ModBlocks.BEECH_FENCE_GATE);
        addDrop(ModBlocks.BEECH_DOOR, doorDrops(ModBlocks.BEECH_DOOR));
        addDrop(ModBlocks.BEECH_TRAPDOOR);
        addDrop(ModBlocks.BEECH_PRESSURE_PLATE);
        addDrop(ModBlocks.BEECH_BUTTON);

        //Mushroom Woodset
        addDrop(ModBlocks.MUSHROOM_PLANKS);
        addDrop(ModBlocks.MUSHROOM_STAIRS);
        addDrop(ModBlocks.MUSHROOM_SLAB, slabDrops(ModBlocks.MUSHROOM_SLAB));
        addDrop(ModBlocks.MUSHROOM_MOSAIC);
        addDrop(ModBlocks.MUSHROOM_MOSAIC_STAIRS);
        addDrop(ModBlocks.MUSHROOM_MOSAIC_SLAB, slabDrops(ModBlocks.MUSHROOM_MOSAIC_SLAB));
        addDrop(ModBlocks.MUSHROOM_FENCE);
        addDrop(ModBlocks.MUSHROOM_FENCE_GATE);
        addDrop(ModBlocks.MUSHROOM_DOOR, doorDrops(ModBlocks.MUSHROOM_DOOR));
        addDrop(ModBlocks.MUSHROOM_TRAPDOOR);
        addDrop(ModBlocks.MUSHROOM_PRESSURE_PLATE);
        addDrop(ModBlocks.MUSHROOM_BUTTON);

        //Wood Extra
        addDrop(ModBlocks.COPPER_BEECH_SAPLING);
        addDrop(ModBlocks.POTTED_COPPER_BEECH_SAPLING, pottedPlantDrops(ModBlocks.COPPER_BEECH_SAPLING));
        addDrop(ModBlocks.OPEN_BIRCH_SAPLING);
        addDrop(ModBlocks.POTTED_OPEN_BIRCH_SAPLING, pottedPlantDrops(ModBlocks.OPEN_BIRCH_SAPLING));
        addDrop(ModBlocks.COLUMNAR_OAK_SAPLING);
        addDrop(ModBlocks.POTTED_COLUMNAR_OAK_SAPLING, pottedPlantDrops(ModBlocks.COLUMNAR_OAK_SAPLING));
    }
}
