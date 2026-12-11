package com.hobbitsdelight.block;

import com.hobbitsdelight.HobbitsDelight;

import net.minecraft.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, HobbitsDelight.MOD_ID);

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
