package com.mcxhuang.more_coal.datagen;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.block.ModBlocks;
import com.mcxhuang.more_coal.item.CoalType;
import com.mcxhuang.more_coal.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.concurrent.CompletableFuture;

/**
 * Pre-1.21.2 recipe provider API (PackOutput + lookup constructor and
 * buildRecipes(RecipeOutput)).
 */
public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        for (CoalType type : CoalType.values()) {
            Item ingredient = type.getIngredient();

            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.getCoal(type).get(), 4)
                    .pattern(" # ")
                    .pattern("#X#")
                    .pattern(" # ")
                    .define('#', Items.COAL)
                    .define('X', ingredient)
                    .unlockedBy("has_" + type.getName().replace("_coal", ""), has(ingredient))
                    .save(output, id(type.getName() + "_from_ingredient"));

            Item mineralBlock = getMineralBlock(type);
            if (mineralBlock != null) {
                ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.getCoalBlock(type).get(), 4)
                        .pattern(" # ")
                        .pattern("#X#")
                        .pattern(" # ")
                        .define('#', Items.COAL_BLOCK)
                        .define('X', mineralBlock)
                        .unlockedBy("has_coal_block", has(Items.COAL_BLOCK))
                        .save(output, id(type.getName().replace("_coal", "_coal_block") + "_from_mineral"));
            }

            ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.getCoalBlock(type).get())
                    .pattern("###")
                    .pattern("###")
                    .pattern("###")
                    .define('#', ModItems.getCoal(type).get())
                    .unlockedBy("has_" + type.getName(), has(ModItems.getCoal(type).get()))
                    .save(output, id(type.getName() + "_block_from_coal"));

            ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.getCoal(type).get(), 9)
                    .requires(ModBlocks.getCoalBlock(type).get())
                    .unlockedBy("has_" + type.getName() + "_block", has(ModBlocks.getCoalBlock(type).get()))
                    .save(output, id(type.getName() + "_coal_from_block"));
        }

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.BIG_TORCH.get())
                .pattern("C")
                .pattern("L")
                .pattern("L")
                .define('C', Items.COAL_BLOCK)
                .define('L', ItemTags.LOGS)
                .unlockedBy("has_coal_block", has(Items.COAL_BLOCK))
                .save(output, id("big_torch_recipe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.SUPER_TORCH.get())
                .pattern("###")
                .pattern("#B#")
                .pattern("###")
                .define('#', Items.COAL_BLOCK)
                .define('B', ModItems.BIG_TORCH)
                .unlockedBy("has_big_torch", has(ModItems.BIG_TORCH))
                .save(output, id("super_torch_recipe"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLINT_BLOCK.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', Items.FLINT)
                .unlockedBy("has_flint", has(Items.FLINT))
                .save(output, id("flint_block_from_flint"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.FLINT, 9)
                .requires(ModBlocks.FLINT_BLOCK.get())
                .unlockedBy("has_flint_block", has(ModBlocks.FLINT_BLOCK.get()))
                .save(output, id("flint_from_flint_block"));

        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NETHER_STAR_BLOCK.get())
                .pattern("###")
                .pattern("###")
                .pattern("###")
                .define('#', Items.NETHER_STAR)
                .unlockedBy("has_nether_star", has(Items.NETHER_STAR))
                .save(output, id("nether_star_block_from_nether_star"));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.NETHER_STAR, 9)
                .requires(ModBlocks.NETHER_STAR_BLOCK.get())
                .unlockedBy("has_nether_star_block", has(ModBlocks.NETHER_STAR_BLOCK.get()))
                .save(output, id("nether_star_from_nether_star_block"));
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, path);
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
}
