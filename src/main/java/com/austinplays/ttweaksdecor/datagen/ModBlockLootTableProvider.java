package com.austinplays.ttweaksdecor.datagen;

import com.austinplays.ttweaksdecor.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    protected ModBlockLootTableProvider(HolderLookup.Provider pRegistries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), pRegistries);
    }

    @Override
    protected void generate() {

        this.dropSelf(ModBlocks.DRIED_MUD_WALL.get());
        this.dropSelf(ModBlocks.DRIED_MUD_FENCE.get());
        this.dropSelf(ModBlocks.DRIED_MUD_FENCE_GATE.get());
        this.dropSelf(ModBlocks.DRIED_MUD_BUTTON.get());
        this.dropSelf(ModBlocks.DRIED_MUD_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.DRIED_MUD_STAIRS.get());
        this.dropSelf(ModBlocks.DRIED_MUD_BRICKS.get());

        this.add(ModBlocks.DRIED_MUD_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.DRIED_MUD_SLAB.get()));

        this.add(ModBlocks.DRIED_MUD_BRICK_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.DRIED_MUD_BRICK_SLAB.get()));
        this.dropSelf(ModBlocks.DRIED_MUD_BRICK_STAIRS.get());
        this.dropSelf(ModBlocks.DRIED_MUD_BRICK_WALL.get());
        this.dropSelf(ModBlocks.DRIED_MUD_BRICK_FENCE.get());
        this.dropSelf(ModBlocks.DRIED_MUD_BRICK_FENCE_GATE.get());
        this.dropSelf(ModBlocks.DRIED_MUD_BRICK_BUTTON.get());
        this.dropSelf(ModBlocks.DRIED_MUD_BRICK_PRESSURE_PLATE.get());

        this.dropSelf(ModBlocks.COMPRESSED_MUD_WALL.get());
        this.dropSelf(ModBlocks.COMPRESSED_MUD_FENCE.get());
        this.dropSelf(ModBlocks.COMPRESSED_MUD_FENCE_GATE.get());
        this.dropSelf(ModBlocks.COMPRESSED_MUD_BUTTON.get());
        this.dropSelf(ModBlocks.COMPRESSED_MUD_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.COMPRESSED_MUD_STAIRS.get());
        this.dropSelf(ModBlocks.COMPRESSED_MUD_BRICKS.get());

        this.add(ModBlocks.COMPRESSED_MUD_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.COMPRESSED_MUD_SLAB.get()));

        this.add(ModBlocks.COMPRESSED_MUD_BRICK_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.COMPRESSED_MUD_BRICK_SLAB.get()));
        this.dropSelf(ModBlocks.COMPRESSED_MUD_BRICK_STAIRS.get());
        this.dropSelf(ModBlocks.COMPRESSED_MUD_BRICK_WALL.get());
        this.dropSelf(ModBlocks.COMPRESSED_MUD_BRICK_FENCE.get());
        this.dropSelf(ModBlocks.COMPRESSED_MUD_BRICK_FENCE_GATE.get());
        this.dropSelf(ModBlocks.COMPRESSED_MUD_BRICK_BUTTON.get());
        this.dropSelf(ModBlocks.COMPRESSED_MUD_BRICK_PRESSURE_PLATE.get());

        this.dropSelf(ModBlocks.ALLUMINITE_WALL.get());
        this.dropSelf(ModBlocks.ALLUMINITE_FENCE.get());
        this.dropSelf(ModBlocks.ALLUMINITE_FENCE_GATE.get());
        this.dropSelf(ModBlocks.ALLUMINITE_BUTTON.get());
        this.dropSelf(ModBlocks.ALLUMINITE_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.ALLUMINITE_STAIRS.get());
        this.dropSelf(ModBlocks.ALLUMINITE_BRICKS.get());
        this.dropSelf(ModBlocks.ALLUMINITE_TRAPDOOR.get());
        this.dropSelf(ModBlocks.ALLUMINITE_PILLAR.get());
        this.dropSelf(ModBlocks.CUT_ALLUMINITE_PILLAR.get());

        this.add(ModBlocks.ALLUMINITE_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.ALLUMINITE_SLAB.get()));
        this.add(ModBlocks.ALLUMINITE_DOOR.get(),
                block -> createDoorTable(ModBlocks.ALLUMINITE_DOOR.get()));

        this.add(ModBlocks.ALLUMINITE_BRICK_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.ALLUMINITE_BRICK_SLAB.get()));
        this.dropSelf(ModBlocks.ALLUMINITE_BRICK_STAIRS.get());
        this.dropSelf(ModBlocks.ALLUMINITE_BRICK_WALL.get());
        this.dropSelf(ModBlocks.ALLUMINITE_BRICK_FENCE.get());
        this.dropSelf(ModBlocks.ALLUMINITE_BRICK_FENCE_GATE.get());
        this.dropSelf(ModBlocks.ALLUMINITE_BRICK_BUTTON.get());
        this.dropSelf(ModBlocks.ALLUMINITE_BRICK_PRESSURE_PLATE.get());

        this.add(ModBlocks.ALLUMINITE_PILLAR_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.ALLUMINITE_PILLAR_SLAB.get()));
        this.dropSelf(ModBlocks.ALLUMINITE_PILLAR_STAIRS.get());
        this.dropSelf(ModBlocks.ALLUMINITE_PILLAR_WALL.get());
        this.dropSelf(ModBlocks.ALLUMINITE_PILLAR_FENCE.get());
        this.dropSelf(ModBlocks.ALLUMINITE_PILLAR_FENCE_GATE.get());
        this.dropSelf(ModBlocks.ALLUMINITE_PILLAR_BUTTON.get());
        this.dropSelf(ModBlocks.ALLUMINITE_PILLAR_PRESSURE_PLATE.get());

        this.dropSelf(ModBlocks.LUMINIUM_WALL.get());
        this.dropSelf(ModBlocks.LUMINIUM_FENCE.get());
        this.dropSelf(ModBlocks.LUMINIUM_FENCE_GATE.get());
        this.dropSelf(ModBlocks.LUMINIUM_BUTTON.get());
        this.dropSelf(ModBlocks.LUMINIUM_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.LUMINIUM_STAIRS.get());
        this.dropSelf(ModBlocks.LUMINIUM_BRICKS.get());
        this.dropSelf(ModBlocks.LUMINIUM_TRAPDOOR.get());
        this.dropSelf(ModBlocks.LUMINIUM_PILLAR.get());
        this.dropSelf(ModBlocks.CUT_LUMINIUM_PILLAR.get());

        this.add(ModBlocks.LUMINIUM_BRICK_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.LUMINIUM_BRICK_SLAB.get()));
        this.dropSelf(ModBlocks.LUMINIUM_BRICK_STAIRS.get());
        this.dropSelf(ModBlocks.LUMINIUM_BRICK_WALL.get());
        this.dropSelf(ModBlocks.LUMINIUM_BRICK_FENCE.get());
        this.dropSelf(ModBlocks.LUMINIUM_BRICK_FENCE_GATE.get());
        this.dropSelf(ModBlocks.LUMINIUM_BRICK_BUTTON.get());
        this.dropSelf(ModBlocks.LUMINIUM_BRICK_PRESSURE_PLATE.get());

        this.add(ModBlocks.LUMINIUM_PILLAR_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.LUMINIUM_PILLAR_SLAB.get()));
        this.dropSelf(ModBlocks.LUMINIUM_PILLAR_STAIRS.get());
        this.dropSelf(ModBlocks.LUMINIUM_PILLAR_WALL.get());
        this.dropSelf(ModBlocks.LUMINIUM_PILLAR_FENCE.get());
        this.dropSelf(ModBlocks.LUMINIUM_PILLAR_FENCE_GATE.get());
        this.dropSelf(ModBlocks.LUMINIUM_PILLAR_BUTTON.get());
        this.dropSelf(ModBlocks.LUMINIUM_PILLAR_PRESSURE_PLATE.get());

        this.add(ModBlocks.LUMINIUM_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.LUMINIUM_SLAB.get()));
        this.add(ModBlocks.LUMINIUM_DOOR.get(),
                block -> createDoorTable(ModBlocks.LUMINIUM_DOOR.get()));

        this.dropSelf(ModBlocks.OBSIDIAN_WALL.get());
        this.dropSelf(ModBlocks.OBSIDIAN_FENCE.get());
        this.dropSelf(ModBlocks.OBSIDIAN_FENCE_GATE.get());
        this.dropSelf(ModBlocks.OBSIDIAN_BUTTON.get());
        this.dropSelf(ModBlocks.OBSIDIAN_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.OBSIDIAN_STAIRS.get());

        this.add(ModBlocks.OBSIDIAN_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.OBSIDIAN_SLAB.get()));

        this.dropSelf(ModBlocks.OBSIDIAN_BRICK_WALL.get());
        this.dropSelf(ModBlocks.OBSIDIAN_BRICK_FENCE.get());
        this.dropSelf(ModBlocks.OBSIDIAN_BRICK_FENCE_GATE.get());
        this.dropSelf(ModBlocks.OBSIDIAN_BRICK_BUTTON.get());
        this.dropSelf(ModBlocks.OBSIDIAN_BRICK_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.OBSIDIAN_BRICK_STAIRS.get());
        this.dropSelf(ModBlocks.OBSIDIAN_BRICKS.get());

        this.add(ModBlocks.OBSIDIAN_BRICK_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.OBSIDIAN_BRICK_SLAB.get()));

        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_WALL.get());
        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_FENCE.get());
        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_FENCE_GATE.get());
        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_BUTTON.get());
        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_STAIRS.get());

        this.add(ModBlocks.REINFORCED_OBSIDIAN_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.REINFORCED_OBSIDIAN_SLAB.get()));

        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_BRICK_WALL.get());
        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_BRICK_FENCE.get());
        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_BRICK_FENCE_GATE.get());
        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_BRICK_BUTTON.get());
        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_BRICK_PRESSURE_PLATE.get());
        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_BRICK_STAIRS.get());
        this.dropSelf(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get());

        this.add(ModBlocks.REINFORCED_OBSIDIAN_BRICK_SLAB.get(),
                block -> createSlabItemTable(ModBlocks.REINFORCED_OBSIDIAN_BRICK_SLAB.get()));

    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)::iterator;
    }
}