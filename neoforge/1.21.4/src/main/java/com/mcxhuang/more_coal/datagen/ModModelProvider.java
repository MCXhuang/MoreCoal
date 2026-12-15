package com.mcxhuang.more_coal.datagen;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.block.ModBlocks;
import com.mcxhuang.more_coal.item.CoalType;
import com.mcxhuang.more_coal.item.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

import net.minecraft.world.item.alchemy.Potion;

public class ModModelProvider extends ModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, MoreCoal.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        // 通过 get() 获取 Block 对象
        ModBlocks.COAL_BLOCKS.values().forEach(block ->
                blockModels.createTrivialCube(block.get())
        );

        blockModels.createTrivialCube(ModBlocks.FLINT_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.NETHER_STAR_BLOCK.get());

        // 物品模型：煤炭物品使用 flat 模型
        ModItems.COAL_ITEMS.values().forEach(item ->
                itemModels.generateFlatItem(item.get(), ModelTemplates.FLAT_ITEM)
        );
        itemModels.generateFlatItem(ModItems.BIG_TORCH.get(),ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.SUPER_TORCH.get(),ModelTemplates.FLAT_ITEM);
    }
}