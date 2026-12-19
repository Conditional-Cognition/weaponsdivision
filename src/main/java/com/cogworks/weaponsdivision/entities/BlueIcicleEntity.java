package com.cogworks.weaponsdivision.entities;

import com.cogworks.weaponsdivision.registry.WDEffects;
import com.cogworks.weaponsdivision.registry.WDEnchantments;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.BlockHitResult;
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
        if (level() instanceof ServerLevel serverLevel) {
            var hitPos = result.getLocation();
            serverLevel.sendParticles(
                    new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLUE_ICE.defaultBlockState()),
                    hitPos.x, hitPos.y, hitPos.z,
                    16,
                    0.2, 0.2, 0.2,
                    0.1
            );
        }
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
            int amplifier = existing != null ? existing.getAmplifier() : 0;

            target.addEffect(new MobEffectInstance(hyperfrozen, newDuration, amplifier));
            discard();
        }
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
    protected void onHitBlock(BlockHitResult result) {
        if (level() instanceof ServerLevel serverLevel) {
            var hitPos = result.getLocation();
            serverLevel.sendParticles(
                    new BlockParticleOption(ParticleTypes.BLOCK, Blocks.BLUE_ICE.defaultBlockState()),
                    hitPos.x, hitPos.y, hitPos.z,
                    16,
                    0.2, 0.2, 0.2,
                    0.1
            );
        }
        level().playSound(
                null,
                result.getBlockPos().getX(), result.getBlockPos().getY(), result.getBlockPos().getZ(),
                SoundEvents.GLASS_BREAK,
                SoundSource.PLAYERS,
                1.0F, 1.4F
        );

        super.onHitBlock(result);
        discard();
    }
}