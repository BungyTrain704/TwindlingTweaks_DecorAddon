package com.austinplays.ttweaksdecor.item;

import com.austinplays.ttweaksdecor.TTweaksDecor;
import com.bungy.twindlingtweaks.item.custom.food.ModFoods;
import com.bungy.twindlingtweaks.item.custom.fuel.FuelItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TTweaksDecor.MOD_ID);

    public static final RegistryObject<Item> COMPRESSED_MUD_BALL = ITEMS.register("compressed_mud_ball",
            () -> new FuelItem(new Item.Properties(), 11));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
