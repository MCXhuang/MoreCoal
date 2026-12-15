package com.mcxhuang.more_coal.block;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.item.CoalType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModBlocks {
    public static final Map<CoalType, Block> COAL_BLOCKS = new LinkedHashMap<>();
    public static Block FLINT_BLOCK;
    public static Block NETHER_STAR_BLOCK;

    public static void register() {
        for (CoalType type : CoalType.values()) {
            String blockName = type.getName().replace("_coal", "_coal_block");
            ResourceKey<Block> key = blockKey(blockName);
            Block block = new Block(BlockBehaviour.Properties.of()
                    .setId(key)
                    .mapColor(MapColor.STONE)
                    .strength(5.0f, 6.0f)
                    .requiresCorrectToolForDrops());
            COAL_BLOCKS.put(type, Registry.register(BuiltInRegistries.BLOCK, key, block));
        }

        ResourceKey<Block> flintKey = blockKey("flint_block");
        FLINT_BLOCK = Registry.register(BuiltInRegistries.BLOCK, flintKey, new Block(
                BlockBehaviour.Properties.of()
                        .setId(flintKey)
                        .mapColor(MapColor.STONE)
                        .strength(3.0f, 6.0f)
                        .requiresCorrectToolForDrops()));

        ResourceKey<Block> netherStarKey = blockKey("nether_star_block");
        NETHER_STAR_BLOCK = Registry.register(BuiltInRegistries.BLOCK, netherStarKey, new Block(
                BlockBehaviour.Properties.of()
                        .setId(netherStarKey)
                        .mapColor(MapColor.STONE)
                        .strength(50.0f, 1200.0f)
                        .requiresCorrectToolForDrops()));
    }

    private static ResourceKey<Block> blockKey(String name) {
        return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MoreCoal.MOD_ID, name));
    }

    public static Block getCoalBlock(CoalType type) {
        return COAL_BLOCKS.get(type);
    }

    private ModBlocks() {
    }
}
