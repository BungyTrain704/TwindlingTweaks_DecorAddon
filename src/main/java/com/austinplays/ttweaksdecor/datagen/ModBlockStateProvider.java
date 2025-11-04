package com.austinplays.ttweaksdecor.datagen;


import com.austinplays.ttweaksdecor.TTweaksDecor;
import com.austinplays.ttweaksdecor.block.ModBlocks;
import com.google.gson.JsonElement;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.data.models.blockstates.BlockStateGenerator;
import net.minecraft.data.models.model.TexturedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.*;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, TTweaksDecor.MOD_ID, exFileHelper);
        final Consumer<BlockStateGenerator> blockStateOutput;
        final BiConsumer<ResourceLocation, Supplier<JsonElement>> modelOutput;
    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.ALLUMINITE_BRICKS);
        blockWithItem(ModBlocks.CUT_ALLUMINITE_PILLAR);
        blockWithItem(ModBlocks.LUMINIUM_BRICKS);
        blockWithItem(ModBlocks.CUT_LUMINIUM_PILLAR);
        blockWithItem(ModBlocks.OBSIDIAN_BRICKS);
        blockWithItem(ModBlocks.REINFORCED_OBSIDIAN_BRICKS);
        blockWithItem(ModBlocks.DRIED_MUD_BRICKS);
        blockWithItem(ModBlocks.COMPRESSED_MUD_BRICKS);

        stairsBlock(((StairBlock) ModBlocks.ALLUMINITE_STAIRS.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get()));
        slabBlock(((SlabBlock) ModBlocks.ALLUMINITE_SLAB.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get()));
        wallBlock(ModBlocks.ALLUMINITE_WALL.get(), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get()));

        buttonBlock(((ButtonBlock) ModBlocks.ALLUMINITE_BUTTON.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.ALLUMINITE_PRESSURE_PLATE.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK.get()));

        doorBlockWithRenderType(((DoorBlock) ModBlocks.ALLUMINITE_DOOR.get()), modLoc("block/alluminite_door_bottom"), modLoc("block/alluminite_door_top"), "cutout");
        trapdoorBlockWithRenderType(((TrapDoorBlock) ModBlocks.ALLUMINITE_TRAPDOOR.get()), modLoc("block/alluminite_trapdoor"), true, "cutout");

        stairsBlock(((StairBlock) ModBlocks.ALLUMINITE_PILLAR_STAIRS.get()), blockTexture(ModBlocks.CUT_ALLUMINITE_PILLAR.get()));
        slabBlock(((SlabBlock) ModBlocks.ALLUMINITE_PILLAR_SLAB.get()), blockTexture(ModBlocks.CUT_ALLUMINITE_PILLAR.get()), blockTexture(ModBlocks.CUT_ALLUMINITE_PILLAR.get()));
        wallBlock(ModBlocks.ALLUMINITE_PILLAR_WALL.get(), blockTexture(ModBlocks.CUT_ALLUMINITE_PILLAR.get()));

        buttonBlock(((ButtonBlock) ModBlocks.ALLUMINITE_PILLAR_BUTTON.get()), blockTexture(ModBlocks.CUT_ALLUMINITE_PILLAR.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.ALLUMINITE_PILLAR_PRESSURE_PLATE.get()), blockTexture(ModBlocks.CUT_ALLUMINITE_PILLAR.get()));

        customFenceBlock((FenceBlock) ModBlocks.ALLUMINITE_PILLAR_FENCE.get(), blockTexture(ModBlocks.CUT_ALLUMINITE_PILLAR.get()));
        customFenceGateBlock((FenceGateBlock) ModBlocks.ALLUMINITE_PILLAR_FENCE_GATE.get(), blockTexture(ModBlocks.CUT_ALLUMINITE_PILLAR.get()));

        stairsBlock(((StairBlock) ModBlocks.ALLUMINITE_BRICK_STAIRS.get()), blockTexture(ModBlocks.ALLUMINITE_BRICKS.get()));
        slabBlock(((SlabBlock) ModBlocks.ALLUMINITE_BRICK_SLAB.get()), blockTexture(ModBlocks.ALLUMINITE_BRICKS.get()), blockTexture(ModBlocks.ALLUMINITE_BRICKS.get()));
        wallBlock(ModBlocks.ALLUMINITE_BRICK_WALL.get(), blockTexture(ModBlocks.ALLUMINITE_BRICKS.get()));

        buttonBlock(((ButtonBlock) ModBlocks.ALLUMINITE_BRICK_BUTTON.get()), blockTexture(ModBlocks.ALLUMINITE_BRICKS.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.ALLUMINITE_BRICK_PRESSURE_PLATE.get()), blockTexture(ModBlocks.ALLUMINITE_BRICKS.get()));

        customFenceBlock((FenceBlock) ModBlocks.ALLUMINITE_BRICK_FENCE.get(), modLoc("block/alluminite_bricks"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.ALLUMINITE_BRICK_FENCE_GATE.get(), modLoc("block/alluminite_bricks"));

        customFenceBlock((FenceBlock) ModBlocks.ALLUMINITE_FENCE.get(), ResourceLocation.fromNamespaceAndPath("twindlingtweaks", "block/alluminite_block"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.ALLUMINITE_FENCE_GATE.get(), ResourceLocation.fromNamespaceAndPath("twindlingtweaks", "block/alluminite_block"));

        stairsBlock(((StairBlock) ModBlocks.LUMINIUM_STAIRS.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get()));
        slabBlock(((SlabBlock) ModBlocks.LUMINIUM_SLAB.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get()));
        wallBlock(ModBlocks.LUMINIUM_WALL.get(), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get()));

        buttonBlock(((ButtonBlock) ModBlocks.LUMINIUM_BUTTON.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.LUMINIUM_PRESSURE_PLATE.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK.get()));

        doorBlockWithRenderType(((DoorBlock) ModBlocks.LUMINIUM_DOOR.get()), modLoc("block/luminium_door_bottom"), modLoc("block/luminium_door_top"), "cutout");
        trapdoorBlockWithRenderType(((TrapDoorBlock) ModBlocks.LUMINIUM_TRAPDOOR.get()), modLoc("block/luminium_trapdoor"), true, "cutout");

        customFenceBlock((FenceBlock) ModBlocks.LUMINIUM_FENCE.get(), ResourceLocation.fromNamespaceAndPath("twindlingtweaks", "block/luminium_block"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.LUMINIUM_FENCE_GATE.get(), ResourceLocation.fromNamespaceAndPath("twindlingtweaks", "block/luminium_block"));

        stairsBlock(((StairBlock) ModBlocks.LUMINIUM_BRICK_STAIRS.get()), blockTexture(ModBlocks.LUMINIUM_BRICKS.get()));
        slabBlock(((SlabBlock) ModBlocks.LUMINIUM_BRICK_SLAB.get()), blockTexture(ModBlocks.LUMINIUM_BRICKS.get()), blockTexture(ModBlocks.LUMINIUM_BRICKS.get()));
        wallBlock(ModBlocks.LUMINIUM_BRICK_WALL.get(), blockTexture(ModBlocks.LUMINIUM_BRICKS.get()));

        buttonBlock(((ButtonBlock) ModBlocks.LUMINIUM_BRICK_BUTTON.get()), blockTexture(ModBlocks.LUMINIUM_BRICKS.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.LUMINIUM_BRICK_PRESSURE_PLATE.get()), blockTexture(ModBlocks.LUMINIUM_BRICKS.get()));

        customFenceBlock((FenceBlock) ModBlocks.LUMINIUM_BRICK_FENCE.get(), modLoc("block/luminium_bricks"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.LUMINIUM_BRICK_FENCE_GATE.get(), modLoc("block/luminium_bricks"));

        stairsBlock(((StairBlock) ModBlocks.LUMINIUM_PILLAR_STAIRS.get()), blockTexture(ModBlocks.CUT_LUMINIUM_PILLAR.get()));
        slabBlock(((SlabBlock) ModBlocks.LUMINIUM_PILLAR_SLAB.get()), blockTexture(ModBlocks.CUT_LUMINIUM_PILLAR.get()), blockTexture(ModBlocks.CUT_LUMINIUM_PILLAR.get()));
        wallBlock(ModBlocks.LUMINIUM_PILLAR_WALL.get(), blockTexture(ModBlocks.CUT_LUMINIUM_PILLAR.get()));

        buttonBlock(((ButtonBlock) ModBlocks.LUMINIUM_PILLAR_BUTTON.get()), blockTexture(ModBlocks.CUT_LUMINIUM_PILLAR.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.LUMINIUM_PILLAR_PRESSURE_PLATE.get()), blockTexture(ModBlocks.CUT_LUMINIUM_PILLAR.get()));

        customFenceBlock((FenceBlock) ModBlocks.LUMINIUM_PILLAR_FENCE.get(), blockTexture(ModBlocks.CUT_LUMINIUM_PILLAR.get()));
        customFenceGateBlock((FenceGateBlock) ModBlocks.LUMINIUM_PILLAR_FENCE_GATE.get(), blockTexture(ModBlocks.CUT_LUMINIUM_PILLAR.get()));

        stairsBlock(((StairBlock) ModBlocks.DRIED_MUD_STAIRS.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get()));
        slabBlock(((SlabBlock) ModBlocks.DRIED_MUD_SLAB.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get()));
        wallBlock(ModBlocks.DRIED_MUD_WALL.get(), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get()));

        buttonBlock(((ButtonBlock) ModBlocks.DRIED_MUD_BUTTON.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.DRIED_MUD_PRESSURE_PLATE.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK.get()));

        customFenceBlock((FenceBlock) ModBlocks.DRIED_MUD_FENCE.get(), ResourceLocation.fromNamespaceAndPath("twindlingtweaks", "block/dried_mud_block"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.DRIED_MUD_FENCE_GATE.get(), ResourceLocation.fromNamespaceAndPath("twindlingtweaks", "block/dried_mud_block"));

        stairsBlock(((StairBlock) ModBlocks.DRIED_MUD_BRICK_STAIRS.get()), blockTexture(ModBlocks.DRIED_MUD_BRICKS.get()));
        slabBlock(((SlabBlock) ModBlocks.DRIED_MUD_BRICK_SLAB.get()), blockTexture(ModBlocks.DRIED_MUD_BRICKS.get()), blockTexture(ModBlocks.DRIED_MUD_BRICKS.get()));
        wallBlock(ModBlocks.DRIED_MUD_BRICK_WALL.get(), blockTexture(ModBlocks.DRIED_MUD_BRICKS.get()));

        buttonBlock(((ButtonBlock) ModBlocks.DRIED_MUD_BRICK_BUTTON.get()), blockTexture(ModBlocks.DRIED_MUD_BRICKS.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.DRIED_MUD_BRICK_PRESSURE_PLATE.get()), blockTexture(ModBlocks.DRIED_MUD_BRICKS.get()));

        customFenceBlock((FenceBlock) ModBlocks.DRIED_MUD_BRICK_FENCE.get(), modLoc("block/dried_mud_bricks"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.DRIED_MUD_BRICK_FENCE_GATE.get(), modLoc("block/dried_mud_bricks"));

        stairsBlock(((StairBlock) ModBlocks.COMPRESSED_MUD_STAIRS.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get()));
        slabBlock(((SlabBlock) ModBlocks.COMPRESSED_MUD_SLAB.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get()));
        wallBlock(ModBlocks.COMPRESSED_MUD_WALL.get(), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get()));

        buttonBlock(((ButtonBlock) ModBlocks.COMPRESSED_MUD_BUTTON.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.COMPRESSED_MUD_PRESSURE_PLATE.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK.get()));

        customFenceBlock((FenceBlock) ModBlocks.COMPRESSED_MUD_FENCE.get(), ResourceLocation.fromNamespaceAndPath("twindlingtweaks", "block/compressed_mud_block"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.COMPRESSED_MUD_FENCE_GATE.get(), ResourceLocation.fromNamespaceAndPath("twindlingtweaks", "block/compressed_mud_block"));

        stairsBlock(((StairBlock) ModBlocks.COMPRESSED_MUD_BRICK_STAIRS.get()), blockTexture(ModBlocks.COMPRESSED_MUD_BRICKS.get()));
        slabBlock(((SlabBlock) ModBlocks.COMPRESSED_MUD_BRICK_SLAB.get()), blockTexture(ModBlocks.COMPRESSED_MUD_BRICKS.get()), blockTexture(ModBlocks.COMPRESSED_MUD_BRICKS.get()));
        wallBlock(ModBlocks.COMPRESSED_MUD_BRICK_WALL.get(), blockTexture(ModBlocks.COMPRESSED_MUD_BRICKS.get()));

        buttonBlock(((ButtonBlock) ModBlocks.COMPRESSED_MUD_BRICK_BUTTON.get()), blockTexture(ModBlocks.COMPRESSED_MUD_BRICKS.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.COMPRESSED_MUD_BRICK_PRESSURE_PLATE.get()), blockTexture(ModBlocks.COMPRESSED_MUD_BRICKS.get()));

        customFenceBlock((FenceBlock) ModBlocks.COMPRESSED_MUD_BRICK_FENCE.get(), modLoc("block/compressed_mud_bricks"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.COMPRESSED_MUD_BRICK_FENCE_GATE.get(), modLoc("block/compressed_mud_bricks"));

        stairsBlock(((StairBlock) ModBlocks.OBSIDIAN_STAIRS.get()), blockTexture(Blocks.OBSIDIAN));
        slabBlock(((SlabBlock) ModBlocks.OBSIDIAN_SLAB.get()), blockTexture(Blocks.OBSIDIAN), blockTexture(Blocks.OBSIDIAN));
        wallBlock(ModBlocks.OBSIDIAN_WALL.get(), blockTexture(Blocks.OBSIDIAN));

        buttonBlock(((ButtonBlock) ModBlocks.OBSIDIAN_BUTTON.get()), blockTexture(Blocks.OBSIDIAN));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.OBSIDIAN_PRESSURE_PLATE.get()), blockTexture(Blocks.OBSIDIAN));

        customFenceBlock((FenceBlock) ModBlocks.OBSIDIAN_FENCE.get(), ResourceLocation.fromNamespaceAndPath("minecraft", "block/obsidian"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.OBSIDIAN_FENCE_GATE.get(), ResourceLocation.fromNamespaceAndPath("minecraft", "block/obsidian"));

        stairsBlock(((StairBlock) ModBlocks.OBSIDIAN_BRICK_STAIRS.get()), blockTexture(ModBlocks.OBSIDIAN_BRICKS.get()));
        slabBlock(((SlabBlock) ModBlocks.OBSIDIAN_BRICK_SLAB.get()), blockTexture(ModBlocks.OBSIDIAN_BRICKS.get()), blockTexture(ModBlocks.OBSIDIAN_BRICKS.get()));
        wallBlock(ModBlocks.OBSIDIAN_BRICK_WALL.get(), blockTexture(ModBlocks.OBSIDIAN_BRICKS.get()));

        buttonBlock(((ButtonBlock) ModBlocks.OBSIDIAN_BRICK_BUTTON.get()), blockTexture(ModBlocks.OBSIDIAN_BRICKS.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.OBSIDIAN_BRICK_PRESSURE_PLATE.get()), blockTexture(ModBlocks.OBSIDIAN_BRICKS.get()));

        customFenceBlock((FenceBlock) ModBlocks.OBSIDIAN_BRICK_FENCE.get(), modLoc("block/obsidian_bricks"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.OBSIDIAN_BRICK_FENCE_GATE.get(), modLoc("block/obsidian_bricks"));

        stairsBlock(((StairBlock) ModBlocks.REINFORCED_OBSIDIAN_STAIRS.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get()));
        slabBlock(((SlabBlock) ModBlocks.REINFORCED_OBSIDIAN_SLAB.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get()));
        wallBlock(ModBlocks.REINFORCED_OBSIDIAN_WALL.get(), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get()));

        buttonBlock(((ButtonBlock) ModBlocks.REINFORCED_OBSIDIAN_BUTTON.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.REINFORCED_OBSIDIAN_PRESSURE_PLATE.get()), blockTexture(com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN.get()));

        customFenceBlock((FenceBlock) ModBlocks.REINFORCED_OBSIDIAN_FENCE.get(), ResourceLocation.fromNamespaceAndPath("twindlingtweaks", "block/reinforced_obsidian"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.REINFORCED_OBSIDIAN_FENCE_GATE.get(), ResourceLocation.fromNamespaceAndPath("twindlingtweaks", "block/reinforced_obsidian"));

        stairsBlock(((StairBlock) ModBlocks.REINFORCED_OBSIDIAN_BRICK_STAIRS.get()), blockTexture(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get()));
        slabBlock(((SlabBlock) ModBlocks.REINFORCED_OBSIDIAN_BRICK_SLAB.get()), blockTexture(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get()), blockTexture(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get()));
        wallBlock(ModBlocks.REINFORCED_OBSIDIAN_BRICK_WALL.get(), blockTexture(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get()));

        buttonBlock(((ButtonBlock) ModBlocks.REINFORCED_OBSIDIAN_BRICK_BUTTON.get()), blockTexture(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get()));
        pressurePlateBlock(((PressurePlateBlock) ModBlocks.REINFORCED_OBSIDIAN_BRICK_PRESSURE_PLATE.get()), blockTexture(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get()));

        customFenceBlock((FenceBlock) ModBlocks.REINFORCED_OBSIDIAN_BRICK_FENCE.get(), modLoc("block/reinforced_obsidian_bricks"));
        customFenceGateBlock((FenceGateBlock) ModBlocks.REINFORCED_OBSIDIAN_BRICK_FENCE_GATE.get(), modLoc("block/reinforced_obsidian_bricks"));
    }

    public void customFenceBlock(FenceBlock block, ResourceLocation baseTexture) {
        fenceBlock(block, baseTexture);
        fenceInventory(block, baseTexture);
    }

    public void fenceInventory(FenceBlock block, ResourceLocation texture) {
        models().fenceInventory(name(block), texture);
    }

    public void customFenceGateBlock(FenceGateBlock block, ResourceLocation baseTexture) {
        fenceGateBlock(block, baseTexture);
        fenceGateOpen(block, baseTexture);
        fenceGateWall(block, baseTexture);
        fenceGateWallOpen(block, baseTexture);
    }

    public void fenceGateOpen(FenceGateBlock block, ResourceLocation texture) {
        models().fenceGateOpen(name(block) + "_open", texture);
    }

    public void fenceGateWall(FenceGateBlock block, ResourceLocation texture) {
        models().fenceGateWall(name(block) + "_wall", texture);
    }

    public void fenceGateWallOpen(FenceGateBlock block, ResourceLocation texture) {
        models().fenceGateWallOpen(name(block) + "_wall_open", texture);
    }

    private void cubeWithCustomSides(Block block,
                                     ResourceLocation up, ResourceLocation down,
                                     ResourceLocation north, ResourceLocation south,
                                     ResourceLocation west, ResourceLocation east,
                                     ResourceLocation particle) {

        String name = key(block).getPath();

        ModelFile model = models().cube(name, down, up, north, south, west, east);
        getVariantBuilder(block).partialState().setModels(new ConfiguredModel(model));
        simpleBlockItem(block, model); // Also generates block item model
    }


    private String name(Block block) {
        return key(block).getPath();
    }


    private ResourceLocation key(Block block) {
        return ForgeRegistries.BLOCKS.getKey(block);
    }

    private void blockItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockItem(blockRegistryObject.get(), new ModelFile.UncheckedModelFile(TTweaksDecor.MOD_ID +
                ":block/" + ForgeRegistries.BLOCKS.getKey(blockRegistryObject.get()).getPath()));
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}