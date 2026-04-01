package com.example.examplemod;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.InteractionResult;

// 自定义物品类
public class PoopItem extends Item {
    public PoopItem(Properties properties) {
        super(properties);
    }

    // 示例：右键方块时输出信息（你可以自己写逻辑）
    @Override
    public InteractionResult useOn(UseOnContext context) {
        System.out.println("你使用了粑粑物品!");
        return InteractionResult.SUCCESS;
    }
}