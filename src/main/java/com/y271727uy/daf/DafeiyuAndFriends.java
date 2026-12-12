package com.y271727uy.daf;

import com.mojang.logging.LogUtils;
import com.y271727uy.daf.registry.ModBlocks;
import com.y271727uy.daf.registry.ModCreativeModeTabs;
import com.y271727uy.daf.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(DafeiyuAndFriends.MODID)
public class DafeiyuAndFriends
{
    public static final String MODID = "dafeiyu_and_friends";
    public static final Logger LOGGER = LogUtils.getLogger();

    public DafeiyuAndFriends()
    {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.register(modBus);
        ModItems.register(modBus);
        ModCreativeModeTabs.register(modBus);
    }
}
