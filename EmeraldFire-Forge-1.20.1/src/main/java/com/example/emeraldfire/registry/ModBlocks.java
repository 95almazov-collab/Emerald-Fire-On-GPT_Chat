package com.example.emeraldfire.registry;

import com.example.emeraldfire.EmeraldFireMod;
import com.example.emeraldfire.world.EmeraldFireBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, EmeraldFireMod.MOD_ID);

    public static final RegistryObject<Block> EMERALD_FIRE = BLOCKS.register("emerald_fire",
            () -> new EmeraldFireBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.COLOR_GREEN)
                    .lightLevel(state -> 12)
                    .noCollission()
                    .instabreak()
                    .noLootTable()
                    .replaceable()));
}
