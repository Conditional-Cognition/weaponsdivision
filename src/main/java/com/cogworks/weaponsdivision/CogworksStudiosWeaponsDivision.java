package com.cogworks.weaponsdivision;

import com.cogworks.weaponsdivision.registry.*;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.fml.ModContainer;

@Mod(CogworksStudiosWeaponsDivision.MODID)
public class CogworksStudiosWeaponsDivision {
    public static final String MODID = "weaponsdivision";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CogworksStudiosWeaponsDivision(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(WDEffects::register);
        modEventBus.addListener(WDEntities::register);
        modEventBus.addListener(WDItems::register);
        modEventBus.addListener(WDTabs::register);
        modEventBus.addListener(WDAttachments::register);
        modEventBus.addListener(WDDataComponents::register);

        NeoForge.EVENT_BUS.register(WDNonClientEvents.class);
    }
}