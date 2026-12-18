package com.cogworks.weaponsdivision.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.neoforged.neoforge.registries.RegisterEvent;

public class WDTabs {
    public static final ResourceKey<CreativeModeTab> WEAPONS_DIVISION_GROUP_KEY = ResourceKey.create(
            Registries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "weapons_division_group")
    );

    public static final CreativeModeTab WEAPONS_DIVISION_GROUP = CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.weaponsdivision"))
            .icon(() -> new ItemStack(WDItems.SUB_ZERO_FLASH_EMITTER))
            .displayItems((params, output) -> {
                output.accept(WDItems.SUB_ZERO_FLASH_EMITTER);

                var deepFreeze = params.holders()
                        .lookupOrThrow(Registries.ENCHANTMENT)
                        .getOrThrow(WDEnchantments.DEEP_FREEZE);

                output.accept(EnchantedBookItem.createForEnchantment(
                        new EnchantmentInstance(deepFreeze, 1)
                ));

                output.accept(WDItems.MILK_CARTON);
            })
            .build();

    public static void register(RegisterEvent event) {
        event.register(Registries.CREATIVE_MODE_TAB, helper ->
                helper.register(WEAPONS_DIVISION_GROUP_KEY, WEAPONS_DIVISION_GROUP)
        );
    }
}