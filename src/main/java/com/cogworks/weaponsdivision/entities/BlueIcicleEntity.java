package com.cogworks.weaponsdivision.entities;

import com.cogworks.weaponsdivision.registry.WDEffects;
import com.cogworks.weaponsdivision.registry.WDEnchantments;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;

public class BlueIcicleEntity extends AbstractArrow {
    public BlueIcicleEntity(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public BlueIcicleEntity(EntityType<? extends AbstractArrow> type, LivingEntity owner, Level level, ItemStack pickupItemStack, ItemStack firedFromWeapon) {
        super(type, owner, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!level().isClientSide && result.getEntity() instanceof LivingEntity target) {
            target.setTicksFrozen(target.getTicksRequiredToFreeze() + 200);

            int baseDuration = 160;
            int extraTicks = 0;

            ItemStack weapon = this.getWeaponItem();
            if (weapon != null && !weapon.isEmpty()) {
                var deepFreeze = level().registryAccess()
                        .lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(WDEnchantments.DEEP_FREEZE);

                int enchantLevel = EnchantmentHelper.getItemEnchantmentLevel(deepFreeze, weapon);
                if (enchantLevel > 0) {
                    extraTicks = 200 * enchantLevel;
                }
            }

            Holder<MobEffect> hyperfrozen = BuiltInRegistries.MOB_EFFECT
                .getHolderOrThrow(WDEffects.HYPERFROZEN_KEY);
            MobEffectInstance existing = target.getEffect(hyperfrozen);

            int newDuration = (existing != null && !existing.isInfiniteDuration() ? existing.getDuration() : 0)
                    + baseDuration + extraTicks;

            target.addEffect(new MobEffectInstance(hyperfrozen, newDuration, 0));
        }
        discard();
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean shouldBeSaved() {
        return false;
    }
}