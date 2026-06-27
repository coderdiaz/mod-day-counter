package com.coderdiaz.moddaycounter;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record SleepCountPayload(int count) implements CustomPacketPayload {
    public static final CustomPacketPayload.Type<SleepCountPayload> TYPE = 
        new CustomPacketPayload.Type<>(Identifier.fromNamespaceAndPath("mod_day_counter", "sleep_count"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SleepCountPayload> CODEC = 
        StreamCodec.composite(ByteBufCodecs.VAR_INT, SleepCountPayload::count, SleepCountPayload::new);

    @Override
    public CustomPacketPayload.Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
