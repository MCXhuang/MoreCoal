package com.mcxhuang.more_coal.datagen;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.block.ModBlocks;
import com.mcxhuang.more_coal.item.CoalType;
import com.mcxhuang.more_coal.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    @Override
    protected void buildRecipes() {
        var itemLookup = this.registries.lookupOrThrow(Registries.ITEM);

        for (CoalType type : CoalType.values()) {
            Item ingredient = type.getIngredient();

            // 中心为原料，四周为原版煤炭
            ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.MISC, ModItems.getCoal(type).get(),4)
                    .pattern(" # ")
                    .pattern("#X#")
                    .pattern(" # ")
                    .define('#', Items.COAL)
                    .define('X', ingredient)
                    .unlockedBy("has_" + type.getName().replace("_coal", ""), has(ingredient))
                    .save(output, MoreCoal.MOD_ID + ":" + type.getName() + "_from_ingredient");

            // 中间矿物块，四周原版煤炭块 → 对应的模组煤炭块
            Item mineralBlock = getMineralBlock(type);
            if (mineralBlock != null) {
                ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.BUILDING_BLOCKS, ModBlocks.getCoalBlock(type).get(),4)
                        .pattern(" # ")
                        .pattern("#X#")
                        .pattern(" # ")
                        .define('#', Items.COAL_BLOCK)
                        .define('X', mineralBlock)
                        .unlockedBy("has_coal_block", has(Items.COAL_BLOCK))
                        .save(output, MoreCoal.MOD_ID + ":" + type.getName().replace("_coal", "_coal_block") + "_from_mineral");
            }

            // 煤炭块配方（9个煤炭合成块）
            ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.BUILDING_BLOCKS, ModBlocks.getCoalBlock(type).get())
                    .pattern("###")
                    .pattern("###")
                    .pattern("###")
                    .define('#', ModItems.getCoal(type).get())
                    .unlockedBy("has_" + type.getName(), has(ModItems.getCoal(type).get()))
                    .save(output, MoreCoal.MOD_ID + ":" + type.getName() + "_block_from_coal");

            // 煤炭块分解配方（1个块分解为9个煤炭）
            ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.MISC, ModItems.getCoal(type).get(), 9)
                    .requires(ModBlocks.getCoalBlock(type).get())
                    .unlockedBy("has_" + type.getName() + "_block", has(ModBlocks.getCoalBlock(type).get()))
                    .save(output, MoreCoal.MOD_ID + ":" + type.getName() + "_coal_from_block");
        }

        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.TOOLS, ModItems.BIG_TORCH.get())
                .pattern("C")
                .pattern("L")
                .pattern("L")
                .define('C', Items.COAL_BLOCK)
                .define('L', ItemTags.LOGS)
                .unlockedBy("has_coal_block", has(Items.COAL_BLOCK))
                .save(output,"more_coal:big_torch_recipe");

        // SUPER_TORCH 配方
        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.TOOLS, ModItems.SUPER_TORCH.get())
                .pattern("###")
                .pattern("#B#")
                .pattern("###")
                .define('#', Items.COAL_BLOCK)
                .define('B', ModItems.BIG_TORCH)
                .unlockedBy("has_big_torch", has(ModItems.BIG_TORCH))
                .save(output,"more_coal:super_torch_recipe");
        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLINT_BLOCK)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#',Items.FLINT)
                .unlockedBy("has_flint", has(Items.FLINT))
                .save(output,"more_coal:flint_block_from_flint");
        ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.MISC, Items.FLINT, 9)
                .requires(ModBlocks.FLINT_BLOCK.get())
                .unlockedBy("has_flint_block", has(ModBlocks.FLINT_BLOCK.get()))
                .save(output,"more_coal:flint_from_flint_block");
        ShapedRecipeBuilder.shaped(itemLookup, RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHER_STAR_BLOCK)
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#',Items.NETHER_STAR)
                .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
                .save(output,"more_coal:nether_star_block_from_nether_star");
        ShapelessRecipeBuilder.shapeless(itemLookup, RecipeCategory.MISC, Items.NETHER_STAR, 9)
                .requires(ModBlocks.NETHER_STAR_BLOCK.get())
                .unlockedBy("has_nether_star_block", has(ModBlocks.NETHER_STAR_BLOCK.get()))
                .save(output,"more_coal:nether_star_from_nether_star_block");
    }

    private static Item getMineralBlock(CoalType type) {
        return switch (type) {
            case FLINT       -> ModItems.FLINT_BLOCK_ITEM.get();
            case IRON        -> Items.IRON_BLOCK;
            case COPPER      -> Items.COPPER_BLOCK;
            case LAPIS       -> Items.LAPIS_BLOCK;
            case QUARTZ      -> Items.QUARTZ_BLOCK;
            case REDSTONE    -> Items.REDSTONE_BLOCK;
            case GOLD        -> Items.GOLD_BLOCK;
            case EMERALD     -> Items.EMERALD_BLOCK;
            case DIAMOND     -> Items.DIAMOND_BLOCK;
            case NETHERITE   -> Items.NETHERITE_BLOCK;
            case NETHER_STAR -> ModItems.NETHER_STAR_BLOCK_ITEM.get();
        };
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "MoreCoal Recipes";
        }
    }
}
