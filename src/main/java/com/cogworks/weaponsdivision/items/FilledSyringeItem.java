package com.cogworks.weaponsdivision.items;

import com.cogworks.weaponsdivision.registry.WDDataComponents;
import com.cogworks.weaponsdivision.registry.WDItems;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class FilledSyringeItem extends Item {
    public FilledSyringeItem(Properties properties) {
        super(properties);
    }

    public static BloodType getBloodType(ItemStack stack) {
        return stack.get(WDDataComponents.BLOOD_TYPE);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack syringe = player.getItemInHand(hand);
        InteractionHand otherHand = hand == InteractionHand.MAIN_HAND ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
        ItemStack other = player.getItemInHand(otherHand);

        if (!other.is(WDItems.CRIMSON_CRYSTAL)) {
            return InteractionResultHolder.pass(syringe);
        }

        BloodType bloodType = getBloodType(syringe);
        if (bloodType == null) {
            return InteractionResultHolder.pass(syringe);
        }

        if (level.isClientSide) {
            return InteractionResultHolder.success(syringe);
        }

        ItemStack bolt = new ItemStack(WDItems.BRIMSTONE_BOLT);
        bolt.set(WDDataComponents.BLOOD_TYPE, bloodType);

        if (!player.getAbilities().instabuild) {
            other.shrink(1);
            ItemStack empty = new ItemStack(WDItems.EMPTY_SYRINGE);

            if (syringe.getCount() == 1) {
                player.setItemInHand(hand, empty);
                syringe = empty;
            } else {
                syringe.shrink(1);
                if (!player.getInventory().add(empty)) {
                    player.drop(empty, false);
                }
            }

            if (other.isEmpty()) {
                player.setItemInHand(otherHand, bolt);
                return InteractionResultHolder.consume(syringe);
            }
        }

        if (!player.getInventory().add(bolt)) {
            player.drop(bolt, false);
        }

        player.inventoryMenu.broadcastChanges();
        return InteractionResultHolder.consume(syringe);
    }
}