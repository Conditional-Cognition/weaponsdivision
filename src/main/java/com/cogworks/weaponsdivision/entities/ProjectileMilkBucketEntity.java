package com.cogworks.weaponsdivision.entities;

import com.cogworks.weaponsdivision.registry.WDEffects;
import com.cogworks.weaponsdivision.registry.WDItems;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class ProjectileMilkBucketEntity extends AbstractArrow implements ItemSupplier {
    public ProjectileMilkBucketEntity(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    public ProjectileMilkBucketEntity(EntityType<? extends AbstractArrow> type, LivingEntity owner, Level level, ItemStack pickupItemStack, ItemStack firedFromWeapon) {
        super(type, owner, level, pickupItemStack, firedFromWeapon);
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (!level().isClientSide && result.getEntity() instanceof LivingEntity target) {
            var effectsToRemove = target.getActiveEffects().stream()
                .filter(instance -> instance.getEffect().value().getCategory() == MobEffectCategory.BENEFICIAL)
                .map(MobEffectInstance::getEffect)
                .toList();

            effectsToRemove.forEach(target::removeEffect);

            Holder<MobEffect> milkSoaked = BuiltInRegistries.MOB_EFFECT.wrapAsHolder(WDEffects.MILK_SOAKED);
            target.addEffect(new MobEffectInstance(milkSoaked, 200, 0, false, true, true));

            if (target.isOnFire()) {
                target.clearFire();
            }

            target.level().playSound(
                    null,
                    target.getX(), target.getY(), target.getZ(),
                    SoundEvents.GLASS_BREAK,
                    SoundSource.PLAYERS,
                    1.0F, 1.4F
            );
        }
        super.onHitEntity(result);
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

    @Override
    public ItemStack getItem() {
        return new ItemStack(WDItems.MILK_CARTON);
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        super.onHitBlock(result);
        if (!level().isClientSide) {
            level().playSound(
                    null,
                    result.getBlockPos().getX(), result.getBlockPos().getY(), result.getBlockPos().getZ(),
                    SoundEvents.GLASS_BREAK,
                    SoundSource.PLAYERS,
                    1.0F, 1.4F
            );
            discard();
        }
    }
}