package com.example.examplemod;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ExampleMod.MODID);

    // 注册自定义 PoopItem
    public static final RegistryObject<Item> POOP_ITEM = ITEMS.register("poop_item",
            () -> new PoopItem(new Item.Properties()
                    .setId(ITEMS.key("poop_item")) // 关键：设置物品ID
            ));
}
