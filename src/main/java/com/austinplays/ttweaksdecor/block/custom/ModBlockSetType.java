package com.austinplays.ttweaksdecor.block.custom;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import java.util.Map;
import java.util.stream.Stream;

public record ModBlockSetType(
        String name,
        boolean canOpenByHand,
        boolean canOpenByWindCharge,
        boolean canButtonBeActivatedByArrows,
        net.minecraft.world.level.block.state.properties.BlockSetType.PressurePlateSensitivity pressurePlateSensitivity,
        SoundType soundType,
        SoundEvent doorClose,
        SoundEvent doorOpen,
        SoundEvent trapdoorClose,
        SoundEvent trapdoorOpen,
        SoundEvent pressurePlateClickOff,
        SoundEvent pressurePlateClickOn,
        SoundEvent buttonClickOff,
        SoundEvent buttonClickOn
) {
    private static final Map<String, net.minecraft.world.level.block.state.properties.BlockSetType> TYPES = new Object2ObjectArrayMap<>();
    public static final Codec<net.minecraft.world.level.block.state.properties.BlockSetType> CODEC = Codec.stringResolver(net.minecraft.world.level.block.state.properties.BlockSetType::name, TYPES::get);
    public static final net.minecraft.world.level.block.state.properties.BlockSetType ALLUMINITE = register(
            new net.minecraft.world.level.block.state.properties.BlockSetType(
                    "alluminite",
                    true,
                    false,
                    true,
                    BlockSetType.PressurePlateSensitivity.MOBS,
                    SoundType.METAL,
                    SoundEvents.IRON_DOOR_CLOSE,
                    SoundEvents.IRON_DOOR_OPEN,
                    SoundEvents.IRON_TRAPDOOR_CLOSE,
                    SoundEvents.IRON_TRAPDOOR_OPEN,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
                    SoundEvents.STONE_BUTTON_CLICK_OFF,
                    SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );

    public static final net.minecraft.world.level.block.state.properties.BlockSetType LUMINIUM = register(
            new net.minecraft.world.level.block.state.properties.BlockSetType(
                    "luminium",
                    true,
                    true,
                    true,
                    BlockSetType.PressurePlateSensitivity.EVERYTHING,
                    SoundType.CALCITE,
                    SoundEvents.IRON_DOOR_CLOSE,
                    SoundEvents.IRON_DOOR_OPEN,
                    SoundEvents.IRON_TRAPDOOR_CLOSE,
                    SoundEvents.IRON_TRAPDOOR_OPEN,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_OFF,
                    SoundEvents.STONE_PRESSURE_PLATE_CLICK_ON,
                    SoundEvents.STONE_BUTTON_CLICK_OFF,
                    SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );

    public static final net.minecraft.world.level.block.state.properties.BlockSetType MUD = register(
            new net.minecraft.world.level.block.state.properties.BlockSetType(
                    "dried_mud",
                    true,
                    true,
                    true,
                    BlockSetType.PressurePlateSensitivity.EVERYTHING,
                    SoundType.PACKED_MUD,
                    SoundEvents.BAMBOO_WOOD_DOOR_CLOSE,
                    SoundEvents.BAMBOO_WOOD_DOOR_OPEN,
                    SoundEvents.BAMBOO_WOOD_TRAPDOOR_CLOSE,
                    SoundEvents.BAMBOO_WOOD_TRAPDOOR_OPEN,
                    SoundEvents.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_OFF,
                    SoundEvents.BAMBOO_WOOD_PRESSURE_PLATE_CLICK_ON,
                    SoundEvents.BAMBOO_WOOD_BUTTON_CLICK_OFF,
                    SoundEvents.BAMBOO_WOOD_BUTTON_CLICK_ON
            )
    );

    public static final net.minecraft.world.level.block.state.properties.BlockSetType OBSIDIAN_BRICK = register(
            new net.minecraft.world.level.block.state.properties.BlockSetType(
                    "obsidian_brick",
                    true,
                    false,
                    false,
                    BlockSetType.PressurePlateSensitivity.MOBS,
                    SoundType.STONE,
                    SoundEvents.IRON_DOOR_CLOSE,
                    SoundEvents.IRON_DOOR_OPEN,
                    SoundEvents.IRON_TRAPDOOR_CLOSE,
                    SoundEvents.IRON_TRAPDOOR_OPEN,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_OFF,
                    SoundEvents.METAL_PRESSURE_PLATE_CLICK_ON,
                    SoundEvents.STONE_BUTTON_CLICK_OFF,
                    SoundEvents.STONE_BUTTON_CLICK_ON
            )
    );

    public static net.minecraft.world.level.block.state.properties.BlockSetType register(net.minecraft.world.level.block.state.properties.BlockSetType pValue) {
        TYPES.put(pValue.name(), pValue);
        return pValue;
    }

    public static Stream<net.minecraft.world.level.block.state.properties.BlockSetType> values() {
        return TYPES.values().stream();
    }
}