package com.mcxhuang.more_coal.item;

import com.mcxhuang.more_coal.MoreCoal;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;



public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MoreCoal.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MORE_COAL_TAB =
            TABS.register("more_coal_tab", () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.more_coal"))
                    .icon(() -> new ItemStack(ModItems.getCoal(CoalType.IRON).get()))
                    .displayItems((params, output) -> {
                        // 添加所有煤炭物品
                        ModItems.COAL_ITEMS.values().forEach(item -> output.accept(item.get()));
                        // 添加所有煤炭块物品 (BlockItem)
                        ModItems.COAL_BLOCK_ITEMS.values().forEach(item -> output.accept(item.get()));

                        // 添加其他独立方块（例如燧石块、下界之星块）
                        output.accept(ModItems.FLINT_BLOCK_ITEM.get());
                        output.accept(ModItems.NETHER_STAR_BLOCK_ITEM.get());
                        output.accept(ModItems.BIG_TORCH.get());
                        output.accept(ModItems.SUPER_TORCH.get());
                    })
                    .build());

    private ModCreativeTabs() {
    }
}
