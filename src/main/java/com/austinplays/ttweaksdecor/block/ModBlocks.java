package com.austinplays.ttweaksdecor.block;

import com.austinplays.ttweaksdecor.TTweaksDecor;
import com.austinplays.ttweaksdecor.block.custom.ModBlockSetType;
import com.austinplays.ttweaksdecor.item.ModItems;
import com.austinplays.ttweaksdecor.util.ModWoodTypes;
import com.bungy.twindlingtweaks.block.custom.fuel.ModFuelBlockItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, TTweaksDecor.MOD_ID);

    public static final RegistryObject<Block> DRIED_MUD_BRICKS = registerBlock("dried_mud_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> DRIED_MUD_STAIRS = registerFuelBlock("dried_mud_stairs",
            () -> new StairBlock(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> DRIED_MUD_SLAB = registerBlock("dried_mud_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get())));

    public static final RegistryObject<WallBlock> DRIED_MUD_WALL = registerBlock("dried_mud_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> DRIED_MUD_BUTTON = registerBlock("dried_mud_button",
            () -> new ButtonBlock(ModBlockSetType.MUD, 30,
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> DRIED_MUD_PRESSURE_PLATE = registerBlock("dried_mud_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.MUD, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> DRIED_MUD_FENCE = registerBlock("dried_mud_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> DRIED_MUD_FENCE_GATE = registerBlock("dried_mud_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.DRIED_MUD, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> DRIED_MUD_BRICK_STAIRS = registerFuelBlock("dried_mud_brick_stairs",
            () -> new StairBlock(ModBlocks.DRIED_MUD_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> DRIED_MUD_BRICK_SLAB = registerBlock("dried_mud_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get())));

    public static final RegistryObject<WallBlock> DRIED_MUD_BRICK_WALL = registerBlock("dried_mud_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> DRIED_MUD_BRICK_BUTTON = registerBlock("dried_mud_brick_button",
            () -> new ButtonBlock(ModBlockSetType.MUD, 30,
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.DRIED_MUD_BRICKS.get())));

    public static final RegistryObject<Block> DRIED_MUD_BRICK_PRESSURE_PLATE = registerBlock("dried_mud_brick_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.MUD, BlockBehaviour.Properties.ofFullCopy(ModBlocks.DRIED_MUD_BRICKS.get())));

    public static final RegistryObject<Block> DRIED_MUD_BRICK_FENCE = registerBlock("dried_mud_brick_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.DRIED_MUD_BRICKS.get())));

    public static final RegistryObject<Block> DRIED_MUD_BRICK_FENCE_GATE = registerBlock("dried_mud_brick_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.DRIED_MUD_BRICK, BlockBehaviour.Properties.ofFullCopy(ModBlocks.DRIED_MUD_BRICKS.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_BRICKS = registerLesserFuelBlock("compressed_mud_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_STAIRS = registerLesserFuelBlock("compressed_mud_stairs",
            () -> new StairBlock(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_SLAB = registerLesserFuelBlock("compressed_mud_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get())));

    public static final RegistryObject<WallBlock> COMPRESSED_MUD_WALL = registerLesserFuelBlock("compressed_mud_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_BUTTON = registerLesserFuelBlock("compressed_mud_button",
            () -> new ButtonBlock(ModBlockSetType.MUD, 30,
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_PRESSURE_PLATE = registerLesserFuelBlock("compressed_mud_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.MUD, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_FENCE = registerLesserFuelBlock("compressed_mud_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_FENCE_GATE = registerLesserFuelBlock("compressed_mud_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.COMPRESSED_MUD, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_BRICK_STAIRS = registerLesserFuelBlock("compressed_mud_brick_stairs",
            () -> new StairBlock(ModBlocks.COMPRESSED_MUD_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_BRICK_SLAB = registerLesserFuelBlock("compressed_mud_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get())));

    public static final RegistryObject<WallBlock> COMPRESSED_MUD_BRICK_WALL = registerLesserFuelBlock("compressed_mud_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_BRICK_BUTTON = registerBlock("compressed_mud_brick_button",
            () -> new ButtonBlock(ModBlockSetType.MUD, 30,
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.COMPRESSED_MUD_BRICKS.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_BRICK_PRESSURE_PLATE = registerBlock("compressed_mud_brick_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.MUD, BlockBehaviour.Properties.ofFullCopy(ModBlocks.COMPRESSED_MUD_BRICKS.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_BRICK_FENCE = registerBlock("compressed_mud_brick_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.COMPRESSED_MUD_BRICKS.get())));

    public static final RegistryObject<Block> COMPRESSED_MUD_BRICK_FENCE_GATE = registerBlock("compressed_mud_brick_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.COMPRESSED_MUD_BRICK, BlockBehaviour.Properties.ofFullCopy(ModBlocks.COMPRESSED_MUD_BRICKS.get())));

    public static final RegistryObject<Block> ALLUMINITE_BRICKS = registerBlock("alluminite_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<Block> ALLUMINITE_STAIRS = registerFuelBlock("alluminite_stairs",
            () -> new StairBlock(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<Block> ALLUMINITE_SLAB = registerBlock("alluminite_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<WallBlock> ALLUMINITE_WALL = registerBlock("alluminite_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<Block> ALLUMINITE_BUTTON = registerBlock("alluminite_button",
            () -> new ButtonBlock(ModBlockSetType.ALLUMINITE, 30,
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<Block> ALLUMINITE_PRESSURE_PLATE = registerBlock("alluminite_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.ALLUMINITE, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<Block> ALLUMINITE_FENCE = registerBlock("alluminite_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<Block> ALLUMINITE_FENCE_GATE = registerBlock("alluminite_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.ALLUMINITE, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<Block> ALLUMINITE_DOOR = registerBlock("alluminite_door",
            () -> new DoorBlock(ModBlockSetType.ALLUMINITE, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get()).noOcclusion()));

    public static final RegistryObject<Block> ALLUMINITE_TRAPDOOR = registerBlock("alluminite_trapdoor",
            () -> new TrapDoorBlock(ModBlockSetType.ALLUMINITE, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get()).sound(SoundType.WOOD).strength(2F).noOcclusion()));

    public static final RegistryObject<Block> ALLUMINITE_BRICK_STAIRS = registerFuelBlock("alluminite_brick_stairs",
            () -> new StairBlock(ModBlocks.ALLUMINITE_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<Block> ALLUMINITE_BRICK_SLAB = registerBlock("alluminite_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<WallBlock> ALLUMINITE_BRICK_WALL = registerBlock("alluminite_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<Block> ALLUMINITE_BRICK_BUTTON = registerBlock("alluminite_brick_button",
            () -> new ButtonBlock(ModBlockSetType.ALLUMINITE, 30,
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.ALLUMINITE_BRICKS.get())));

    public static final RegistryObject<Block> ALLUMINITE_BRICK_PRESSURE_PLATE = registerBlock("alluminite_brick_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.ALLUMINITE, BlockBehaviour.Properties.ofFullCopy(ModBlocks.ALLUMINITE_BRICKS.get())));

    public static final RegistryObject<Block> ALLUMINITE_BRICK_FENCE = registerBlock("alluminite_brick_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.ALLUMINITE_BRICKS.get())));

    public static final RegistryObject<Block> ALLUMINITE_BRICK_FENCE_GATE = registerBlock("alluminite_brick_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.ALLUMINITE_BRICK, BlockBehaviour.Properties.ofFullCopy(ModBlocks.ALLUMINITE_BRICKS.get())));

    public static final RegistryObject<Block> ALLUMINITE_PILLAR = registerBlock("alluminite_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<Block> CUT_ALLUMINITE_PILLAR = registerBlock("cut_alluminite_pillar",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get())));

    public static final RegistryObject<Block> ALLUMINITE_PILLAR_STAIRS = registerBlock("alluminite_pillar_stairs",
            () -> new StairBlock(ModBlocks.ALLUMINITE_PILLAR.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.ALLUMINITE_PILLAR.get())));

    public static final RegistryObject<Block> ALLUMINITE_PILLAR_SLAB = registerBlock("alluminite_pillar_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.ALLUMINITE_PILLAR.get())));

    public static final RegistryObject<WallBlock> ALLUMINITE_PILLAR_WALL = registerBlock("alluminite_pillar_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.ALLUMINITE_PILLAR.get())));

    public static final RegistryObject<Block> ALLUMINITE_PILLAR_BUTTON = registerBlock("alluminite_pillar_button",
            () -> new ButtonBlock(ModBlockSetType.ALLUMINITE, 30,
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.ALLUMINITE_PILLAR.get())));

    public static final RegistryObject<Block> ALLUMINITE_PILLAR_PRESSURE_PLATE = registerBlock("alluminite_pillar_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.ALLUMINITE, BlockBehaviour.Properties.ofFullCopy(ModBlocks.ALLUMINITE_PILLAR.get())));

    public static final RegistryObject<Block> ALLUMINITE_PILLAR_FENCE = registerBlock("alluminite_pillar_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.ALLUMINITE_PILLAR.get())));

    public static final RegistryObject<Block> ALLUMINITE_PILLAR_FENCE_GATE = registerBlock("alluminite_pillar_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.ALLUMINITE_PILLAR, BlockBehaviour.Properties.ofFullCopy(ModBlocks.ALLUMINITE_PILLAR.get())));

    public static final RegistryObject<Block> LUMINIUM_BRICKS = registerBlock("luminium_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<Block> LUMINIUM_STAIRS = registerFuelBlock("luminium_stairs",
            () -> new StairBlock(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<Block> LUMINIUM_SLAB = registerBlock("luminium_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<WallBlock> LUMINIUM_WALL = registerBlock("luminium_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<Block> LUMINIUM_BUTTON = registerBlock("luminium_button",
            () -> new ButtonBlock(ModBlockSetType.LUMINIUM, 30,
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<Block> LUMINIUM_PRESSURE_PLATE = registerBlock("luminium_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.LUMINIUM, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<Block> LUMINIUM_FENCE = registerBlock("luminium_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<Block> LUMINIUM_FENCE_GATE = registerBlock("luminium_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.LUMINIUM, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<Block> LUMINIUM_DOOR = registerBlock("luminium_door",
            () -> new DoorBlock(ModBlockSetType.LUMINIUM, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get()).noOcclusion()));

    public static final RegistryObject<Block> LUMINIUM_TRAPDOOR = registerBlock("luminium_trapdoor",
            () -> new TrapDoorBlock(ModBlockSetType.LUMINIUM, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get()).sound(SoundType.WOOD).strength(2F).noOcclusion()));

    public static final RegistryObject<Block> LUMINIUM_BRICK_STAIRS = registerFuelBlock("luminium_brick_stairs",
            () -> new StairBlock(ModBlocks.LUMINIUM_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<Block> LUMINIUM_BRICK_SLAB = registerBlock("luminium_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<WallBlock> LUMINIUM_BRICK_WALL = registerBlock("luminium_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<Block> LUMINIUM_BRICK_BUTTON = registerBlock("luminium_brick_button",
            () -> new ButtonBlock(ModBlockSetType.LUMINIUM, 30,
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.LUMINIUM_BRICKS.get())));

    public static final RegistryObject<Block> LUMINIUM_BRICK_PRESSURE_PLATE = registerBlock("luminium_brick_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.LUMINIUM, BlockBehaviour.Properties.ofFullCopy(ModBlocks.LUMINIUM_BRICKS.get())));

    public static final RegistryObject<Block> LUMINIUM_BRICK_FENCE = registerBlock("luminium_brick_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.LUMINIUM_BRICKS.get())));

    public static final RegistryObject<Block> LUMINIUM_BRICK_FENCE_GATE = registerBlock("luminium_brick_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.LUMINIUM_BRICK, BlockBehaviour.Properties.ofFullCopy(ModBlocks.LUMINIUM_BRICKS.get())));

    public static final RegistryObject<Block> CUT_LUMINIUM_PILLAR = registerBlock("cut_luminium_pillar",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<Block> LUMINIUM_PILLAR = registerBlock("luminium_pillar",
            () -> new RotatedPillarBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get())));

    public static final RegistryObject<Block> LUMINIUM_PILLAR_STAIRS = registerBlock("luminium_pillar_stairs",
            () -> new StairBlock(ModBlocks.LUMINIUM_PILLAR.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.LUMINIUM_PILLAR.get())));

    public static final RegistryObject<Block> LUMINIUM_PILLAR_SLAB = registerBlock("luminium_pillar_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.LUMINIUM_PILLAR.get())));

    public static final RegistryObject<WallBlock> LUMINIUM_PILLAR_WALL = registerBlock("luminium_pillar_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.LUMINIUM_PILLAR.get())));

    public static final RegistryObject<Block> LUMINIUM_PILLAR_BUTTON = registerBlock("luminium_pillar_button",
            () -> new ButtonBlock(ModBlockSetType.LUMINIUM, 30,
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.LUMINIUM_PILLAR.get())));

    public static final RegistryObject<Block> LUMINIUM_PILLAR_PRESSURE_PLATE = registerBlock("luminium_pillar_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.LUMINIUM, BlockBehaviour.Properties.ofFullCopy(ModBlocks.LUMINIUM_PILLAR.get())));

    public static final RegistryObject<Block> LUMINIUM_PILLAR_FENCE = registerBlock("luminium_pillar_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.LUMINIUM_PILLAR.get())));

    public static final RegistryObject<Block> LUMINIUM_PILLAR_FENCE_GATE = registerBlock("luminium_pillar_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.LUMINIUM_PILLAR, BlockBehaviour.Properties.ofFullCopy(ModBlocks.LUMINIUM_PILLAR.get())));

    public static final RegistryObject<Block> OBSIDIAN_STAIRS = registerFuelBlock("obsidian_stairs",
            () -> new StairBlock(Blocks.OBSIDIAN.defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)));

    public static final RegistryObject<Block> OBSIDIAN_SLAB = registerBlock("obsidian_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)));

    public static final RegistryObject<WallBlock> OBSIDIAN_WALL = registerBlock("obsidian_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)));

    public static final RegistryObject<Block> OBSIDIAN_BUTTON = registerBlock("obsidian_button",
            () -> new ButtonBlock(ModBlockSetType.OBSIDIAN_BRICK, 30,
                    BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)));

    public static final RegistryObject<Block> OBSIDIAN_PRESSURE_PLATE = registerBlock("obsidian_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.OBSIDIAN_BRICK, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)));

    public static final RegistryObject<Block> OBSIDIAN_FENCE = registerBlock("obsidian_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)));

    public static final RegistryObject<Block> OBSIDIAN_FENCE_GATE = registerBlock("obsidian_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.OBSIDIAN, BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)));

    public static final RegistryObject<Block> OBSIDIAN_BRICKS = registerBlock("obsidian_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)));

    public static final RegistryObject<Block> OBSIDIAN_BRICK_STAIRS = registerFuelBlock("obsidian_brick_stairs",
            () -> new StairBlock(ModBlocks.OBSIDIAN_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<Block> OBSIDIAN_BRICK_SLAB = registerBlock("obsidian_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<WallBlock> OBSIDIAN_BRICK_WALL = registerBlock("obsidian_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<Block> OBSIDIAN_BRICK_BUTTON = registerBlock("obsidian_brick_button",
            () -> new ButtonBlock(ModBlockSetType.OBSIDIAN_BRICK, 30,
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<Block> OBSIDIAN_BRICK_PRESSURE_PLATE = registerBlock("obsidian_brick_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.OBSIDIAN_BRICK, BlockBehaviour.Properties.ofFullCopy(ModBlocks.OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<Block> OBSIDIAN_BRICK_FENCE = registerBlock("obsidian_brick_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<Block> OBSIDIAN_BRICK_FENCE_GATE = registerBlock("obsidian_brick_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.OBSIDIAN_BRICK, BlockBehaviour.Properties.ofFullCopy(ModBlocks.OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_STAIRS = registerFuelBlock("reinforced_obsidian_stairs",
            () -> new StairBlock(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_SLAB = registerBlock("reinforced_obsidian_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get())));

    public static final RegistryObject<WallBlock> REINFORCED_OBSIDIAN_WALL = registerBlock("reinforced_obsidian_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_BUTTON = registerBlock("reinforced_obsidian_button",
            () -> new ButtonBlock(ModBlockSetType.OBSIDIAN_BRICK, 30,
                    BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_PRESSURE_PLATE = registerBlock("reinforced_obsidian_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.OBSIDIAN_BRICK, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_FENCE = registerBlock("reinforced_obsidian_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_FENCE_GATE = registerBlock("reinforced_obsidian_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.REINFORCED_OBSIDIAN, BlockBehaviour.Properties.ofFullCopy(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_BRICKS = registerBlock("reinforced_obsidian_bricks",
            () -> new Block(BlockBehaviour.Properties.ofFullCopy(Blocks.OBSIDIAN)));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_BRICK_STAIRS = registerFuelBlock("reinforced_obsidian_brick_stairs",
            () -> new StairBlock(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get().defaultBlockState(),
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_BRICK_SLAB = registerBlock("reinforced_obsidian_brick_slab",
            () -> new SlabBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<WallBlock> REINFORCED_OBSIDIAN_BRICK_WALL = registerBlock("reinforced_obsidian_brick_wall",
            () -> new WallBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_BRICK_BUTTON = registerBlock("reinforced_obsidian_brick_button",
            () -> new ButtonBlock(ModBlockSetType.OBSIDIAN_BRICK, 30,
                    BlockBehaviour.Properties.ofFullCopy(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_BRICK_PRESSURE_PLATE = registerBlock("reinforced_obsidian_brick_pressure_plate",
            () -> new PressurePlateBlock(ModBlockSetType.OBSIDIAN_BRICK, BlockBehaviour.Properties.ofFullCopy(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_BRICK_FENCE = registerBlock("reinforced_obsidian_brick_fence",
            () -> new FenceBlock(BlockBehaviour.Properties.ofFullCopy(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get())));

    public static final RegistryObject<Block> REINFORCED_OBSIDIAN_BRICK_FENCE_GATE = registerBlock("reinforced_obsidian_brick_fence_gate",
            () -> new FenceGateBlock(ModWoodTypes.REINFORCED_OBSIDIAN_BRICK, BlockBehaviour.Properties.ofFullCopy(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get())));
    
    private static <T extends Block> RegistryObject<T> registerBlockWithoutBlockItem(String name, Supplier<T> block) {
        return BLOCKS.register(name, block);
    }

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(),
                new Item.Properties()));
    }

    private static <T extends Block> RegistryObject<Item> registerFuelBlockItem(String name, RegistryObject<T> block){
        return ModItems.ITEMS.register(name, ()->new ModFuelBlockItem(block.get(),new Item.Properties(),300));
    }
    private static <T extends Block> RegistryObject<Item> registerLesserFuelBlockItem(String name, RegistryObject<T> block){
        return ModItems.ITEMS.register(name, ()->new ModFuelBlockItem(block.get(),new Item.Properties(),100));
    }
    private static <T extends Block> RegistryObject<T> registerFuelBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerFuelBlockItem(name, toReturn);
        return toReturn;
    }
    private static <T extends Block> RegistryObject<T> registerLesserFuelBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerLesserFuelBlockItem(name, toReturn);
        return toReturn;
    }

    public static void register(IEventBus eventBus) {BLOCKS.register(eventBus);
    }
}
