package com.mcxhuang.more_coal.item;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.block.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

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
            Item coal = new Item(new Item.Properties());
            COAL_ITEMS.put(type, Registry.register(BuiltInRegistries.ITEM,
                    ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, type.getName()), coal));

            String blockItemName = type.getName().replace("_coal", "_coal_block");
            Block block = ModBlocks.getCoalBlock(type);
            COAL_BLOCK_ITEMS.put(type, Registry.register(BuiltInRegistries.ITEM,
                    ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, blockItemName),
                    new BlockItem(block, new Item.Properties())));
        }

        FLINT_BLOCK_ITEM = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "flint_block"),
                new BlockItem(ModBlocks.FLINT_BLOCK, new Item.Properties()));

        NETHER_STAR_BLOCK_ITEM = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "nether_star_block"),
                new BlockItem(ModBlocks.NETHER_STAR_BLOCK, new Item.Properties()));

        BIG_TORCH = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "big_torch"),
                new TorchItem(ModToolMaterial.BIG_TORCH, new Item.Properties(), 4));

        SUPER_TORCH = Registry.register(BuiltInRegistries.ITEM,
                ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "super_torch"),
                new TorchItem(ModToolMaterial.SUPER_TORCH, new Item.Properties(), 8));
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
