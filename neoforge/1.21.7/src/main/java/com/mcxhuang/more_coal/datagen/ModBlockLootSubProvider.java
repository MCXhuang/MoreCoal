package com.mcxhuang.more_coal.datagen;

import com.mcxhuang.more_coal.block.ModBlocks;
import com.mcxhuang.more_coal.item.CoalType;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.Set;
import java.util.stream.Collectors;

public class ModBlockLootSubProvider extends BlockLootSubProvider {
    protected ModBlockLootSubProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        // 所有煤炭块掉落自身
        ModBlocks.COAL_BLOCKS.values().forEach(block -> this.dropSelf(block.get()));
        // 燧石块、下界之星块掉落自身
        this.dropSelf(ModBlocks.FLINT_BLOCK.get());
        this.dropSelf(ModBlocks.NETHER_STAR_BLOCK.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        // 返回所有已注册的方块，用于验证
        Set<Block> blocks = ModBlocks.COAL_BLOCKS.values().stream()
                .map(DeferredBlock::get)
                .collect(Collectors.toSet());
        blocks.add(ModBlocks.FLINT_BLOCK.get());
        blocks.add(ModBlocks.NETHER_STAR_BLOCK.get());
        return blocks;
    }
}