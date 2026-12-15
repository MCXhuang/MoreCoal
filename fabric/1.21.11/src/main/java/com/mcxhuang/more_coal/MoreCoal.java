package com.mcxhuang.more_coal;

import com.mcxhuang.more_coal.block.ModBlocks;
import com.mcxhuang.more_coal.events.TorchFireHandler;
import com.mcxhuang.more_coal.item.CoalType;
import com.mcxhuang.more_coal.item.ModCreativeTabs;
import com.mcxhuang.more_coal.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.registry.FuelRegistryEvents;
import net.minecraft.server.MinecraftServer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MoreCoal implements ModInitializer {
    public static final String MOD_ID = "more_coal";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModBlocks.register();
        ModItems.register();
        ModCreativeTabs.register();

        FuelRegistryEvents.BUILD.register((builder, context) -> {
            for (CoalType type : CoalType.values()) {
                builder.add(ModItems.getCoal(type), type.getBurnTime());
                builder.add(ModItems.getCoalBlockItem(type), type.getBurnTime() * 10);
            }
        });

        TorchFireHandler.register();
        if (Boolean.getBoolean("more_coal.selftest")) {
            ServerLifecycleEvents.SERVER_STARTED.register(MoreCoal::selfTest);
        }
        LOGGER.info("More Coal initialized");
    }

    private static void selfTest(MinecraftServer server) {
        long recipes = server.getRecipeManager().getRecipes().stream()
                .filter(holder -> holder.id().identifier().getNamespace().equals(MOD_ID))
                .count();
        boolean ok = recipes == 50
                && ModBlocks.FLINT_BLOCK != null
                && ModBlocks.NETHER_STAR_BLOCK != null
                && ModItems.BIG_TORCH != null
                && ModItems.SUPER_TORCH != null;
        LOGGER.info("MORE_COAL_SELFTEST recipes={} result={}", recipes, ok ? "OK" : "FAIL");
        LOGGER.info("MORE_COAL_FUEL_SELFTEST {}", FuelSelfTest.run(server.overworld()));
        server.halt(false);
    }
}
