package com.mcxhuang.more_coal.datagen;

import com.mcxhuang.more_coal.MoreCoal;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.EventBusSubscriber.Bus;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = MoreCoal.MOD_ID, bus = Bus.MOD)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput output = gen.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();


        // 战利品表提供者
        gen.addProvider(true, new LootTableProvider(
                output,
                Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(
                        ModBlockLootSubProvider::new,
                        LootContextParamSets.BLOCK
                )),
                lookup
        ));


        // 注册配方提供者
        gen.addProvider(true, new ModRecipeProvider.Runner(output, lookup));


        // 注册模型提供者
        gen.addProvider(true, new ModModelProvider(output, existingFileHelper));

        // 注册方块标签提供者
        ModBlockTagsProvider blockTags = new ModBlockTagsProvider(output, lookup, existingFileHelper);
        gen.addProvider(true, blockTags);

        // 注册物品标签提供者（假设 ItemTagsProvider 只需要三个参数）
        gen.addProvider(true, new ModItemTagsProvider(output, lookup, blockTags.contentsGetter(), existingFileHelper));

        // 燃料燃烧时间（数据映射）
        gen.addProvider(true, new ModDataMapProvider(output, lookup));
    }

    private DataGenerators() {
    }
}
