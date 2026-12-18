package com.cogworks.weaponsdivision.registry;

import com.mojang.serialization.Codec;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

public class WDAttachments {
    public static AttachmentType<List<String>> MILKED;

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        if (event.getRegistryKey().equals(NeoForgeRegistries.Keys.ATTACHMENT_TYPES)) {
            MILKED = AttachmentType.<List<String>>builder(() -> new ArrayList<>())
                .serialize(Codec.STRING.listOf().xmap(ArrayList::new, List::copyOf))
                .build();

            event.register(
                NeoForgeRegistries.Keys.ATTACHMENT_TYPES,
                ResourceLocation.fromNamespaceAndPath("weaponsdivision", "milked"),
                () -> MILKED
            );
        }
    }
}