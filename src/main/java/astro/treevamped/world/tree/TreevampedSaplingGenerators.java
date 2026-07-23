package astro.treevamped.world.tree;

import astro.treevamped.Treevamped;
import astro.treevamped.world.TreevampedCFeatures;
import net.minecraft.block.SaplingGenerator;

import java.util.Optional;

public class TreevampedSaplingGenerators {
    public static final SaplingGenerator MAPLE = new SaplingGenerator(
            Treevamped.MOD_ID + ":maple",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TreevampedCFeatures.MAPLE_KEY),
            Optional.of(TreevampedCFeatures.RARE_MAPLE_KEY),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator BEECH = new SaplingGenerator(
            Treevamped.MOD_ID + ":beech",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TreevampedCFeatures.BEECH_KEY),
            Optional.of(TreevampedCFeatures.SUPER_BEECH_KEY),
            Optional.empty(),
            Optional.empty()
    );
}
