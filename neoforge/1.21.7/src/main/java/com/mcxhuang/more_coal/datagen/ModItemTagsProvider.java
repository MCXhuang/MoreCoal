package com.mcxhuang.more_coal.datagen;

import com.mcxhuang.more_coal.MoreCoal;
import com.mcxhuang.more_coal.item.CoalType;
import com.mcxhuang.more_coal.item.ModItems;
import com.mcxhuang.more_coal.item.ModToolMaterial;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.ItemTagsProvider;



import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MoreCoal.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        for (CoalType type : CoalType.values()) {
            this.tag(ItemTags.COALS).add(ModItems.getCoal(type).get());
        }
        tag(ItemTags.SWORDS).add(ModItems.BIG_TORCH.get());
        tag(ItemTags.SWORDS).add(ModItems.SUPER_TORCH.get());
        tag(ModToolMaterial.TORCH_REPAIR_MATERIALS).add(Items.TORCH);
    }
}
