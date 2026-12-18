package com.cogworks.weaponsdivision.registry;

import com.cogworks.weaponsdivision.CogworksStudiosWeaponsDivision;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.enchantment.Enchantment;

public class WDEnchantments {
    public static final ResourceKey<Enchantment> DEEP_FREEZE = ResourceKey.create(
            Registries.ENCHANTMENT,
            ResourceLocation.fromNamespaceAndPath(CogworksStudiosWeaponsDivision.MODID, "deep_freeze")
    );
}