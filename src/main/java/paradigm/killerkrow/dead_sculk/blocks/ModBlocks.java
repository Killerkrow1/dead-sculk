package paradigm.killerkrow.dead_sculk.blocks;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import paradigm.killerkrow.dead_sculk.Dead_sculk;
import paradigm.killerkrow.dead_sculk.item.ModItems;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Dead_sculk.MODID);

    public static final RegistryObject<Block> DEAD_SCULK = registerBlock("dead_sculk",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SCULK).sound(SoundType.SOUL_SAND)));
    public static final RegistryObject<Block> DEAD_SCULK_CATALYST = registerBlock("dead_sculk_catalyst",
            () -> new Block(BlockBehaviour.Properties.copy(Blocks.SCULK).sound(SoundType.SOUL_SAND)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    private static <T extends Block> RegistryObject<Item> registerBlockItem(String name, RegistryObject<T> block) {
        return ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}