package com.austinplays.ttweaksdecor.item.custom.tab;

import com.austinplays.ttweaksdecor.TTweaksDecor;
import com.austinplays.ttweaksdecor.block.ModBlocks;
import com.austinplays.ttweaksdecor.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TTweaksDecor.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TWINDLING_TWEAKS_DECOR = CREATIVE_MODE_TABS.register("twindling_tweaks_decor",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.ALLUMINITE_PILLAR.get()))
                    .title(Component.translatable("creativetab.ttweaksdecor.twindling_tweaks_decor"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(ModBlocks.DRIED_MUD_BRICKS.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_BRICK_SLAB.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_BRICK_STAIRS.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_BRICK_WALL.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_BRICK_BUTTON.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_BRICK_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_BRICK_FENCE.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_BRICK_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_STAIRS.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_SLAB.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_BUTTON.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_WALL.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_FENCE.get());
                        pOutput.accept(ModBlocks.DRIED_MUD_FENCE_GATE.get());
                        pOutput.accept(ModItems.COMPRESSED_MUD_BALL.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_BRICKS.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_BRICK_SLAB.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_BRICK_STAIRS.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_BRICK_WALL.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_BRICK_BUTTON.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_BRICK_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_BRICK_FENCE.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_BRICK_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_STAIRS.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_SLAB.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_BUTTON.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_WALL.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_FENCE.get());
                        pOutput.accept(ModBlocks.COMPRESSED_MUD_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_PILLAR.get());
                        pOutput.accept(ModBlocks.CUT_ALLUMINITE_PILLAR.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_PILLAR_SLAB.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_PILLAR_STAIRS.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_PILLAR_WALL.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_PILLAR_BUTTON.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_PILLAR_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_PILLAR_FENCE.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_PILLAR_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_BRICKS.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_BRICK_SLAB.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_BRICK_STAIRS.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_BRICK_WALL.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_BRICK_BUTTON.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_BRICK_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_BRICK_FENCE.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_BRICK_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_STAIRS.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_SLAB.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_BUTTON.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_DOOR.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_TRAPDOOR.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_WALL.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_FENCE.get());
                        pOutput.accept(ModBlocks.ALLUMINITE_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.CUT_LUMINIUM_PILLAR.get());
                        pOutput.accept(ModBlocks.LUMINIUM_PILLAR.get());
                        pOutput.accept(ModBlocks.LUMINIUM_PILLAR_SLAB.get());
                        pOutput.accept(ModBlocks.LUMINIUM_PILLAR_STAIRS.get());
                        pOutput.accept(ModBlocks.LUMINIUM_PILLAR_WALL.get());
                        pOutput.accept(ModBlocks.LUMINIUM_PILLAR_BUTTON.get());
                        pOutput.accept(ModBlocks.LUMINIUM_PILLAR_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.LUMINIUM_PILLAR_FENCE.get());
                        pOutput.accept(ModBlocks.LUMINIUM_PILLAR_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.LUMINIUM_BRICKS.get());
                        pOutput.accept(ModBlocks.LUMINIUM_BRICK_SLAB.get());
                        pOutput.accept(ModBlocks.LUMINIUM_BRICK_STAIRS.get());
                        pOutput.accept(ModBlocks.LUMINIUM_BRICK_WALL.get());
                        pOutput.accept(ModBlocks.LUMINIUM_BRICK_BUTTON.get());
                        pOutput.accept(ModBlocks.LUMINIUM_BRICK_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.LUMINIUM_BRICK_FENCE.get());
                        pOutput.accept(ModBlocks.LUMINIUM_BRICK_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.LUMINIUM_STAIRS.get());
                        pOutput.accept(ModBlocks.LUMINIUM_SLAB.get());
                        pOutput.accept(ModBlocks.LUMINIUM_BUTTON.get());
                        pOutput.accept(ModBlocks.LUMINIUM_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.LUMINIUM_DOOR.get());
                        pOutput.accept(ModBlocks.LUMINIUM_TRAPDOOR.get());
                        pOutput.accept(ModBlocks.LUMINIUM_WALL.get());
                        pOutput.accept(ModBlocks.LUMINIUM_FENCE.get());
                        pOutput.accept(ModBlocks.LUMINIUM_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_SLAB.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_STAIRS.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_WALL.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_BUTTON.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_FENCE.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_BRICKS.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_BRICK_SLAB.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_BRICK_STAIRS.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_BRICK_WALL.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_BRICK_BUTTON.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_BRICK_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_BRICK_FENCE.get());
                        pOutput.accept(ModBlocks.OBSIDIAN_BRICK_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_SLAB.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_STAIRS.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_WALL.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_BUTTON.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_FENCE.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_FENCE_GATE.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_BRICKS.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_BRICK_SLAB.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_BRICK_STAIRS.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_BRICK_WALL.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_BRICK_BUTTON.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_BRICK_PRESSURE_PLATE.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_BRICK_FENCE.get());
                        pOutput.accept(ModBlocks.REINFORCED_OBSIDIAN_BRICK_FENCE_GATE.get());

                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
