package com.mcxhuang.more_coal.block;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.item.CoalType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.LinkedHashMap;
import java.util.Map;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MoreCoal.MOD_ID);

    public static final Map<CoalType, DeferredBlock<Block>> COAL_BLOCKS = new LinkedHashMap<>();

    static {
        for (CoalType type : CoalType.values()) {
            String blockName = type.getName().replace("_coal", "_coal_block");
            // 使用 ResourceLocation.fromNamespaceAndPath 创建 ResourceLocation
            ResourceLocation id = ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, blockName);
            DeferredBlock<Block> block = BLOCKS.register(
                    blockName,
                    () -> new Block(
                            BlockBehaviour.Properties.of()
                                    .setId(ResourceKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, blockName)))
                                    .mapColor(MapColor.STONE)
                                    .strength(5.0f, 6.0f)
                                    .requiresCorrectToolForDrops()
                    )
            );
            COAL_BLOCKS.put(type, block);
        }
    }

    public static final DeferredBlock<Block> FLINT_BLOCK = BLOCKS.register(
            "flint_block",  // 注册名（资源路径）
            () -> new Block(
                    BlockBehaviour.Properties.of()
                            .setId(ResourceKey.create(Registries.BLOCK,
                                    ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "flint_block")))
                            .mapColor(MapColor.STONE)
                            .strength(3.0f, 6.0f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static final DeferredBlock<Block> NETHER_STAR_BLOCK = BLOCKS.register(
            "nether_star_block",  // 注册名（资源路径）
            () -> new Block(
                    BlockBehaviour.Properties.of()
                            .setId(ResourceKey.create(Registries.BLOCK,
                                    ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "nether_star_block")))
                            .mapColor(MapColor.STONE)
                            .strength(50.0f, 1200.0f)
                            .requiresCorrectToolForDrops()
            )
    );

    public static DeferredBlock<Block> getCoalBlock(CoalType type) {
        return COAL_BLOCKS.get(type);
    }

    private ModBlocks() {
    }
}
