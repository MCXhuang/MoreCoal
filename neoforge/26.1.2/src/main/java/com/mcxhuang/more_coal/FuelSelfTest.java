package com.mcxhuang.more_coal;

import com.mcxhuang.more_coal.item.CoalType;
import com.mcxhuang.more_coal.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;

final class FuelSelfTest {
    private static final int FURNACE_TICKS = 20200;
    private static final int FAST_FURNACE_TICKS = 10300;

    private FuelSelfTest() {
    }

    static String run(ServerLevel level) {
        Item fuel = ModItems.COAL_BLOCK_ITEMS.get(CoalType.FLINT).get();
        int furnace = simulate(level, new BlockPos(0, 250, 0), Blocks.FURNACE, Items.RAW_IRON, fuel, FURNACE_TICKS);
        int blastFurnace = simulate(level, new BlockPos(3, 250, 0), Blocks.BLAST_FURNACE, Items.RAW_IRON, fuel, FAST_FURNACE_TICKS);
        int smoker = simulate(level, new BlockPos(6, 250, 0), Blocks.SMOKER, Items.BEEF, fuel, FAST_FURNACE_TICKS);
        boolean ok = furnace == 100 && blastFurnace == 100 && smoker == 100;
        return "furnace=" + furnace + " blast_furnace=" + blastFurnace + " smoker=" + smoker
                + " result=" + (ok ? "OK" : "FAIL");
    }

    private static int simulate(ServerLevel level, BlockPos pos, Block block, Item input, Item fuel, int ticks) {
        level.setBlock(pos, block.defaultBlockState(), 3);
        if (!(level.getBlockEntity(pos) instanceof AbstractFurnaceBlockEntity furnace)) {
            return -1;
        }
        furnace.setItem(0, new ItemStack(input, 64));
        furnace.setItem(1, new ItemStack(fuel));
        int produced = 0;
        for (int i = 0; i < ticks; i++) {
            AbstractFurnaceBlockEntity.serverTick(level, pos, level.getBlockState(pos), furnace);
            ItemStack output = furnace.getItem(2);
            if (!output.isEmpty()) {
                produced += output.getCount();
                furnace.setItem(2, ItemStack.EMPTY);
            }
            if (furnace.getItem(0).isEmpty()) {
                furnace.setItem(0, new ItemStack(input, 64));
            }
        }
        level.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
        return produced;
    }
}
