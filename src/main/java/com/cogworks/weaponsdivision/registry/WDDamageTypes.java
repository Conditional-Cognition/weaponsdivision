package com.cogworks.weaponsdivision.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;

public final class WDDamageTypes {
    public static final ResourceKey<DamageType> BRIMSTONE_BOLT = ResourceKey.create(
            Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "brimstone_bolt")
    );

    public static final ResourceKey<DamageType> BRIMSTONE_SELF_COST = ResourceKey.create(
            Registries.DAMAGE_TYPE,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "brimstone_self_cost")
    );

    private WDDamageTypes() {}
}