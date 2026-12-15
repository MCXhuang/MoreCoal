package com.mcxhuang.more_coal.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;

import java.util.List;

public class TorchItem extends SwordItem {
    private final int extraFireTicks;

    public TorchItem(Tier tier, Properties properties, int extraFireSeconds) {
        super(tier, 3, -2.4F, properties);
        this.extraFireTicks = extraFireSeconds * 20;
    }

    public int getExtraFireTicks() {
        return extraFireTicks;
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltipAdder,
                                TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltipAdder, flag);
        tooltipAdder.add(new TranslatableComponent("tooltip.more_coal.fire_tool.burn", extraFireTicks / 20)
                .withStyle(ChatFormatting.GRAY));
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) {
            return super.useOn(context);
        }

        BlockHitResult hitResult = new BlockHitResult(
                context.getClickLocation(),
                context.getClickedFace(),
                context.getClickedPos(),
                context.isInside()
        );

        ItemStack torchStack = context.getItemInHand().copy();
        torchStack.setCount(1);
        UseOnContext tempContext = new UseOnContext(
                context.getLevel(), player, context.getHand(), torchStack, hitResult) {
        };

        InteractionResult result = Items.TORCH.useOn(tempContext);

        if (result.consumesAction() && !player.isCreative()) {
            EquipmentSlot slot = context.getHand() == InteractionHand.MAIN_HAND
                    ? EquipmentSlot.MAINHAND
                    : EquipmentSlot.OFFHAND;
            context.getItemInHand().hurtAndBreak(1, player, entity -> entity.broadcastBreakEvent(slot));
        }

        return result;
    }
}
