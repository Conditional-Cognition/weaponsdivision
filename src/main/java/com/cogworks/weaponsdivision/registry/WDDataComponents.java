package com.cogworks.weaponsdivision.registry;

import com.cogworks.weaponsdivision.items.BloodType;
import java.util.function.UnaryOperator;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.registries.RegisterEvent;

public class WDDataComponents {
    public static final ResourceKey<DataComponentType<?>> BLOOD_TYPE_KEY = ResourceKey.create(
            Registries.DATA_COMPONENT_TYPE,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "blood_type")
    );

    public static final DataComponentType<BloodType> BLOOD_TYPE = register(
            builder -> builder.persistent(BloodType.CODEC).networkSynchronized(BloodType.STREAM_CODEC)
    );

    private static <T> DataComponentType<T> register(UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        return builderOperator.apply(DataComponentType.builder()).build();
    }

    public static void register(RegisterEvent event) {
        event.register(Registries.DATA_COMPONENT_TYPE, helper -> helper.register(BLOOD_TYPE_KEY, BLOOD_TYPE));
    }
}