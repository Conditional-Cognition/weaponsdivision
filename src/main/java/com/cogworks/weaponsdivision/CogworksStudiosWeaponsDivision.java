package com.cogworks.weaponsdivision;

import com.cogworks.weaponsdivision.registry.*;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.fml.ModContainer;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(CogworksStudiosWeaponsDivision.MODID)
public class CogworksStudiosWeaponsDivision {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "weaponsdivision";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public CogworksStudiosWeaponsDivision(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(WDEffects::register);
        modEventBus.addListener(WDEntities::register);
        modEventBus.addListener(WDItems::register);
        modEventBus.addListener(WDTabs::register);
        modEventBus.addListener(WDAttachments::register);

        NeoForge.EVENT_BUS.register(WDNonClientEvents.class);
    }
}
