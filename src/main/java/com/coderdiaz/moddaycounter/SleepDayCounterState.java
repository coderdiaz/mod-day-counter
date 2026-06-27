package com.coderdiaz.moddaycounter;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;
import net.minecraft.world.level.storage.SavedDataStorage;

public class SleepDayCounterState extends SavedData {
    private int count = 1;

    public SleepDayCounterState() {
        this.count = 1;
    }

    public SleepDayCounterState(int count) {
        this.count = count;
    }

    public int getCount() {
        return count;
    }

    public void increment() {
        this.count++;
        this.setDirty();
    }

    // Codec definition for saving and loading our state
    public static final Codec<SleepDayCounterState> CODEC = RecordCodecBuilder.create(instance ->
        instance.group(
            Codec.INT.fieldOf("SleepDays").forGetter(SleepDayCounterState::getCount)
        ).apply(instance, SleepDayCounterState::new)
    );

    // SavedDataType definition
    public static final SavedDataType<SleepDayCounterState> TYPE = new SavedDataType<>(
        Identifier.fromNamespaceAndPath("mod_day_counter", "sleep_count"),
        SleepDayCounterState::new,
        SleepDayCounterState.CODEC,
        null
    );

    public static SleepDayCounterState get(ServerLevel world) {
        ServerLevel overworld = world.getServer().getLevel(Level.OVERWORLD);
        SavedDataStorage storage = overworld.getDataStorage();
        return storage.computeIfAbsent(TYPE);
    }
}
