package com.cogworks.weaponsdivision.items;

import com.cogworks.weaponsdivision.entities.BlueIcicleEntity;
import com.cogworks.weaponsdivision.registry.WDEntities;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;

public class SubZeroFlashEmitterItem extends ArrowItem {
    public SubZeroFlashEmitterItem(Properties properties) {
        super(properties);
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack ammo, LivingEntity shooter, ItemStack weapon) {
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    new BlockParticleOption(ParticleTypes.BLOCK, Blocks.IRON_BLOCK.defaultBlockState()),
                    shooter.getX(), shooter.getEyeY() - 0.1, shooter.getZ(),
                    16,
                    0.2, 0.2, 0.2,
                    0.1
            );
            serverLevel.playSound(
                    null,
                    shooter.getX(), shooter.getY(), shooter.getZ(),
                    SoundEvents.GLASS_BREAK,
                    SoundSource.PLAYERS,
                    1.0F, 1.4F
            );
        }
        return new BlueIcicleEntity(WDEntities.BLUE_ICICLE, shooter, level, ammo.copyWithCount(1), weapon);
    }
}