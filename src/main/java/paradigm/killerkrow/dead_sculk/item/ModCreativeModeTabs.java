package paradigm.killerkrow.dead_sculk.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import paradigm.killerkrow.dead_sculk.Dead_sculk;
import paradigm.killerkrow.dead_sculk.blocks.ModBlocks;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Dead_sculk.MODID);

    public static final RegistryObject<CreativeModeTab> DEAD_SCULK_TAB = CREATIVE_MODE_TABS.register("dead_sculk_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.DEAD_SCULK.get()))
                    .title(Component.translatable("creativetab.dead_sculk_tab"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModBlocks.DEAD_SCULK.get());
                        output.accept(ModBlocks.DEAD_SCULK_CATALYST.get());

                    })
                    .build());


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
