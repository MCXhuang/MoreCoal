package com.mcxhuang.more_coal.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ToolMaterial;

public class ModToolMaterial {
    public static final ToolMaterial BIG_TORCH = new ToolMaterial(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL,
            64,
            2.0F,
            0.0F,
            16,
            // 1.21.2 datagen cannot validate unbound mod tags at registry init;
            // ModItems overrides REPAIRABLE with a direct torch item.
            ItemTags.COALS
    );

    public static final ToolMaterial SUPER_TORCH = new ToolMaterial(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL,
            256,
            2.0F,
            2.0F,
            16,
            ItemTags.COALS
    );
}
