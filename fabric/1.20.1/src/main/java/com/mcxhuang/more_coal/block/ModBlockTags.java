package com.mcxhuang.more_coal.block;

import com.mcxhuang.more_coal.MoreCoal;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public final class ModBlockTags {
    public static final TagKey<Block> NEEDS_NETHERITE_TOOL = TagKey.create(Registries.BLOCK,
            new ResourceLocation(MoreCoal.MOD_ID, "needs_netherite_tool"));

    private ModBlockTags() {
    }
}
