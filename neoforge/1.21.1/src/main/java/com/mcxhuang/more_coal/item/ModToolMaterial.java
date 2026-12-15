package com.mcxhuang.more_coal.item;

import com.mcxhuang.more_coal.MoreCoal;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

import java.util.function.Supplier;

/**
 * 1.21 / 1.21.1 use Tier (before ToolMaterial was introduced in 1.21.2).
 */
public enum ModToolMaterial implements Tier {
    BIG_TORCH(64, 2.0F, 0.0F, 16, ModToolMaterial::repairIngredient),
    SUPER_TORCH(256, 2.0F, 2.0F, 16, ModToolMaterial::repairIngredient);

    public static final TagKey<Item> TORCH_REPAIR_MATERIALS = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "torch_repair_materials"));

    private static Ingredient repairIngredient() {
        return Ingredient.of(TORCH_REPAIR_MATERIALS);
    }

    private final int uses;
    private final float speed;
    private final float attackDamageBonus;
    private final int enchantmentValue;
    private final Supplier<Ingredient> repairIngredient;

    ModToolMaterial(int uses, float speed, float attackDamageBonus, int enchantmentValue,
                    Supplier<Ingredient> repairIngredient) {
        this.uses = uses;
        this.speed = speed;
        this.attackDamageBonus = attackDamageBonus;
        this.enchantmentValue = enchantmentValue;
        this.repairIngredient = repairIngredient;
    }

    @Override
    public int getUses() {
        return uses;
    }

    @Override
    public float getSpeed() {
        return speed;
    }

    @Override
    public float getAttackDamageBonus() {
        return attackDamageBonus;
    }

    @Override
    public TagKey<Block> getIncorrectBlocksForDrops() {
        return BlockTags.INCORRECT_FOR_WOODEN_TOOL;
    }

    @Override
    public int getEnchantmentValue() {
        return enchantmentValue;
    }

    @Override
    public Ingredient getRepairIngredient() {
        return repairIngredient.get();
    }
}
