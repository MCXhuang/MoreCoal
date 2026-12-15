package com.mcxhuang.more_coal.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;



public enum CoalType {
    FLINT("flint_coal", 2000, Items.FLINT),
    IRON("iron_coal", 2400, Items.IRON_INGOT),
    COPPER("copper_coal", 2400, Items.COPPER_INGOT),
    LAPIS("lapis_coal", 2400, Items.LAPIS_LAZULI),
    QUARTZ("quartz_coal", 2400, Items.QUARTZ),
    REDSTONE("redstone_coal", 3200, Items.REDSTONE),
    GOLD("gold_coal", 4800, Items.GOLD_INGOT),
    EMERALD("emerald_coal", 9600, Items.EMERALD),
    DIAMOND("diamond_coal", 12800, Items.DIAMOND),
    NETHERITE("netherite_coal", 25600, Items.NETHERITE_INGOT),
    NETHER_STAR("nether_star_coal", 51200, Items.NETHER_STAR);

    private final String name;
    private final int burnTime;
    private final Item ingredient;

    CoalType(String name, int burnTime, Item ingredient) {
        this.name = name;
        this.burnTime = burnTime;
        this.ingredient = ingredient;
    }

    public String getName() {
        return name;
    }

    public int getBurnTime() {
        return burnTime;
    }

    public Item getIngredient() {
        return ingredient;
    }
}