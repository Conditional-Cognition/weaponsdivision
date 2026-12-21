package com.cogworks.weaponsdivision.entities;

import com.cogworks.weaponsdivision.items.BloodType;
import com.cogworks.weaponsdivision.registry.WDDamageTypes;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import org.joml.Vector3f;

public class BrimstoneBoltEntity extends AbstractArrow {
    private static final float FLAT_DAMAGE = 10.0F;
    private static final float BONUS_DAMAGE = 10.0F;
    private static final DustParticleOptions BLOOD_PARTICLE =
            new DustParticleOptions(new Vector3f(0.72F, 0.02F, 0.05F), 1.35F);

    private boolean firedBeam = false;
    private BloodType bloodType = BloodType.LIVING;

    public BrimstoneBoltEntity(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
        this.pickup = Pickup.DISALLOWED;
    }

    public BrimstoneBoltEntity(EntityType<? extends AbstractArrow> type, LivingEntity owner, Level level, ItemStack pickupStack) {
        super(type, owner, level, pickupStack, null);
        this.pickup = Pickup.DISALLOWED;
    }

    public void setBloodType(BloodType bloodType) {
        this.bloodType = bloodType;
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return ItemStack.EMPTY;
    }

    @Override
    public void tick() {
        if (!this.level().isClientSide && !this.firedBeam) {
            this.firedBeam = true;
            fireLaserBeam();
            this.discard();
            return;
        }
        super.tick();
    }

    private void fireLaserBeam() {
        ServerLevel serverLevel = (ServerLevel) this.level();
        Vec3 start = this.position();
        Vec3 dir = this.getDeltaMovement().normalize();
        double maxRange = 64.0;
        Vec3 end = start.add(dir.scale(maxRange));

        BlockHitResult blockHit = serverLevel.clip(new ClipContext(
                start,
                end,
                ClipContext.Block.COLLIDER,
                ClipContext.Fluid.NONE,
                this
        ));
        Vec3 beamEnd = blockHit.getLocation();

        EntityHitResult entityHit = ProjectileUtil.getEntityHitResult(
                serverLevel,
                this,
                start,
                beamEnd,
                this.getBoundingBox().expandTowards(dir.scale(maxRange)).inflate(1.0),
                e -> e instanceof LivingEntity living && living.isAlive() && e != this.getOwner()
        );

        if (entityHit != null) {
            beamEnd = entityHit.getLocation();
            LivingEntity target = (LivingEntity) entityHit.getEntity();
            var holder = serverLevel.registryAccess()
                    .registryOrThrow(Registries.DAMAGE_TYPE)
                    .getHolderOrThrow(WDDamageTypes.BRIMSTONE_BOLT);
            DamageSource source = new DamageSource(holder, this, this.getOwner());

            boolean targetIsUndead = target.getType().is(EntityTypeTags.UNDEAD);
            float damage = FLAT_DAMAGE;
            if ((this.bloodType == BloodType.UNDEAD && !targetIsUndead)
                    || (this.bloodType == BloodType.LIVING && targetIsUndead)) {
                damage += BONUS_DAMAGE;
            }

            target.invulnerableTime = 0;
            target.hurt(source, damage);
        }

        spawnBeamParticles(serverLevel, start, beamEnd);
    }

    private void spawnBeamParticles(ServerLevel level, Vec3 start, Vec3 end) {
        double distance = start.distanceTo(end);
        int steps = Math.max(1, (int) (distance * 6.0));
        for (int i = 0; i <= steps; i++) {
            double t = (double) i / steps;
            Vec3 p = start.lerp(end, t);
            level.sendParticles(BLOOD_PARTICLE, p.x, p.y, p.z, 1, 0.0, 0.0, 0.0, 0.0);
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
    }
}