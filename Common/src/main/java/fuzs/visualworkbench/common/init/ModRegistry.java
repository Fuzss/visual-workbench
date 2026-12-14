package fuzs.visualworkbench.common.init;

import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import fuzs.visualworkbench.common.VisualWorkbench;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(VisualWorkbench.MOD_ID);

    public static void bootstrap() {
        ModBlockEntityTypes.bootstrap();
        ModMenuTypes.bootstrap();
    }
}
