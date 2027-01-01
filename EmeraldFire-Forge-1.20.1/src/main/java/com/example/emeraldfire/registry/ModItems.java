package com.example.emeraldfire.registry;

import com.example.emeraldfire.EmeraldFireMod;
import com.example.emeraldfire.item.EmeraldFlintAndSteelItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, EmeraldFireMod.MOD_ID);

    public static final RegistryObject<Item> EMERALD_FLINT_AND_STEEL = ITEMS.register("emerald_flint_and_steel",
            () -> new EmeraldFlintAndSteelItem(new Item.Properties()
                    .stacksTo(1)
                    .durability(128)
                    .rarity(Rarity.UNCOMMON)));
}
