package com.mcxhuang.more_coal.item;

import com.mcxhuang.more_coal.MoreCoal;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeTabs {
    public static CreativeModeTab MORE_COAL_TAB;

    public static void register() {
        ResourceKey<CreativeModeTab> key = ResourceKey.create(Registries.CREATIVE_MODE_TAB,
                Identifier.fromNamespaceAndPath(MoreCoal.MOD_ID, "more_coal_tab"));
        MORE_COAL_TAB = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, key,
                FabricCreativeModeTab.builder()
                        .title(Component.translatable("itemGroup.more_coal"))
                        .icon(() -> new ItemStack(ModItems.getCoal(CoalType.IRON)))
                        .displayItems((params, output) -> {
                            ModItems.COAL_ITEMS.values().forEach(output::accept);
                            ModItems.COAL_BLOCK_ITEMS.values().forEach(output::accept);
                            output.accept(ModItems.FLINT_BLOCK_ITEM);
                            output.accept(ModItems.NETHER_STAR_BLOCK_ITEM);
                            output.accept(ModItems.BIG_TORCH);
                            output.accept(ModItems.SUPER_TORCH);
                        })
                        .build());
    }

    private ModCreativeTabs() {
    }
}
