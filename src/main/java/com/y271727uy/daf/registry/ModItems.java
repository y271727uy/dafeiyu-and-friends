package com.y271727uy.daf.registry;

import com.y271727uy.daf.DafeiyuAndFriends;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItems
{
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DafeiyuAndFriends.MODID);

    public static void register(IEventBus bus)
    {
        ITEMS.register(bus);
    }
}
