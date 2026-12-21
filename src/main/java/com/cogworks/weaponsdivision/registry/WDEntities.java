package com.cogworks.weaponsdivision.registry;

import com.cogworks.weaponsdivision.entities.BlueIcicleEntity;
import com.cogworks.weaponsdivision.entities.BrimstoneBoltEntity;
import com.cogworks.weaponsdivision.entities.ProjectileMilkBucketEntity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.RegisterEvent;

public class WDEntities {
    public static final ResourceKey<EntityType<?>> BLUE_ICICLE_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "icicle")
    );
    public static final ResourceKey<EntityType<?>> MILK_BUCKET_PROJECTILE_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "milk_bucket_projectile")
    );
    public static final ResourceKey<EntityType<?>> BRIMSTONE_BOLT_KEY = ResourceKey.create(
            Registries.ENTITY_TYPE,
            ResourceLocation.fromNamespaceAndPath("weaponsdivision", "brimstone_bolt")
    );

    public static final EntityType<BlueIcicleEntity> BLUE_ICICLE = EntityType.Builder
            .<BlueIcicleEntity>of(BlueIcicleEntity::new, MobCategory.MISC)
            .sized(0.5F, 0.5F)
            .clientTrackingRange(4)
            .updateInterval(20)
            .build("icicle");
    public static final EntityType<ProjectileMilkBucketEntity> MILK_BUCKET_PROJECTILE = EntityType.Builder
            .<ProjectileMilkBucketEntity>of(ProjectileMilkBucketEntity::new, MobCategory.MISC)
            .sized(0.5F, 0.5F)
            .clientTrackingRange(4)
            .updateInterval(20)
            .build("milk_bucket_projectile");
    public static final EntityType<BrimstoneBoltEntity> BRIMSTONE_BOLT = EntityType.Builder
            .<BrimstoneBoltEntity>of(BrimstoneBoltEntity::new, MobCategory.MISC)
            .sized(0.5F, 0.5F)
            .clientTrackingRange(4)
            .updateInterval(20)
            .build("brimstone_bolt");

    public static void register(RegisterEvent event) {
        event.register(Registries.ENTITY_TYPE, helper -> {
            helper.register(BLUE_ICICLE_KEY, BLUE_ICICLE);
            helper.register(MILK_BUCKET_PROJECTILE_KEY, MILK_BUCKET_PROJECTILE);
            helper.register(BRIMSTONE_BOLT_KEY, BRIMSTONE_BOLT);
        });
    }
}