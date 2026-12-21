package com.cogworks.weaponsdivision.client;

import com.cogworks.weaponsdivision.client.renderer.BlueIcicleRenderer;
import com.cogworks.weaponsdivision.items.BloodType;
import com.cogworks.weaponsdivision.registry.WDDataComponents;
import com.cogworks.weaponsdivision.registry.WDEntities;
import com.cogworks.weaponsdivision.registry.WDItems;

import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.ChargedProjectiles;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@SuppressWarnings("removal")
@EventBusSubscriber(modid = "weaponsdivision", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class WDClientEvents {
    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(WDEntities.BLUE_ICICLE, BlueIcicleRenderer::new);
        event.registerEntityRenderer(WDEntities.MILK_BUCKET_PROJECTILE, ThrownItemRenderer::new);
        event.registerEntityRenderer(WDEntities.BRIMSTONE_BOLT, NoopRenderer::new);
    }

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemProperties.register(
                    WDItems.EMPTY_SYRINGE,
                    ResourceLocation.withDefaultNamespace("pulling"),
                    (stack, level, entity, seed) ->
                            entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F
            );
            ItemProperties.register(
                    WDItems.FILLED_SYRINGE,
                    ResourceLocation.fromNamespaceAndPath("weaponsdivision", "blood_type"),
                    (stack, level, entity, seed) -> {
                        BloodType type = stack.get(WDDataComponents.BLOOD_TYPE);
                        if (type == BloodType.UNDEAD) return 1.0F;
                        if (type == BloodType.LIVING) return 0.5F;
                        return 0.0F;
                    }
            );
            registerChargedPredicate("icicle", WDItems.SUB_ZERO_FLASH_EMITTER);
            registerChargedPredicate("milk_carton", WDItems.MILK_CARTON);
            registerChargedPredicate("brimstone_bolt", WDItems.BRIMSTONE_BOLT);
        });
    }

    private static void registerChargedPredicate(String path, net.minecraft.world.item.Item target) {
        ItemProperties.register(
                Items.CROSSBOW,
                ResourceLocation.fromNamespaceAndPath("weaponsdivision", path),
                (stack, level, entity, seed) -> {
                    if (!CrossbowItem.isCharged(stack)) {
                        return 0.0F;
                    }
                    ChargedProjectiles charged = stack.get(DataComponents.CHARGED_PROJECTILES);
                    return charged != null && charged.contains(target) ? 1.0F : 0.0F;
                }
        );
    }
}