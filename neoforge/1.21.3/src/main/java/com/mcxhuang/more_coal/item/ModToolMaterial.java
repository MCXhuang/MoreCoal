package com.mcxhuang.more_coal.item;

import com.mcxhuang.more_coal.MoreCoal;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class ModToolMaterial {
    public static final TagKey<Item> TORCH_REPAIR_MATERIALS = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath(MoreCoal.MOD_ID, "torch_repair_materials"));

    public static final ToolMaterial BIG_TORCH = new ToolMaterial(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL,
            64,
            2.0F,
            0.0F,
            16,
            TORCH_REPAIR_MATERIALS
    );

    public static final ToolMaterial SUPER_TORCH = new ToolMaterial(
            BlockTags.INCORRECT_FOR_WOODEN_TOOL,
            256,
            2.0F,
            2.0F,
            16,
            TORCH_REPAIR_MATERIALS
    );
}
