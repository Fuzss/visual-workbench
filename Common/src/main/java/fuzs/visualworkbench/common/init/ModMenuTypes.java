package fuzs.visualworkbench.common.init;

import fuzs.visualworkbench.common.world.inventory.VisualCraftingMenu;
import net.minecraft.core.Holder;
import net.minecraft.world.inventory.MenuType;

public class ModMenuTypes {
    public static final Holder.Reference<MenuType<VisualCraftingMenu>> CRAFTING_MENU_TYPE = ModRegistry.REGISTRIES.registerMenuType(
            "crafting",
            VisualCraftingMenu::new);

    public static void bootstrap() {
        // NO-OP
    }
}
