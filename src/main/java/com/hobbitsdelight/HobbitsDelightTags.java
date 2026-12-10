package com.hobbitsdelight;

import net.minecraft.item.Item;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.Tags;

public class HobbitsDelightTags {
      public static class Items {

            public static final Tags.IOptionalNamedTag<Item> RAW_MEATS = createTag("raw_meats");

            private static Tags.IOptionalNamedTag<Item> createTag(String name) {
                  return ItemTags.createOptional(new ResourceLocation(HobbitsDelight.MOD_ID, name));
            }
      }
}