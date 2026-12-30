package li.cil.oc.common;

import li.cil.oc.OpenComputers;
import li.cil.oc.common.block.CaseBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class OCBlocks {
    private OCBlocks() {}

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(OpenComputers.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OpenComputers.MODID);

    // Computer Case
    public static final DeferredBlock<CaseBlock> CASE = BLOCKS.registerBlock("case",
        CaseBlock::new,
        BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(2.0f, 5.0f).requiresCorrectToolForDrops()
    );

    public static final DeferredItem<BlockItem> CASE_ITEM = ITEMS.registerSimpleBlockItem("case", CASE);

    public static void register(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
    }
}
