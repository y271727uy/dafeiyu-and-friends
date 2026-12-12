package com.y271727uy.daf.registry;

import com.y271727uy.daf.DafeiyuAndFriends;
import com.y271727uy.daf.block.PlushieBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks
{
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, DafeiyuAndFriends.MODID);

    public static final RegistryObject<Block> CLAUDE_PLUSHIE = registerPlushie("claude_plushie");
    public static final RegistryObject<Block> DEEPSEEK_PLUSHIE = registerPlushie("deepseek_plushie");
    public static final RegistryObject<Block> GEMINI_PLUSHIE = registerPlushie("gemini_plushie");
    public static final RegistryObject<Block> GLM_PLUSHIE = registerPlushie("glm_plushie");
    public static final RegistryObject<Block> KIMI_PLUSHIE = registerPlushie("kimi_plushie");

    private static RegistryObject<Block> registerPlushie(String name)
    {
        RegistryObject<Block> block = BLOCKS.register(name,
                () -> new PlushieBlock(BlockBehaviour.Properties.copy(Blocks.WHITE_WOOL).noOcclusion()));
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        return block;
    }

    public static void register(IEventBus bus)
    {
        BLOCKS.register(bus);
    }
}
