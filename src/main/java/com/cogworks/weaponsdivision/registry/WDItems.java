package com.cogworks.weaponsdivision.registry;

import com.cogworks.weaponsdivision.items.MilkCartonItem;
import com.cogworks.weaponsdivision.items.SubZeroFlashEmitterItem;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.RegisterEvent;

public class WDItems {
    public static final ResourceKey<Item> SUB_ZERO_FLASH_EMITTER_KEY = ResourceKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "sub_zero_flash_emitter")
    );
    public static final ResourceKey<Item> MILK_CARTON_KEY = ResourceKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "milk_carton")
    );

    public static final Item SUB_ZERO_FLASH_EMITTER = new SubZeroFlashEmitterItem(new Item.Properties());
    public static final Item MILK_CARTON = new MilkCartonItem(
            new Item.Properties()
                    .stacksTo(16)
                    .food(new FoodProperties.Builder()
                            .nutrition(1)
                            .saturationModifier(3.0F)
                            .alwaysEdible()
                            .build())
    );

    public static void register(RegisterEvent event) {
        event.register(Registries.ITEM, helper -> {
                helper.register(SUB_ZERO_FLASH_EMITTER_KEY, SUB_ZERO_FLASH_EMITTER);
                helper.register(MILK_CARTON_KEY, MILK_CARTON);
        });
    }
}