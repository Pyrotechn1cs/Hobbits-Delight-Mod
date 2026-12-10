package com.hobbitsdelight;

import com.hobbitsdelight.item.ModItems;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(HobbitsDelight.MOD_ID)
public class HobbitsDelight {

    public static final String MOD_ID = "hobbitsdelight";

    public HobbitsDelight() {
        // Register the setup method for modloading
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModItems.register(eventBus);

        MinecraftForge.EVENT_BUS.register(this);

        System.out.println("Hobbits' Delight Mod init");
    }
}
