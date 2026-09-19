package astro.treevamped.blocks;

import astro.treevamped.Treevamped;
import astro.treevamped.world.tree.TreevampedSaplingGenerators;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import org.spongepowered.include.com.google.common.base.Function;

import static net.minecraft.block.Blocks.*;

public class ModBlocks {
    private static Block register(String name, Function<AbstractBlock.Settings, Block> factory, AbstractBlock.Settings settings) {
        final Identifier identifier = Identifier.of(Treevamped.MOD_ID, name);
        final RegistryKey<Block> registryKey = RegistryKey.of(RegistryKeys.BLOCK, identifier);

        final Block block = Blocks.register(registryKey, factory, settings);
        Items.register(block);
        return block;
    }

    //Maple Woodset
    public static Block MAPLE_LOG = register("maple_log",
            PillarBlock::new, createLogSettings(MapColor.TERRACOTTA_BROWN, MapColor.ORANGE, BlockSoundGroup.CHERRY_WOOD));
    public static Block MAPLE_WOOD = register("maple_wood",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_BROWN).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static Block STRIPPED_MAPLE_LOG = register("stripped_maple_log",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static Block STRIPPED_MAPLE_WOOD = register("stripped_maple_wood",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());

    public static Block MAPLE_PLANKS = register("maple_planks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static Block MAPLE_STAIRS = register("maple_stairs",
            settings -> new StairsBlock(MAPLE_PLANKS.getDefaultState(), settings),
            Block.Settings.copy(MAPLE_PLANKS));
    public static SlabBlock MAPLE_SLAB = (SlabBlock) register("maple_slab",
            SlabBlock::new, Block.Settings.copy(MAPLE_PLANKS));
    public static FenceBlock MAPLE_FENCE = (FenceBlock) register("maple_fence",
            FenceBlock::new, AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static FenceGateBlock MAPLE_FENCE_GATE = (FenceGateBlock) register("maple_fence_gate",
            settings -> new FenceGateBlock(WoodType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static DoorBlock MAPLE_DOOR = (DoorBlock) register("maple_door",
            settings -> new DoorBlock(BlockSetType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static TrapdoorBlock MAPLE_TRAPDOOR = (TrapdoorBlock) register("maple_trapdoor",
            settings -> new TrapdoorBlock(BlockSetType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
    public static PressurePlateBlock MAPLE_PRESSURE_PLATE = (PressurePlateBlock) register("maple_pressure_plate",
            settings -> new PressurePlateBlock(BlockSetType.CHERRY, settings), AbstractBlock.Settings.create().mapColor(MAPLE_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static Block MAPLE_BUTTON = register("maple_button", settings -> new ButtonBlock(BlockSetType.CHERRY, 30, settings), createButtonSettings());

    public static Block MAPLE_LEAVES = register("maple_leaves",
            settings -> new UntintedParticleLeavesBlock(0.01F, TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, 15536162), settings),
            AbstractBlock.Settings.create().ticksRandomly().mapColor(MapColor.RED).strength(1.0F).sounds(BlockSoundGroup.GRASS).nonOpaque());
    public static Block DARK_MAPLE_LEAVES = register("dark_maple_leaves",
            settings -> new UntintedParticleLeavesBlock(0.01F, TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, 10816385), settings),
            AbstractBlock.Settings.create().ticksRandomly().mapColor(MapColor.RED).strength(1.0F).sounds(BlockSoundGroup.GRASS).nonOpaque());

    public static Block MAPLE_SAPLING = register("maple_sapling",
            settings -> new SaplingBlock(TreevampedSaplingGenerators.MAPLE, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_MAPLE_SAPLING = register("potted_maple_sapling", settings -> new FlowerPotBlock(MAPLE_SAPLING, settings), createFlowerPotSettings());


    //Beech Woodset
    public static Block BEECH_LOG = register("beech_log",
            PillarBlock::new, createLogSettings(MapColor.LIGHT_GRAY, MapColor.LIGHT_GRAY, BlockSoundGroup.WOOD));
    public static Block BEECH_WOOD = register("beech_wood",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable());
    public static Block STRIPPED_BEECH_LOG = register("stripped_beech_log",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable());
    public static Block STRIPPED_BEECH_WOOD = register("stripped_beech_wood",
            PillarBlock::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F).sounds(BlockSoundGroup.WOOD).burnable());

    public static Block BEECH_PLANKS = register("beech_planks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.LIGHT_GRAY).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable());
    public static Block BEECH_STAIRS = register("beech_stairs",
            settings -> new StairsBlock(BEECH_PLANKS.getDefaultState(), settings),
            Block.Settings.copy(BEECH_PLANKS));
    public static SlabBlock BEECH_SLAB = (SlabBlock) register("beech_slab",
            SlabBlock::new, Block.Settings.copy(BEECH_PLANKS));
    public static FenceBlock BEECH_FENCE = (FenceBlock) register("beech_fence",
            FenceBlock::new, AbstractBlock.Settings.create().mapColor(BEECH_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F).sounds(BlockSoundGroup.CHERRY_WOOD).burnable());
    public static FenceGateBlock BEECH_FENCE_GATE = (FenceGateBlock) register("beech_fence_gate",
            settings -> new FenceGateBlock(WoodType.OAK, settings), AbstractBlock.Settings.create().mapColor(BEECH_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.WOOD).burnable());
    public static DoorBlock BEECH_DOOR = (DoorBlock) register("beech_door",
            settings -> new DoorBlock(BlockSetType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(BEECH_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static TrapdoorBlock BEECH_TRAPDOOR = (TrapdoorBlock) register("beech_trapdoor",
            settings -> new TrapdoorBlock(BlockSetType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(BEECH_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
    public static PressurePlateBlock BEECH_PRESSURE_PLATE = (PressurePlateBlock) register("beech_pressure_plate",
            settings -> new PressurePlateBlock(BlockSetType.BIRCH, settings), AbstractBlock.Settings.create().mapColor(BEECH_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static Block BEECH_BUTTON = register("beech_button", settings -> new ButtonBlock(BlockSetType.BIRCH, 30, settings), createButtonSettings());


    public static Block BEECH_LEAVES = register("beech_leaves",
            settings -> new UntintedParticleLeavesBlock(0.01F, TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, 16244050), settings),
            AbstractBlock.Settings.create().ticksRandomly().mapColor(MapColor.GOLD).strength(1.0F).sounds(BlockSoundGroup.GRASS).nonOpaque());

    public static Block BEECH_SAPLING = register("beech_sapling",
            settings -> new SaplingBlock(TreevampedSaplingGenerators.BEECH, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_BEECH_SAPLING = register("potted_beech_sapling", settings -> new FlowerPotBlock(BEECH_SAPLING, settings), createFlowerPotSettings());


    //Mushroom Woodset
    public static Block MUSHROOM_PLANKS = register("mushroom_planks",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable());
    public static Block MUSHROOM_STAIRS = register("mushroom_stairs",
            settings -> new StairsBlock(MUSHROOM_PLANKS.getDefaultState(), settings),
            Block.Settings.copy(MUSHROOM_PLANKS));
    public static SlabBlock MUSHROOM_SLAB = (SlabBlock) register("mushroom_slab",
            SlabBlock::new, Block.Settings.copy(MUSHROOM_PLANKS));
    public static Block MUSHROOM_MOSAIC = register("mushroom_mosaic",
            Block::new, AbstractBlock.Settings.create().mapColor(MapColor.TERRACOTTA_WHITE).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable());
    public static Block MUSHROOM_MOSAIC_STAIRS = register("mushroom_mosaic_stairs",
            settings -> new StairsBlock(MUSHROOM_MOSAIC.getDefaultState(), settings),
            Block.Settings.copy(MUSHROOM_MOSAIC));
    public static SlabBlock MUSHROOM_MOSAIC_SLAB = (SlabBlock) register("mushroom_mosaic_slab",
            SlabBlock::new, Block.Settings.copy(MUSHROOM_MOSAIC));
    public static FenceBlock MUSHROOM_FENCE = (FenceBlock) register("mushroom_fence",
            FenceBlock::new, AbstractBlock.Settings.create().mapColor(MUSHROOM_PLANKS.getDefaultMapColor()).solid().instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable());
    public static FenceGateBlock MUSHROOM_FENCE_GATE = (FenceGateBlock) register("mushroom_fence_gate",
            settings -> new FenceGateBlock(WoodType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(MUSHROOM_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sounds(BlockSoundGroup.BAMBOO_WOOD).burnable());
    public static DoorBlock MUSHROOM_DOOR = (DoorBlock) register("mushroom_door",
            settings -> new DoorBlock(BlockSetType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(MUSHROOM_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static TrapdoorBlock MUSHROOM_TRAPDOOR = (TrapdoorBlock) register("mushroom_trapdoor",
            settings -> new TrapdoorBlock(BlockSetType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(MUSHROOM_PLANKS.getDefaultMapColor())
                    .instrument(NoteBlockInstrument.BASS).strength(3.0F).nonOpaque().allowsSpawning(Blocks::never).burnable());
    public static PressurePlateBlock MUSHROOM_PRESSURE_PLATE = (PressurePlateBlock) register("mushroom_pressure_plate",
            settings -> new PressurePlateBlock(BlockSetType.BAMBOO, settings), AbstractBlock.Settings.create().mapColor(MUSHROOM_PLANKS.getDefaultMapColor()).solid()
                    .instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).burnable().pistonBehavior(PistonBehavior.DESTROY));
    public static Block MUSHROOM_BUTTON = register("mushroom_button", settings -> new ButtonBlock(BlockSetType.BAMBOO, 30, settings), createButtonSettings());


    //Misc
    public static Block COLUMNAR_OAK_LEAVES = register("columnar_oak_leaves",
            settings -> new UntintedParticleLeavesBlock(0.01F, TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, 6800482), settings),
            AbstractBlock.Settings.create().ticksRandomly().mapColor(MapColor.GOLD).strength(1.0F).sounds(BlockSoundGroup.GRASS).nonOpaque());
    public static Block COLUMNAR_OAK_SAPLING = register("columnar_oak_sapling",
            settings -> new SaplingBlock(TreevampedSaplingGenerators.COLUMNAR_OAK, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.PALE_YELLOW).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_COLUMNAR_OAK_SAPLING = register("potted_columnar_oak_sapling", settings -> new FlowerPotBlock(COLUMNAR_OAK_SAPLING, settings), createFlowerPotSettings());

    public static Block OPEN_BIRCH_LEAVES = register("open_birch_leaves",
            settings -> new TintedParticleLeavesBlock(0.01F, settings), createLeavesSettings(BlockSoundGroup.GRASS));
    public static Block OPEN_BIRCH_SAPLING = register("open_birch_sapling",
            settings -> new SaplingBlock(TreevampedSaplingGenerators.OPEN_BIRCH, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.DARK_GREEN).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_OPEN_BIRCH_SAPLING = register("potted_open_birch_sapling", settings -> new FlowerPotBlock(OPEN_BIRCH_SAPLING, settings), createFlowerPotSettings());

    public static Block COPPER_BEECH_LEAVES = register("copper_beech_leaves",
            settings -> new UntintedParticleLeavesBlock(0.01F, TintedParticleEffect.create(ParticleTypes.TINTED_LEAVES, 16228143), settings), createLeavesSettings(BlockSoundGroup.GRASS));
    public static Block COPPER_BEECH_SAPLING = register("copper_beech_sapling",
            settings -> new SaplingBlock(TreevampedSaplingGenerators.COPPER_BEECH, settings),
            AbstractBlock.Settings.create().mapColor(MapColor.ORANGE).noCollision().ticksRandomly().breakInstantly().sounds(BlockSoundGroup.GRASS).pistonBehavior(PistonBehavior.DESTROY));
    public static Block POTTED_COPPER_BEECH_SAPLING = register("potted_copper_beech_sapling", settings -> new FlowerPotBlock(COPPER_BEECH_SAPLING, settings), createFlowerPotSettings());

    public static Block FLOWERING_OAK_LEAVES = register("flowering_oak_leaves",
            settings -> new TintedParticleLeavesBlock(0.01F, settings), createLeavesSettings(BlockSoundGroup.GRASS));


    public static void registerBlocks() {
        Treevamped.LOGGER.info("Registering Blocks for " + Treevamped.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.addAfter(Blocks.PALE_OAK_BUTTON, ModBlocks.MAPLE_LOG);
            entries.addAfter(ModBlocks.MAPLE_LOG, ModBlocks.MAPLE_WOOD);
            entries.addAfter(ModBlocks.MAPLE_WOOD, ModBlocks.STRIPPED_MAPLE_LOG);
            entries.addAfter(ModBlocks.STRIPPED_MAPLE_LOG, ModBlocks.STRIPPED_MAPLE_WOOD);
            entries.addAfter(ModBlocks.STRIPPED_MAPLE_WOOD, ModBlocks.MAPLE_PLANKS);
            entries.addAfter(ModBlocks.MAPLE_PLANKS, ModBlocks.MAPLE_STAIRS);
            entries.addAfter(ModBlocks.MAPLE_STAIRS, ModBlocks.MAPLE_SLAB);
            entries.addAfter(ModBlocks.MAPLE_SLAB, ModBlocks.MAPLE_FENCE);
            entries.addAfter(ModBlocks.MAPLE_FENCE, ModBlocks.MAPLE_FENCE_GATE);
            entries.addAfter(ModBlocks.MAPLE_FENCE_GATE, ModBlocks.MAPLE_DOOR);
            entries.addAfter(ModBlocks.MAPLE_DOOR, ModBlocks.MAPLE_TRAPDOOR);
            entries.addAfter(ModBlocks.MAPLE_TRAPDOOR, ModBlocks.MAPLE_PRESSURE_PLATE);
            entries.addAfter(ModBlocks.MAPLE_PRESSURE_PLATE, ModBlocks.MAPLE_BUTTON);

            entries.addAfter(ModBlocks.MAPLE_BUTTON, ModBlocks.BEECH_LOG);
            entries.addAfter(ModBlocks.BEECH_LOG, ModBlocks.BEECH_WOOD);
            entries.addAfter(ModBlocks.BEECH_WOOD, ModBlocks.STRIPPED_BEECH_LOG);
            entries.addAfter(ModBlocks.STRIPPED_BEECH_LOG, ModBlocks.STRIPPED_BEECH_WOOD);
            entries.addAfter(ModBlocks.STRIPPED_BEECH_WOOD, ModBlocks.BEECH_PLANKS);
            entries.addAfter(ModBlocks.BEECH_PLANKS, ModBlocks.BEECH_STAIRS);
            entries.addAfter(ModBlocks.BEECH_STAIRS, ModBlocks.BEECH_SLAB);
            entries.addAfter(ModBlocks.BEECH_SLAB, ModBlocks.BEECH_FENCE);
            entries.addAfter(ModBlocks.BEECH_FENCE, ModBlocks.BEECH_FENCE_GATE);
            entries.addAfter(ModBlocks.BEECH_FENCE_GATE, ModBlocks.BEECH_DOOR);
            entries.addAfter(ModBlocks.BEECH_DOOR, ModBlocks.BEECH_TRAPDOOR);
            entries.addAfter(ModBlocks.BEECH_TRAPDOOR, ModBlocks.BEECH_PRESSURE_PLATE);
            entries.addAfter(ModBlocks.BEECH_PRESSURE_PLATE, ModBlocks.BEECH_BUTTON);

            entries.addAfter(Blocks.BAMBOO_BUTTON, ModBlocks.MUSHROOM_PLANKS);
            entries.addAfter(ModBlocks.MUSHROOM_PLANKS, ModBlocks.MUSHROOM_MOSAIC);
            entries.addAfter(ModBlocks.MUSHROOM_MOSAIC, ModBlocks.MUSHROOM_STAIRS);
            entries.addAfter(ModBlocks.MUSHROOM_STAIRS, ModBlocks.MUSHROOM_MOSAIC_STAIRS);
            entries.addAfter(ModBlocks.MUSHROOM_MOSAIC_STAIRS, ModBlocks.MUSHROOM_SLAB);
            entries.addAfter(ModBlocks.MUSHROOM_SLAB, ModBlocks.MUSHROOM_MOSAIC_SLAB);
            entries.addAfter(ModBlocks.MUSHROOM_MOSAIC_SLAB, ModBlocks.MUSHROOM_FENCE);
            entries.addAfter(ModBlocks.MUSHROOM_FENCE, ModBlocks.MUSHROOM_FENCE_GATE);
            entries.addAfter(ModBlocks.MUSHROOM_FENCE_GATE, ModBlocks.MUSHROOM_DOOR);
            entries.addAfter(ModBlocks.MUSHROOM_DOOR, ModBlocks.MUSHROOM_TRAPDOOR);
            entries.addAfter(ModBlocks.MUSHROOM_TRAPDOOR, ModBlocks.MUSHROOM_PRESSURE_PLATE);
            entries.addAfter(ModBlocks.MUSHROOM_PRESSURE_PLATE, ModBlocks.MUSHROOM_BUTTON);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.addAfter(Blocks.PALE_OAK_LOG, ModBlocks.MAPLE_LOG);
            entries.addAfter(Blocks.PALE_OAK_LEAVES, ModBlocks.MAPLE_LEAVES);
            entries.addAfter(ModBlocks.MAPLE_LEAVES, ModBlocks.DARK_MAPLE_LEAVES);
            entries.addAfter(Blocks.PALE_OAK_SAPLING, ModBlocks.MAPLE_SAPLING);

            entries.addAfter(ModBlocks.MAPLE_LOG, ModBlocks.BEECH_LOG);
            entries.addAfter(ModBlocks.DARK_MAPLE_LEAVES, ModBlocks.BEECH_LEAVES);
            entries.addAfter(ModBlocks.BEECH_LEAVES, ModBlocks.COPPER_BEECH_LEAVES);
            entries.addAfter(ModBlocks.MAPLE_SAPLING, ModBlocks.BEECH_SAPLING);
            entries.addAfter(ModBlocks.BEECH_SAPLING, ModBlocks.COPPER_BEECH_SAPLING);

            entries.addAfter(Blocks.OAK_SAPLING, ModBlocks.COLUMNAR_OAK_SAPLING);
            entries.addAfter(Blocks.BIRCH_SAPLING, ModBlocks.OPEN_BIRCH_SAPLING);
            entries.addAfter(Blocks.OAK_LEAVES, ModBlocks.FLOWERING_OAK_LEAVES);
            entries.addAfter(ModBlocks.FLOWERING_OAK_LEAVES, ModBlocks.COLUMNAR_OAK_LEAVES);
            entries.addAfter(Blocks.BIRCH_LEAVES, ModBlocks.OPEN_BIRCH_LEAVES);
        });
    }
}
