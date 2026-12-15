package com.mcxhuang.more_coal.mixin;

import com.mcxhuang.more_coal.block.ModBlockTags;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TieredItem;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin {
    @Inject(method = "hasCorrectToolForDrops", at = @At("HEAD"), cancellable = true)
    private void moreCoal$requireNetherite(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (!state.is(ModBlockTags.NEEDS_NETHERITE_TOOL)) {
            return;
        }
        Player player = (Player) (Object) this;
        ItemStack tool = player.getMainHandItem();
        boolean ok = tool.getItem() instanceof TieredItem tiered && tiered.getTier().getLevel() >= 4;
        cir.setReturnValue(ok);
    }
}
