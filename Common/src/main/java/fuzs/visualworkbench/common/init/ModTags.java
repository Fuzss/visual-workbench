package fuzs.visualworkbench.common.init;

import fuzs.visualworkbench.common.VisualWorkbench;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> UNALTERED_WORKBENCHES_BLOCK_TAG = register("unaltered_workbenches");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, VisualWorkbench.id(name));
        }
    }
}
