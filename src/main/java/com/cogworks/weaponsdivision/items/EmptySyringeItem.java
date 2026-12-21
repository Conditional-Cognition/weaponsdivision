package com.cogworks.weaponsdivision.items;

import com.cogworks.weaponsdivision.registry.WDDataComponents;
import com.cogworks.weaponsdivision.registry.WDItems;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.AbstractSkeleton;
import net.minecraft.world.entity.monster.Husk;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.monster.Vex;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;

public class EmptySyringeItem extends Item {
    public EmptySyringeItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 20;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.BOW;
    }

    @Override
    public InteractionResult interactLivingEntity(ItemStack stack, Player player, LivingEntity target, InteractionHand hand) {
        if (target instanceof Husk) {
            if (!player.level().isClientSide) {
                player.displayClientMessage(Component.translatable("message.weaponsdivision.husk_no_bleed"), true);
            }
            return InteractionResult.sidedSuccess(player.level().isClientSide);
        }

        BloodType bloodType = resolveBloodType(target);
        if (bloodType == null) {
            return InteractionResult.PASS;
        }

        if (player.level().isClientSide) {
            return InteractionResult.SUCCESS;
        }

        ItemStack filled = new ItemStack(WDItems.FILLED_SYRINGE);
        filled.set(WDDataComponents.BLOOD_TYPE, bloodType);

        if (!player.getAbilities().instabuild) {
            if (stack.getCount() == 1) {
                player.setItemInHand(hand, filled);
                return InteractionResult.CONSUME;
            }
            stack.shrink(1);
        }

        if (!player.getInventory().add(filled)) {
            player.drop(filled, false);
        }

        return InteractionResult.CONSUME;
    }

    private static BloodType resolveBloodType(LivingEntity target) {
        if (target instanceof AbstractSkeleton || target instanceof Husk || target instanceof Phantom || target instanceof Vex) {
            return null;
        }
        if (target.getType().is(EntityTypeTags.UNDEAD)) {
            return BloodType.UNDEAD;
        }
        if (target instanceof Animal) {
            return BloodType.LIVING;
        }
        return null;
    }
}