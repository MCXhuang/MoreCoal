package com.mcxhuang.more_coal.datagen;

import com.mcxhuang.more_coal.item.CoalType;
import com.mcxhuang.more_coal.item.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {
    public ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        var fuels = this.builder(NeoForgeDataMaps.FURNACE_FUELS);
        for (CoalType type : CoalType.values()) {
            fuels.add(ModItems.getCoal(type).getId(), new FurnaceFuel(type.getBurnTime()), false);
            fuels.add(ModItems.COAL_BLOCK_ITEMS.get(type).getId(),
                    new FurnaceFuel(type.getBurnTime() * 10), false);
        }
    }
}
