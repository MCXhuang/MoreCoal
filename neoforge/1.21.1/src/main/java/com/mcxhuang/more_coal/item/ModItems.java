package com.mcxhuang.more_coal.item;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.block.ModBlocks;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MoreCoal.MOD_ID);

    public static final Map<CoalType, DeferredItem<Item>> COAL_ITEMS = new LinkedHashMap<>();

    static {
        for (CoalType type : CoalType.values()) {
            DeferredItem<Item> item = ITEMS.registerItem(type.getName(),
                    properties -> new Item(properties));
            COAL_ITEMS.put(type, item);
        }
    }

    public static final Map<CoalType, DeferredItem<BlockItem>> COAL_BLOCK_ITEMS = new LinkedHashMap<>();

    static {
        for (CoalType type : CoalType.values()) {
            DeferredBlock<Block> block = ModBlocks.getCoalBlock(type);
            String blockItemName = type.getName().replace("_coal", "_coal_block");
            Item.Properties props = new Item.Properties();

            DeferredItem<BlockItem> blockItem = ITEMS.register(blockItemName,
                    () -> new BlockItem(block.get(), props));
            COAL_BLOCK_ITEMS.put(type, blockItem);
        }
    }

    public static final DeferredItem<BlockItem> FLINT_BLOCK_ITEM = ITEMS.register(
            "flint_block",
            () -> new BlockItem(
                    ModBlocks.FLINT_BLOCK.get(),
                    new Item.Properties()
            )
    );

    public static final DeferredItem<BlockItem> NETHER_STAR_BLOCK_ITEM = ITEMS.register(
            "nether_star_block",
            () -> new BlockItem(
                    ModBlocks.NETHER_STAR_BLOCK.get(),
                    new Item.Properties()
            )
    );

    public static final DeferredItem<Item> BIG_TORCH = ITEMS.registerItem(
            "big_torch",
            props -> new TorchItem(ModToolMaterial.BIG_TORCH, props, 4)
    );

    public static final DeferredItem<Item> SUPER_TORCH = ITEMS.registerItem(
            "super_torch",
            props -> new TorchItem(ModToolMaterial.SUPER_TORCH, props, 8)
    );

    public static DeferredItem<Item> getCoal(CoalType type) {
        return COAL_ITEMS.get(type);
    }

    private ModItems() {
    }
}
