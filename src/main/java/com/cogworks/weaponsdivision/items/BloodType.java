package com.cogworks.weaponsdivision.items;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringRepresentable;

public enum BloodType implements StringRepresentable {
    LIVING("living"),
    UNDEAD("undead");

    public static final Codec<BloodType> CODEC = StringRepresentable.fromEnum(BloodType::values);
    public static final StreamCodec<ByteBuf, BloodType> STREAM_CODEC =
            ByteBufCodecs.idMapper(i -> values()[i], Enum::ordinal);

    private final String name;

    BloodType(String name) {
        this.name = name;
    }

    @Override
    public String getSerializedName() {
        return this.name;
    }
}