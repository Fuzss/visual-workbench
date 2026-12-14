package fuzs.visualworkbench.common;

import fuzs.puzzleslib.common.api.config.v3.ConfigHolder;
import fuzs.puzzleslib.common.api.core.v1.ModConstructor;
import fuzs.puzzleslib.common.api.event.v1.AddBlockEntityTypeBlocksCallback;
import fuzs.puzzleslib.common.api.event.v1.RegistryEntryAddedCallback;
import fuzs.puzzleslib.common.api.event.v1.core.EventPhase;
import fuzs.puzzleslib.common.api.event.v1.entity.player.PlayerInteractEvents;
import fuzs.puzzleslib.common.api.event.v1.server.ServerResourcesLoadCallback;
import fuzs.visualworkbench.common.config.ClientConfig;
import fuzs.visualworkbench.common.config.ServerConfig;
import fuzs.visualworkbench.common.handler.BlockConversionHandler;
import fuzs.visualworkbench.common.init.ModBlockEntityTypes;
import fuzs.visualworkbench.common.init.ModRegistry;
import fuzs.visualworkbench.common.init.ModTags;
import fuzs.visualworkbench.common.world.level.block.CraftingTableWithInventoryBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CraftingTableBlock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Predicate;

public class VisualWorkbench implements ModConstructor {
    public static final String MOD_ID = "visualworkbench";
    public static final String MOD_NAME = "Visual Workbench";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public static final ConfigHolder CONFIG = ConfigHolder.builder(MOD_ID)
            .client(ClientConfig.class)
            .server(ServerConfig.class);
    public static final Predicate<Block> BLOCK_PREDICATE = (Block block) -> {
        return block instanceof CraftingTableBlock && !(block instanceof CraftingTableWithInventoryBlock);
    };

    @Override
    public void onConstructMod() {
        ModRegistry.bootstrap();
        registerEventHandlers();
    }

    private static void registerEventHandlers() {
        RegistryEntryAddedCallback.registryEntryAdded(Registries.BLOCK)
                .register(BlockConversionHandler.onRegistryEntryAdded(BLOCK_PREDICATE,
                        CraftingTableWithInventoryBlock::new,
                        MOD_ID));
        AddBlockEntityTypeBlocksCallback.EVENT.register(BlockConversionHandler.onAddBlockEntityTypeBlocks(ModBlockEntityTypes.CRAFTING_TABLE_BLOCK_ENTITY_TYPE));
        PlayerInteractEvents.USE_BLOCK.register(BlockConversionHandler.onUseBlock(ModTags.Blocks.UNALTERED_WORKBENCHES_BLOCK_TAG,
                null,
                () -> CONFIG.get(ServerConfig.class).convertVanillaWorkbenchWhenInteracting));
        ServerResourcesLoadCallback.EVENT.register(EventPhase.FIRST,
                BlockConversionHandler.onServerResourcesLoad(ModTags.Blocks.UNALTERED_WORKBENCHES_BLOCK_TAG,
                        BLOCK_PREDICATE)::accept);
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
