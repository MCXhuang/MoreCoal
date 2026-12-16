package com.mcxhuang.more_coal.events;

import com.mcxhuang.more_coal.item.TorchItem;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

public class TorchFireHandler {

    @SubscribeEvent
    public void onLivingDamagePre(LivingDamageEvent.Pre event) {
        // 26.1.2 的 LivingDamageEvent.Post 已移到死亡与战利品结算之后。
        // 这里改用 actuallyHurt 内、扣血与死亡之前的 Pre，保证致命一击也能烤熟掉落物。
        // 与火焰附加的 damage_source_properties is_direct 条件一致
        if (!event.getSource().isDirect()) {
            return;
        }
        if (!(event.getEntity().level() instanceof ServerLevel serverLevel)) {
            return;
        }
        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) {
            return;
        }
        // 与火焰附加一致：攻击被盾牌完全挡住时不触发（此时 hurtServer 返回 false）
        if (event.getContainer().getBlockedDamage() > 0.0F && event.getNewDamage() <= 0.0F) {
            return;
        }
        ItemStack weapon = attacker.getWeaponItem();
        if (!(weapon.getItem() instanceof TorchItem torch)) {
            return;
        }

        // 与火焰附加一致：命中后点燃目标（包括致命一击与横扫的次要目标），遵循目标 BURNING_TIME 属性；
        // igniteForTicks 只延长不缩短燃烧时间，并清除冰冻状态。
        // 火焰附加 4 秒/级与火把自身的燃烧时间相加。
        Holder<Enchantment> fireAspect = serverLevel.registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT)
                .getOrThrow(Enchantments.FIRE_ASPECT);
        int ticks = weapon.getEnchantmentLevel(fireAspect) * 80 + torch.getExtraFireTicks();
        event.getEntity().igniteForTicks(ticks);
    }
}
