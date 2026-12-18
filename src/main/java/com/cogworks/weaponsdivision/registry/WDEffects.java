package com.cogworks.weaponsdivision.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.registries.RegisterEvent;

public class WDEffects {
    public static final ResourceKey<MobEffect> HYPERFROZEN_KEY = ResourceKey.create(
            Registries.MOB_EFFECT,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "hyperfrozen")
    );

    public static final ResourceKey<MobEffect> MILK_SOAKED_KEY = ResourceKey.create(
            Registries.MOB_EFFECT,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "milk_soaked")
    );

    public static final MobEffect HYPERFROZEN = new MobEffect(MobEffectCategory.HARMFUL, 0x4FC3F7) {
        {
            addAttributeModifier(
                    Attributes.MOVEMENT_SPEED,
                    ResourceLocation.fromNamespaceAndPath("weaponsdivision", "hyperfrozen_slow"),
                    -1.0,
                    AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
            );
        }

        @Override
        public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
            return true;
        }

        @Override
        public boolean applyEffectTick(LivingEntity entity, int amplifier) {
            if (!entity.level().isClientSide && entity.canFreeze()) {
                int required = entity.getTicksRequiredToFreeze();
                int step = 2 + amplifier;
                int targetTicks = Math.min(required + 20, entity.getTicksFrozen() + step);

                if (entity.getTicksFrozen() < targetTicks) {
                    entity.setTicksFrozen(targetTicks);
                }
            }
            return true;
        }
    };

    public static final MobEffect MILK_SOAKED = new MobEffect(MobEffectCategory.HARMFUL, 0xF5F5F5) {};

    public static float getMilkSoakedMultiplier(int amplifier) {
        return amplifier <= 0 ? 0.6F : 1.0F;
    }

    public static void register(RegisterEvent event) {
        event.register(Registries.MOB_EFFECT, helper -> {
            helper.register(HYPERFROZEN_KEY, HYPERFROZEN);
            helper.register(MILK_SOAKED_KEY, MILK_SOAKED);
        });
    }
}