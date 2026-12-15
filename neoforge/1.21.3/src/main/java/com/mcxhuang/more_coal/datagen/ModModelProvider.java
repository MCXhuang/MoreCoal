package com.mcxhuang.more_coal.datagen;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.block.ModBlocks;
import com.mcxhuang.more_coal.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

/**
 * Pre-1.21.4 model data generation. Newer versions use the vanilla
 * {@code net.minecraft.client.data.models.ModelProvider} instead.
 */
public class ModModelProvider extends BlockStateProvider {
    public ModModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, MoreCoal.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        ModBlocks.COAL_BLOCKS.values().forEach(block ->
                simpleBlockWithItem(block.get(), cubeAll(block.get())));
        simpleBlockWithItem(ModBlocks.FLINT_BLOCK.get(), cubeAll(ModBlocks.FLINT_BLOCK.get()));
        simpleBlockWithItem(ModBlocks.NETHER_STAR_BLOCK.get(), cubeAll(ModBlocks.NETHER_STAR_BLOCK.get()));

        ModItems.COAL_ITEMS.values().forEach(item ->
                itemModels().basicItem(item.get()));
        itemModels().basicItem(ModItems.BIG_TORCH.get());
        itemModels().basicItem(ModItems.SUPER_TORCH.get());
    }
}
