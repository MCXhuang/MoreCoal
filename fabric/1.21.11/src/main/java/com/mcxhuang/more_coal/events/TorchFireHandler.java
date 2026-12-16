package com.mcxhuang.more_coal.events;

import com.mcxhuang.more_coal.item.TorchItem;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;

public class TorchFireHandler {
    public static void register() {
        ServerLivingEntityEvents.AFTER_DAMAGE.register(TorchFireHandler::onAfterDamage);
        // AFTER_DAMAGE 在致命伤害或被击杀时不会触发；ALLOW_DEATH 在 death/drop 之前触发。
        ServerLivingEntityEvents.ALLOW_DEATH.register(TorchFireHandler::onAllowDeath);
    }

    private static void onAfterDamage(LivingEntity entity, DamageSource source,
                                      float baseDamageTaken, float damageTaken, boolean blocked) {
        if (blocked || damageTaken <= 0.0F) {
            return;
        }
        igniteFromTorch(entity, source);
    }

    private static boolean onAllowDeath(LivingEntity entity, DamageSource source, float damageAmount) {
        if (damageAmount > 0.0F) {
            igniteFromTorch(entity, source);
        }
        return true;
    }

    private static void igniteFromTorch(LivingEntity entity, DamageSource source) {
        if (!source.isDirect()) {
            return;
        }
        if (!(entity.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        if (!(source.getEntity() instanceof LivingEntity attacker)) {
            return;
        }
        ItemStack weapon = attacker.getWeaponItem();
        if (!(weapon.getItem() instanceof TorchItem torch)) {
            return;
        }

        Holder<Enchantment> fireAspect = serverLevel.registryAccess()
                .lookupOrThrow(Registries.ENCHANTMENT)
                .getOrThrow(Enchantments.FIRE_ASPECT);
        int ticks = weapon.getEnchantments().getLevel(fireAspect) * 80 + torch.getExtraFireTicks();
        entity.igniteForTicks(ticks);
    }

    private TorchFireHandler() {
    }
}
