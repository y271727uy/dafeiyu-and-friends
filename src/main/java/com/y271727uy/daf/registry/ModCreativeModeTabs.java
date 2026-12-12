package com.y271727uy.daf.registry;

import com.y271727uy.daf.DafeiyuAndFriends;
import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

public class ModCreativeModeTabs
{
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, DafeiyuAndFriends.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + DafeiyuAndFriends.MODID))
            .displayItems((params, output) -> ModItems.ITEMS.getEntries().forEach(item -> output.accept(item.get())))
            .withTabFactory(CyclingIconTab::new)
            .build());

    public static void register(IEventBus bus)
    {
        TABS.register(bus);
    }

    private static class CyclingIconTab extends CreativeModeTab
    {

        private static final long INTERVAL_MS = 1000L;

        private List<ItemStack> icons;

        protected CyclingIconTab(Builder builder)
        {
            super(builder);
        }

        @Override
        public ItemStack getIconItem()
        {
            if (icons == null)
                icons = ModItems.ITEMS.getEntries().stream().map(item -> new ItemStack(item.get())).toList();
            if (icons.isEmpty())
                return ItemStack.EMPTY;
            return icons.get((int) ((Util.getMillis() / INTERVAL_MS) % icons.size()));
        }
    }
}
