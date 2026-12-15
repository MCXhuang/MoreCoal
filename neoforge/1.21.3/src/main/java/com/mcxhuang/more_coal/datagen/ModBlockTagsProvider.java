package com.mcxhuang.more_coal.datagen;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.block.ModBlocks;
import com.mcxhuang.more_coal.item.CoalType;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;


public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                                ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, MoreCoal.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        // 所有方块需要镐挖掘（可挖掘标签）
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.FLINT_BLOCK.get())
                .add(ModBlocks.NETHER_STAR_BLOCK.get());
        ModBlocks.COAL_BLOCKS.values().forEach(block ->
                this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(block.get())
        );

        // 挖掘等级（根据需求）
        // 石镐：燧石块、燧石煤炭块、铁煤炭块、青金石煤炭块、石英煤炭块、铜煤炭块
        this.tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.FLINT_BLOCK.get())
                .add(ModBlocks.COAL_BLOCKS.get(CoalType.FLINT).get())
                .add(ModBlocks.COAL_BLOCKS.get(CoalType.IRON).get())
                .add(ModBlocks.COAL_BLOCKS.get(CoalType.LAPIS).get())
                .add(ModBlocks.COAL_BLOCKS.get(CoalType.QUARTZ).get())
                .add(ModBlocks.COAL_BLOCKS.get(CoalType.COPPER).get());


        // 铁镐：红石煤炭块、金煤炭块、绿宝石煤炭块、钻石煤炭块
        this.tag(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.COAL_BLOCKS.get(CoalType.REDSTONE).get())
                .add(ModBlocks.COAL_BLOCKS.get(CoalType.GOLD).get())
                .add(ModBlocks.COAL_BLOCKS.get(CoalType.EMERALD).get())
                .add(ModBlocks.COAL_BLOCKS.get(CoalType.DIAMOND).get());

        // 钻石镐：下界合金煤炭块
        this.tag(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.COAL_BLOCKS.get(CoalType.NETHERITE).get());

        // 下界合金镐：下界之星煤炭块、下界之星块
        this.tag(Tags.Blocks.NEEDS_NETHERITE_TOOL)
                .add(ModBlocks.COAL_BLOCKS.get(CoalType.NETHER_STAR).get())
                .add(ModBlocks.NETHER_STAR_BLOCK.get());
    }
}
