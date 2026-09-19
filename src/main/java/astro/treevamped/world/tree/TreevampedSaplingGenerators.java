package astro.treevamped.world.tree;

import astro.treevamped.Treevamped;
import astro.treevamped.world.TreevampedCFeatures;
import net.minecraft.block.SaplingGenerator;
import net.minecraft.world.gen.feature.TreeConfiguredFeatures;

import java.util.Optional;

public class TreevampedSaplingGenerators {
    // New Woodsets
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

    // Tree Variants
    public static final SaplingGenerator COLUMNAR_OAK = new SaplingGenerator(
            Treevamped.MOD_ID + ":columnar_oak",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TreevampedCFeatures.COLUMNAR_OAK),
            Optional.empty(),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator OPEN_BIRCH = new SaplingGenerator(
            Treevamped.MOD_ID + ":open_birch",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TreevampedCFeatures.ROUND_BIRCH),
            Optional.of(TreevampedCFeatures.OPEN_BIRCH),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator COPPER_BEECH = new SaplingGenerator(
            Treevamped.MOD_ID + ":copper_beech",
            0.1F,
            Optional.empty(),
            Optional.empty(),
            Optional.of(TreevampedCFeatures.ROUND_BEECH),
            Optional.of(TreevampedCFeatures.OPEN_BEECH),
            Optional.empty(),
            Optional.empty()
    );

    // Dark and Pale Oak Overwrite
    public static final SaplingGenerator NEW_DARK_OAK = new SaplingGenerator(
            Treevamped.MOD_ID + ":new_dark_oak",
            0.05F,
            Optional.of(TreeConfiguredFeatures.DARK_OAK),
            Optional.of(TreeConfiguredFeatures.PALE_OAK),
            Optional.of(TreevampedCFeatures.SMALL_DARK_OAK),
            Optional.of(TreevampedCFeatures.SMALL_PALE_OAK),
            Optional.empty(),
            Optional.empty()
    );
    public static final SaplingGenerator NEW_PALE_OAK = new SaplingGenerator(
            Treevamped.MOD_ID + ":new_pale_oak",
            0.0F,
            Optional.of(TreeConfiguredFeatures.PALE_OAK),
            Optional.empty(),
            Optional.of(TreevampedCFeatures.SMALL_PALE_OAK),
            Optional.empty(),
            Optional.empty(),
            Optional.empty()
    );
}
