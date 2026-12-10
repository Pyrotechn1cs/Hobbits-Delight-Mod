package com.hobbitsdelight.item;

import com.hobbitsdelight.HobbitsDelight;

import net.minecraft.item.Food;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroup;
import net.minecraft.potion.EffectInstance;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import vectorwing.farmersdelight.registry.ModEffects;

public class ModItems {
      public static DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS,
                  HobbitsDelight.MOD_ID);
      
      //FOOD ITEMS
      public static final RegistryObject<Item> SAUSAGE = ITEMS.register("sausage",
            () -> new Item(new Item.Properties()
                    .tab(ItemGroup.TAB_FOOD)
                    .food(new Food.Builder()
                            .nutrition(4)
                            .saturationMod(0.2f)
                            .build())));
      
      public static final RegistryObject<Item> COOKED_SAUSAGE = ITEMS.register("cooked_sausage",
            () -> new Item(new Item.Properties()
                    .tab(ItemGroup.TAB_FOOD)
                    .food(new Food.Builder()
                            .nutrition(6)
                            .saturationMod(0.7f)
                            .build())));
      
      public static final RegistryObject<Item> WEATHERTOP_SPECIAL = ITEMS.register("weathertop_special",
        () -> new Item(new Item.Properties()
                .tab(ItemGroup.TAB_FOOD)
                .food(new Food.Builder()
                        .nutrition(8)
                        .saturationMod(0.8f)
                        .effect(() -> new EffectInstance(ModEffects.COMFORT.get(),20 * 60,0), 1.0f)
                        .build())));

      public static void register(IEventBus eventBus) {
            ITEMS.register(eventBus);
      }
}
