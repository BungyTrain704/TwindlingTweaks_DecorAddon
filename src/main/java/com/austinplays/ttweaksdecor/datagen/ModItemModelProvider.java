package com.austinplays.ttweaksdecor.datagen;

import com.austinplays.ttweaksdecor.TTweaksDecor;
import com.austinplays.ttweaksdecor.block.ModBlocks;
import com.austinplays.ttweaksdecor.item.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, TTweaksDecor.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {

        simpleBlockItem(ModBlocks.ALLUMINITE_DOOR);
        
        buttonItem(ModBlocks.ALLUMINITE_BUTTON, com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK);
        wallItem(ModBlocks.ALLUMINITE_WALL, com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK);
        fenceItem(ModBlocks.ALLUMINITE_FENCE, com.bungy.twindlingtweaks.block.ModBlocks.ALLUMINITE_BLOCK);

        evenSimplerBlockItem(ModBlocks.ALLUMINITE_FENCE_GATE);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_STAIRS);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_SLAB);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_PRESSURE_PLATE);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_PILLAR);

        trapdoorItem(ModBlocks.ALLUMINITE_TRAPDOOR);

        wallItem(ModBlocks.ALLUMINITE_BRICK_WALL, ModBlocks.ALLUMINITE_BRICKS);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_BRICK_STAIRS);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_BRICK_SLAB);
        buttonItem(ModBlocks.ALLUMINITE_BRICK_BUTTON, ModBlocks.ALLUMINITE_BRICKS);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_BRICK_PRESSURE_PLATE);
        fenceItem(ModBlocks.ALLUMINITE_BRICK_FENCE, ModBlocks.ALLUMINITE_BRICKS);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_BRICK_FENCE_GATE);

        wallItem(ModBlocks.ALLUMINITE_PILLAR_WALL, ModBlocks.ALLUMINITE_PILLAR);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_PILLAR_STAIRS);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_PILLAR_SLAB);
        buttonItem(ModBlocks.ALLUMINITE_PILLAR_BUTTON, ModBlocks.ALLUMINITE_PILLAR);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_PILLAR_PRESSURE_PLATE);
        fenceItem(ModBlocks.ALLUMINITE_PILLAR_FENCE, ModBlocks.ALLUMINITE_PILLAR);
        evenSimplerBlockItem(ModBlocks.ALLUMINITE_PILLAR_FENCE_GATE);

        simpleBlockItem(ModBlocks.LUMINIUM_DOOR);

        buttonItem(ModBlocks.LUMINIUM_BUTTON, com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK);
        wallItem(ModBlocks.LUMINIUM_WALL, com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK);
        fenceItem(ModBlocks.LUMINIUM_FENCE, com.bungy.twindlingtweaks.block.ModBlocks.LUMINIUM_BLOCK);

        evenSimplerBlockItem(ModBlocks.LUMINIUM_FENCE_GATE);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_STAIRS);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_SLAB);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_PRESSURE_PLATE);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_PILLAR);

        trapdoorItem(ModBlocks.LUMINIUM_TRAPDOOR);

        wallItem(ModBlocks.LUMINIUM_BRICK_WALL, ModBlocks.LUMINIUM_BRICKS);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_BRICK_STAIRS);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_BRICK_SLAB);
        buttonItem(ModBlocks.LUMINIUM_BRICK_BUTTON, ModBlocks.LUMINIUM_BRICKS);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_BRICK_PRESSURE_PLATE);
        fenceItem(ModBlocks.LUMINIUM_BRICK_FENCE, ModBlocks.LUMINIUM_BRICKS);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_BRICK_FENCE_GATE);

        wallItem(ModBlocks.LUMINIUM_PILLAR_WALL, ModBlocks.LUMINIUM_PILLAR);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_PILLAR_STAIRS);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_PILLAR_SLAB);
        buttonItem(ModBlocks.LUMINIUM_PILLAR_BUTTON, ModBlocks.LUMINIUM_PILLAR);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_PILLAR_PRESSURE_PLATE);
        fenceItem(ModBlocks.LUMINIUM_PILLAR_FENCE, ModBlocks.LUMINIUM_PILLAR);
        evenSimplerBlockItem(ModBlocks.LUMINIUM_PILLAR_FENCE_GATE);

        buttonItem(ModBlocks.DRIED_MUD_BUTTON, com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK);
        wallItem(ModBlocks.DRIED_MUD_WALL, com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK);
        fenceItem(ModBlocks.DRIED_MUD_FENCE, com.bungy.twindlingtweaks.block.ModBlocks.DRIED_MUD_BLOCK);

        evenSimplerBlockItem(ModBlocks.DRIED_MUD_FENCE_GATE);
        evenSimplerBlockItem(ModBlocks.DRIED_MUD_STAIRS);
        evenSimplerBlockItem(ModBlocks.DRIED_MUD_SLAB);
        evenSimplerBlockItem(ModBlocks.DRIED_MUD_PRESSURE_PLATE);

        wallItem(ModBlocks.DRIED_MUD_BRICK_WALL, ModBlocks.DRIED_MUD_BRICKS);
        evenSimplerBlockItem(ModBlocks.DRIED_MUD_BRICK_STAIRS);
        evenSimplerBlockItem(ModBlocks.DRIED_MUD_BRICK_SLAB);
        buttonItem(ModBlocks.DRIED_MUD_BRICK_BUTTON, ModBlocks.DRIED_MUD_BRICKS);
        evenSimplerBlockItem(ModBlocks.DRIED_MUD_BRICK_PRESSURE_PLATE);
        fenceItem(ModBlocks.DRIED_MUD_BRICK_FENCE, ModBlocks.DRIED_MUD_BRICKS);
        evenSimplerBlockItem(ModBlocks.DRIED_MUD_BRICK_FENCE_GATE);

        buttonItem(ModBlocks.COMPRESSED_MUD_BUTTON, com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK);
        wallItem(ModBlocks.COMPRESSED_MUD_WALL, com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK);
        fenceItem(ModBlocks.COMPRESSED_MUD_FENCE, com.bungy.twindlingtweaks.block.ModBlocks.COMPRESSED_MUD_BLOCK);

        evenSimplerBlockItem(ModBlocks.COMPRESSED_MUD_FENCE_GATE);
        evenSimplerBlockItem(ModBlocks.COMPRESSED_MUD_STAIRS);
        evenSimplerBlockItem(ModBlocks.COMPRESSED_MUD_SLAB);
        evenSimplerBlockItem(ModBlocks.COMPRESSED_MUD_PRESSURE_PLATE);

        wallItem(ModBlocks.COMPRESSED_MUD_BRICK_WALL, ModBlocks.COMPRESSED_MUD_BRICKS);
        evenSimplerBlockItem(ModBlocks.COMPRESSED_MUD_BRICK_STAIRS);
        evenSimplerBlockItem(ModBlocks.COMPRESSED_MUD_BRICK_SLAB);
        buttonItem(ModBlocks.COMPRESSED_MUD_BRICK_BUTTON, ModBlocks.COMPRESSED_MUD_BRICKS);
        evenSimplerBlockItem(ModBlocks.COMPRESSED_MUD_BRICK_PRESSURE_PLATE);
        fenceItem(ModBlocks.COMPRESSED_MUD_BRICK_FENCE, ModBlocks.COMPRESSED_MUD_BRICKS);
        evenSimplerBlockItem(ModBlocks.COMPRESSED_MUD_BRICK_FENCE_GATE);

        simpleItem(ModItems.COMPRESSED_MUD_BALL);

        wallItem(ModBlocks.OBSIDIAN_BRICK_WALL, ModBlocks.OBSIDIAN_BRICKS);
        evenSimplerBlockItem(ModBlocks.OBSIDIAN_BRICK_STAIRS);
        evenSimplerBlockItem(ModBlocks.OBSIDIAN_BRICK_SLAB);
        buttonItem(ModBlocks.OBSIDIAN_BRICK_BUTTON, ModBlocks.OBSIDIAN_BRICKS);
        evenSimplerBlockItem(ModBlocks.OBSIDIAN_BRICK_PRESSURE_PLATE);
        fenceItem(ModBlocks.OBSIDIAN_BRICK_FENCE, ModBlocks.OBSIDIAN_BRICKS);
        evenSimplerBlockItem(ModBlocks.OBSIDIAN_BRICK_FENCE_GATE);

        vanillaWallItem(ModBlocks.OBSIDIAN_WALL, Blocks.OBSIDIAN);
        evenSimplerBlockItem(ModBlocks.OBSIDIAN_STAIRS);
        evenSimplerBlockItem(ModBlocks.OBSIDIAN_SLAB);
        vanillaButtonItem(ModBlocks.OBSIDIAN_BUTTON, Blocks.OBSIDIAN);
        evenSimplerBlockItem(ModBlocks.OBSIDIAN_PRESSURE_PLATE);
        vanillaFenceItem(ModBlocks.OBSIDIAN_FENCE, Blocks.OBSIDIAN);
        evenSimplerBlockItem(ModBlocks.OBSIDIAN_FENCE_GATE);

        wallItem(ModBlocks.REINFORCED_OBSIDIAN_WALL, com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN);
        evenSimplerBlockItem(ModBlocks.REINFORCED_OBSIDIAN_STAIRS);
        evenSimplerBlockItem(ModBlocks.REINFORCED_OBSIDIAN_SLAB);
        buttonItem(ModBlocks.REINFORCED_OBSIDIAN_BUTTON, com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN);
        evenSimplerBlockItem(ModBlocks.REINFORCED_OBSIDIAN_PRESSURE_PLATE);
        fenceItem(ModBlocks.REINFORCED_OBSIDIAN_FENCE, com.bungy.twindlingtweaks.block.ModBlocks.REINFORCED_OBSIDIAN);
        evenSimplerBlockItem(ModBlocks.REINFORCED_OBSIDIAN_FENCE_GATE);

        wallItem(ModBlocks.REINFORCED_OBSIDIAN_BRICK_WALL, ModBlocks.REINFORCED_OBSIDIAN_BRICKS);
        evenSimplerBlockItem(ModBlocks.REINFORCED_OBSIDIAN_BRICK_STAIRS);
        evenSimplerBlockItem(ModBlocks.REINFORCED_OBSIDIAN_BRICK_SLAB);
        buttonItem(ModBlocks.REINFORCED_OBSIDIAN_BRICK_BUTTON, ModBlocks.REINFORCED_OBSIDIAN_BRICKS);
        evenSimplerBlockItem(ModBlocks.REINFORCED_OBSIDIAN_BRICK_PRESSURE_PLATE);
        fenceItem(ModBlocks.REINFORCED_OBSIDIAN_BRICK_FENCE, ModBlocks.REINFORCED_OBSIDIAN_BRICKS);
        evenSimplerBlockItem(ModBlocks.REINFORCED_OBSIDIAN_BRICK_FENCE_GATE);
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(TTweaksDecor.MOD_ID,"item/" + item.getId().getPath()));
    }

    public void evenSimplerBlockItem(RegistryObject<Block> block) {
        this.withExistingParent(TTweaksDecor.MOD_ID + ":" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath(),
                modLoc("block/" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath()));
    }

    public void trapdoorItem(RegistryObject<Block> block) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(),
                modLoc("block/" + ForgeRegistries.BLOCKS.getKey(block.get()).getPath() + "_bottom"));
    }

    public void fenceItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/fence_inventory"))
                .texture("texture", ResourceLocation.fromNamespaceAndPath(TTweaksDecor.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void vanillaFenceItem(RegistryObject<Block> block, Block baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/fence_inventory"))
                .texture("texture", ResourceLocation.fromNamespaceAndPath(TTweaksDecor.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock).getPath()));
    }

    public void buttonItem(RegistryObject<Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(TTweaksDecor.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void vanillaButtonItem(RegistryObject<Block> block, Block baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/button_inventory"))
                .texture("texture",  ResourceLocation.fromNamespaceAndPath(TTweaksDecor.MOD_ID, "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock).getPath()));
    }

    public void wallItem(RegistryObject<? extends Block> block, RegistryObject<Block> baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(TTweaksDecor.MOD_ID,
                        "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock.get()).getPath()));
    }

    public void vanillaWallItem(RegistryObject<? extends Block> block, Block baseBlock) {
        this.withExistingParent(ForgeRegistries.BLOCKS.getKey(block.get()).getPath(), mcLoc("block/wall_inventory"))
                .texture("wall",  ResourceLocation.fromNamespaceAndPath(TTweaksDecor.MOD_ID,
                        "block/" + ForgeRegistries.BLOCKS.getKey(baseBlock).getPath()));
    }

    private ItemModelBuilder simpleBlockItem(RegistryObject<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(TTweaksDecor.MOD_ID,"item/" + item.getId().getPath()));
    }

    private ItemModelBuilder simpleBlockItemBlockTexture(RegistryObject<Block> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(TTweaksDecor.MOD_ID,"block/" + item.getId().getPath()));
    }
}