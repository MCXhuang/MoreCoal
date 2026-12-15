package com.mcxhuang.more_coal.item;

import com.mcxhuang.more_coal.MoreCoal;
import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeTabs {
    public static CreativeModeTab MORE_COAL_TAB;

    public static void register() {
        MORE_COAL_TAB = FabricItemGroupBuilder.create(new ResourceLocation(MoreCoal.MOD_ID, "more_coal_tab"))
                .icon(() -> new ItemStack(ModItems.getCoal(CoalType.IRON)))
                .appendItems(stacks -> {
                    ModItems.COAL_ITEMS.values().forEach(item -> stacks.add(new ItemStack(item)));
                    ModItems.COAL_BLOCK_ITEMS.values().forEach(item -> stacks.add(new ItemStack(item)));
                    stacks.add(new ItemStack(ModItems.FLINT_BLOCK_ITEM));
                    stacks.add(new ItemStack(ModItems.NETHER_STAR_BLOCK_ITEM));
                    stacks.add(new ItemStack(ModItems.BIG_TORCH));
                    stacks.add(new ItemStack(ModItems.SUPER_TORCH));
                })
                .build();
    }

    private ModCreativeTabs() {
    }
}
