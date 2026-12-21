package com.cogworks.weaponsdivision.registry;

import com.cogworks.weaponsdivision.items.*;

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
    public static final ResourceKey<Item> BRIMSTONE_BOLT_KEY = ResourceKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "brimstone_bolt")
    );
    public static final ResourceKey<Item> CRIMSON_CRYSTAL_KEY = ResourceKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "crimson_crystal")
    );
    public static final ResourceKey<Item> EMPTY_SYRINGE_KEY = ResourceKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "empty_syringe")
    );
    public static final ResourceKey<Item> FILLED_SYRINGE_KEY = ResourceKey.create(
            Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "filled_syringe")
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
    public static final Item BRIMSTONE_BOLT = new BrimstoneBoltItem(new Item.Properties());
    public static final Item CRIMSON_CRYSTAL = new Item(new Item.Properties());
    public static final Item EMPTY_SYRINGE = new EmptySyringeItem(new Item.Properties().stacksTo(16));
    public static final Item FILLED_SYRINGE = new FilledSyringeItem(new Item.Properties().stacksTo(16));

    public static void register(RegisterEvent event) {
        event.register(Registries.ITEM, helper -> {
            helper.register(SUB_ZERO_FLASH_EMITTER_KEY, SUB_ZERO_FLASH_EMITTER);
            helper.register(MILK_CARTON_KEY, MILK_CARTON);
            helper.register(BRIMSTONE_BOLT_KEY, BRIMSTONE_BOLT);
            helper.register(CRIMSON_CRYSTAL_KEY, CRIMSON_CRYSTAL);
            helper.register(EMPTY_SYRINGE_KEY, EMPTY_SYRINGE);
            helper.register(FILLED_SYRINGE_KEY, FILLED_SYRINGE);
        });
    }
}