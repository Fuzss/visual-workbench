package fuzs.visualworkbench.common.init;

import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import fuzs.visualworkbench.common.VisualWorkbench;
import fuzs.visualworkbench.common.world.inventory.VisualCraftingMenu;
import fuzs.visualworkbench.common.world.level.block.entity.CraftingTableBlockEntity;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Collections;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(VisualWorkbench.MOD_ID);
    public static final Holder.Reference<BlockEntityType<CraftingTableBlockEntity>> CRAFTING_TABLE_BLOCK_ENTITY_TYPE = REGISTRIES.registerBlockEntityType(
            "crafting_table",
            CraftingTableBlockEntity::new,
            Collections::emptySet);
    public static final Holder.Reference<MenuType<VisualCraftingMenu>> CRAFTING_MENU_TYPE = REGISTRIES.registerMenuType(
            "crafting",
            VisualCraftingMenu::new);

    public static final TagKey<Block> UNALTERED_WORKBENCHES_BLOCK_TAG = TagKey.create(Registries.BLOCK,
            VisualWorkbench.id("unaltered_workbenches"));

    public static void bootstrap() {
        // NO-OP
    }
}
