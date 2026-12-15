package com.mcxhuang.more_coal.events;

import com.mcxhuang.more_coal.item.TorchItem;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;

public final class TorchFireHandler {
    private TorchFireHandler() {
    }

    public static void onHurt(LivingEntity entity, DamageSource source) {
        if (!(entity.level() instanceof ServerLevel)) {
            return;
        }
        if (source.getEntity() == null || source.getDirectEntity() != source.getEntity()) {
            return;
        }
        if (!(source.getEntity() instanceof LivingEntity attacker)) {
            return;
        }
        ItemStack weapon = attacker.getMainHandItem();
        if (!(weapon.getItem() instanceof TorchItem torch)) {
            return;
        }

        int fireAspect = EnchantmentHelper.getItemEnchantmentLevel(Enchantments.FIRE_ASPECT, weapon);
        int ticks = fireAspect * 80 + torch.getExtraFireTicks();
        if (entity.getRemainingFireTicks() < ticks) {
            entity.setRemainingFireTicks(ticks);
        }
        entity.setTicksFrozen(0);
    }
}
