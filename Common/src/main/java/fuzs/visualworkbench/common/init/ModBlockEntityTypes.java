package fuzs.visualworkbench.common.init;

import fuzs.visualworkbench.common.world.level.block.entity.CraftingTableBlockEntity;
import net.minecraft.core.Holder;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Collections;

public class ModBlockEntityTypes {
    public static final Holder.Reference<BlockEntityType<CraftingTableBlockEntity>> CRAFTING_TABLE_BLOCK_ENTITY_TYPE = ModRegistry.REGISTRIES.registerBlockEntityType(
            "crafting_table",
            CraftingTableBlockEntity::new,
            Collections::emptySet);

    public static void bootstrap() {
        // NO-OP
    }
}
