package com.mcxhuang.more_coal;

import com.mcxhuang.more_coal.block.ModBlocks;
import com.mcxhuang.more_coal.events.TorchFireHandler;
import com.mcxhuang.more_coal.item.ModCreativeTabs;
import com.mcxhuang.more_coal.item.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;


@Mod(MoreCoal.MOD_ID)
public class MoreCoal {
    public static final String MOD_ID = "more_coal";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MoreCoal(IEventBus modEventBus, ModContainer modContainer) {
        // 注册 commonSetup 监听器
        modEventBus.addListener(this::commonSetup);

        // 注册物品和创造模式标签页的 DeferredRegister
        ModItems.ITEMS.register(modEventBus);
        ModBlocks.BLOCKS.register(modEventBus);
        ModCreativeTabs.TABS.register(modEventBus);

        // 火把命中后的火焰效果（含横扫）
        NeoForge.EVENT_BUS.register(new TorchFireHandler());
        if (Boolean.getBoolean("more_coal.selftest")) {
            NeoForge.EVENT_BUS.addListener(MoreCoal::selfTest);
        }

        // 注册配置
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("HELLO FROM COMMON SETUP");
        if (Config.LOG_DIRT_BLOCK.getAsBoolean()) {
            LOGGER.info("DIRT BLOCK >> {}", BuiltInRegistries.BLOCK.getKey(Blocks.DIRT));
        }
        LOGGER.info("{}{}", Config.MAGIC_NUMBER_INTRODUCTION.get(), Config.MAGIC_NUMBER.getAsInt());
        Config.ITEM_STRINGS.get().forEach(item -> LOGGER.info("ITEM >> {}", item));
    }

    private static void selfTest(ServerStartingEvent event) {
        long recipes = event.getServer().getRecipeManager().getRecipes().stream()
                .filter(holder -> holder.id().identifier().getNamespace().equals(MOD_ID))
                .count();
        boolean ok = recipes == 50
                && ModBlocks.FLINT_BLOCK.get() != null
                && ModBlocks.NETHER_STAR_BLOCK.get() != null
                && ModItems.BIG_TORCH.get() != null
                && ModItems.SUPER_TORCH.get() != null;
        var level = event.getServer().overworld();
        LOGGER.info("MORE_COAL_FUEL_SELFTEST {}", FuelSelfTest.run(level));
        LOGGER.info("MORE_COAL_SELFTEST recipes={} result={}", recipes, ok ? "OK" : "FAIL");
        event.getServer().halt(false);
    }


    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        LOGGER.info("HELLO from server starting");
    }
}
