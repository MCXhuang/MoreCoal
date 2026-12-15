package com.mcxhuang.more_coal.item;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.block.ModBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwingAnimationType;
import net.minecraft.world.item.component.SwingAnimation;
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
            ResourceKey<Item> coalKey = itemKey(type.getName());
            Item coal = new Item(new Item.Properties().setId(coalKey));
            COAL_ITEMS.put(type, Registry.register(BuiltInRegistries.ITEM, coalKey, coal));

            String blockItemName = type.getName().replace("_coal", "_coal_block");
            ResourceKey<Item> blockItemKey = itemKey(blockItemName);
            Block block = ModBlocks.getCoalBlock(type);
            Item blockItem = new BlockItem(block,
                    new Item.Properties().setId(blockItemKey).useBlockDescriptionPrefix());
            COAL_BLOCK_ITEMS.put(type, Registry.register(BuiltInRegistries.ITEM, blockItemKey, blockItem));
        }

        ResourceKey<Item> flintKey = itemKey("flint_block");
        FLINT_BLOCK_ITEM = Registry.register(BuiltInRegistries.ITEM, flintKey,
                new BlockItem(ModBlocks.FLINT_BLOCK,
                        new Item.Properties().setId(flintKey).useBlockDescriptionPrefix()));

        ResourceKey<Item> netherStarKey = itemKey("nether_star_block");
        NETHER_STAR_BLOCK_ITEM = Registry.register(BuiltInRegistries.ITEM, netherStarKey,
                new BlockItem(ModBlocks.NETHER_STAR_BLOCK,
                        new Item.Properties().setId(netherStarKey).useBlockDescriptionPrefix()));

        ResourceKey<Item> bigTorchKey = itemKey("big_torch");
        BIG_TORCH = Registry.register(BuiltInRegistries.ITEM, bigTorchKey, new TorchItem(
                new Item.Properties()
                        .setId(bigTorchKey)
                        .sword(ModToolMaterial.BIG_TORCH, 3.0F, -2.4F)
                        .component(DataComponents.SWING_ANIMATION,
                                new SwingAnimation(SwingAnimationType.WHACK, 5)),
                4));

        ResourceKey<Item> superTorchKey = itemKey("super_torch");
        SUPER_TORCH = Registry.register(BuiltInRegistries.ITEM, superTorchKey, new TorchItem(
                new Item.Properties()
                        .setId(superTorchKey)
                        .sword(ModToolMaterial.SUPER_TORCH, 3.0F, -2.4F)
                        .component(DataComponents.SWING_ANIMATION,
                                new SwingAnimation(SwingAnimationType.WHACK, 5)),
                8));
    }

    public static Item getCoal(CoalType type) {
        return COAL_ITEMS.get(type);
    }

    public static Item getCoalBlockItem(CoalType type) {
        return COAL_BLOCK_ITEMS.get(type);
    }

    private static ResourceKey<Item> itemKey(String name) {
        return ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MoreCoal.MOD_ID, name));
    }

    private ModItems() {
    }
}
