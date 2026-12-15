package com.mcxhuang.more_coal.item;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.block.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModItems {
    public static final Map<CoalType, Item> COAL_ITEMS = new LinkedHashMap<>();
    public static final Map<CoalType, Item> COAL_BLOCK_ITEMS = new LinkedHashMap<>();
    public static Item FLINT_BLOCK_ITEM;
    public static Item NETHER_STAR_BLOCK_ITEM;
    public static TorchItem BIG_TORCH;
    public static TorchItem SUPER_TORCH;

    public static void register() {
        for (CoalType type : CoalType.values()) {
            COAL_ITEMS.put(type, Registry.register(Registry.ITEM,
                    new ResourceLocation(MoreCoal.MOD_ID, type.getName()),
                    new Item(new Item.Properties().tab(ModCreativeTabs.MORE_COAL_TAB))));

            String blockItemName = type.getName().replace("_coal", "_coal_block");
            COAL_BLOCK_ITEMS.put(type, Registry.register(Registry.ITEM,
                    new ResourceLocation(MoreCoal.MOD_ID, blockItemName),
                    new BlockItem(ModBlocks.getCoalBlock(type),
                            new Item.Properties().tab(ModCreativeTabs.MORE_COAL_TAB))));
        }

        FLINT_BLOCK_ITEM = Registry.register(Registry.ITEM,
                new ResourceLocation(MoreCoal.MOD_ID, "flint_block"),
                new BlockItem(ModBlocks.FLINT_BLOCK,
                        new Item.Properties().tab(ModCreativeTabs.MORE_COAL_TAB)));

        NETHER_STAR_BLOCK_ITEM = Registry.register(Registry.ITEM,
                new ResourceLocation(MoreCoal.MOD_ID, "nether_star_block"),
                new BlockItem(ModBlocks.NETHER_STAR_BLOCK,
                        new Item.Properties().tab(ModCreativeTabs.MORE_COAL_TAB)));

        BIG_TORCH = Registry.register(Registry.ITEM,
                new ResourceLocation(MoreCoal.MOD_ID, "big_torch"),
                new TorchItem(ModToolMaterial.BIG_TORCH,
                        new Item.Properties().tab(ModCreativeTabs.MORE_COAL_TAB), 4));

        SUPER_TORCH = Registry.register(Registry.ITEM,
                new ResourceLocation(MoreCoal.MOD_ID, "super_torch"),
                new TorchItem(ModToolMaterial.SUPER_TORCH,
                        new Item.Properties().tab(ModCreativeTabs.MORE_COAL_TAB), 8));
    }

    public static Item getCoal(CoalType type) {
        return COAL_ITEMS.get(type);
    }

    public static Item getCoalBlockItem(CoalType type) {
        return COAL_BLOCK_ITEMS.get(type);
    }

    private ModItems() {
    }
}
