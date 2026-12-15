package com.mcxhuang.more_coal.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.phys.BlockHitResult;

import java.util.function.Consumer;

public class TorchItem extends Item {
    private final int extraFireTicks;

    public TorchItem(Properties properties, int extraFireSeconds) {
        super(properties);
        this.extraFireTicks = extraFireSeconds * 20;
    }

    public int getExtraFireTicks() {
        return extraFireTicks;
    }

    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay tooltipDisplay,
                                Consumer<Component> tooltipAdder, TooltipFlag flag) {
        super.appendHoverText(stack, context, tooltipDisplay, tooltipAdder, flag);
        tooltipAdder.accept(Component.translatable("tooltip.more_coal.fire_tool.burn", extraFireTicks / 20)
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

        // 用当前火把的 1 个拷贝走原版火把的放置逻辑：
        // 放置规则、方块和音效都与原版火把一致；被消耗的是拷贝，手持物品只扣 1 点耐久。
        ItemStack torchStack = context.getItemInHand().copy();
        torchStack.setCount(1);
        UseOnContext tempContext = new UseOnContext(
                context.getLevel(),
                player,
                context.getHand(),
                torchStack,
                hitResult
        );

        // 3. 委托给原版火把的 useOn
        InteractionResult result = Items.TORCH.useOn(tempContext);

        // 4. 放置成功则消耗一点耐久（创造模式除外）
        if (result.consumesAction() && !player.isCreative()) {
            EquipmentSlot slot = context.getHand() == InteractionHand.MAIN_HAND
                    ? EquipmentSlot.MAINHAND
                    : EquipmentSlot.OFFHAND;
            context.getItemInHand().hurtAndBreak(1, player, slot);
        }

        return result;
    }
}
