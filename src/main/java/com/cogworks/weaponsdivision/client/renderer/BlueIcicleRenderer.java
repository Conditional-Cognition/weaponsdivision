package com.cogworks.weaponsdivision.client.renderer;

import com.cogworks.weaponsdivision.entities.BlueIcicleEntity;
import net.minecraft.client.renderer.entity.ArrowRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class BlueIcicleRenderer extends ArrowRenderer<BlueIcicleEntity> {
    private static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath(
            "weaponsdivision",
            "textures/entity/projectiles/blue_icicle.png"
    );

    public BlueIcicleRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public ResourceLocation getTextureLocation(BlueIcicleEntity entity) {
        return TEXTURE;
    }
}