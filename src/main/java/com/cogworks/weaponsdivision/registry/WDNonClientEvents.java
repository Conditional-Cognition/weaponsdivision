package com.cogworks.weaponsdivision.registry;

import com.cogworks.weaponsdivision.CogworksStudiosWeaponsDivision;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@EventBusSubscriber(modid = CogworksStudiosWeaponsDivision.MODID)
public class WDNonClientEvents {
    @SubscribeEvent
    public static void onLivingDamagePost(LivingDamageEvent.Post event) {
        LivingEntity target = event.getEntity();
        CogworksStudiosWeaponsDivision.LOGGER.info(
            "LDPost hit: client={} target={} src={} dmg={}",
            target.level().isClientSide,
            target.getName().getString(),
            event.getSource().getEntity(),
            event.getNewDamage()
        );

        if (target.level().isClientSide || event.getNewDamage() <= 0.0F) {
            return;
        }
        if (!(event.getSource().getEntity() instanceof LivingEntity attacker)) {
            return;
        }

        MobEffectInstance effect = null;
        for (MobEffectInstance active : target.getActiveEffects()) {
            if (active.getEffect().is(WDEffects.MILK_SOAKED_KEY)) {
                effect = active;
                break;
            }
        }

        if (effect != null) {
            float multiplier = WDEffects.getMilkSoakedMultiplier(effect.getAmplifier());
            attacker.heal(event.getNewDamage() * multiplier);
        }
    }
}