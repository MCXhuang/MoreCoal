package com.mcxhuang.more_coal.block;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.item.CoalType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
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
            Block block = new Block(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(5.0f, 6.0f)
                    .requiresCorrectToolForDrops());
            COAL_BLOCKS.put(type, Registry.register(BuiltInRegistries.BLOCK,
                    ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, blockName), block));
        }

        FLINT_BLOCK = Registry.register(BuiltInRegistries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "flint_block"),
                new Block(BlockBehaviour.Properties.of()
                        .mapColor(MapColor.STONE)
                        .strength(3.0f, 6.0f)
                        .requiresCorrectToolForDrops()));

        NETHER_STAR_BLOCK = Registry.register(BuiltInRegistries.BLOCK,
                ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "nether_star_block"),
                new Block(BlockBehaviour.Properties.of()
                        .mapColor(MapColor.STONE)
                        .strength(50.0f, 1200.0f)
                        .requiresCorrectToolForDrops()));
    }

    public static Block getCoalBlock(CoalType type) {
        return COAL_BLOCKS.get(type);
    }

    private ModBlocks() {
    }
}
