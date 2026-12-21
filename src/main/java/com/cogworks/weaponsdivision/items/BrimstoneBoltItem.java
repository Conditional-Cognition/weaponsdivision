package com.cogworks.weaponsdivision.items;

import com.cogworks.weaponsdivision.entities.BrimstoneBoltEntity;
import com.cogworks.weaponsdivision.registry.WDDataComponents;
import com.cogworks.weaponsdivision.registry.WDDamageTypes;
import com.cogworks.weaponsdivision.registry.WDEntities;

import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class BrimstoneBoltItem extends ArrowItem {
    private static final float SELF_COST_HP = 10.0F;

    public BrimstoneBoltItem(Properties properties) {
        super(properties);
    }

    @Override
    public AbstractArrow createArrow(Level level, ItemStack ammo, LivingEntity shooter, @Nullable ItemStack weapon) {
        if (level instanceof ServerLevel serverLevel && shooter != null) {
            var holder = serverLevel.registryAccess()
                    .registryOrThrow(Registries.DAMAGE_TYPE)
                    .getHolderOrThrow(WDDamageTypes.BRIMSTONE_SELF_COST);
            DamageSource selfCost = new DamageSource(holder, shooter, shooter) {
                @Override
                public Component getLocalizedDeathMessage(LivingEntity deadEntity) {
                    if (weapon != null && !weapon.isEmpty() && weapon.has(DataComponents.CUSTOM_NAME)) {
                        return Component.translatable(
                                "death.attack.weaponsdivision.brimstone_self_cost.item",
                                deadEntity.getDisplayName(),
                                deadEntity.getDisplayName(),
                                weapon.getDisplayName()
                        );
                    }
                    return super.getLocalizedDeathMessage(deadEntity);
                }
            };
            int prevInvuln = shooter.invulnerableTime;
            shooter.invulnerableTime = 0;
            shooter.hurt(selfCost, SELF_COST_HP);
            shooter.invulnerableTime = prevInvuln;
        }
        BrimstoneBoltEntity entity = new BrimstoneBoltEntity(WDEntities.BRIMSTONE_BOLT, shooter, level, ammo);
        BloodType bloodType = ammo.get(WDDataComponents.BLOOD_TYPE);
        if (bloodType != null) {
            entity.setBloodType(bloodType);
        }
        return entity;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        BloodType bloodType = stack.getOrDefault(WDDataComponents.BLOOD_TYPE, BloodType.LIVING);
        String targetKey = bloodType == BloodType.UNDEAD
                ? "blood_type.weaponsdivision.living"
                : "blood_type.weaponsdivision.undead";
        tooltipComponents.add(Component.translatable(
                "tooltip.weaponsdivision.brimstone_bolt.effective",
                Component.translatable(targetKey)
        ).withStyle(ChatFormatting.RED));
    }
}