package li.cil.oc.common;

import li.cil.oc.OpenComputers;
import li.cil.oc.common.item.MemoryItem;
import li.cil.oc.common.item.HardDriveItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;

public final class OCItems {
    private OCItems() {}

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(OpenComputers.MODID);

    // Memory
    public static final DeferredItem<Item> MEMORY_TIER1 = ITEMS.registerItem("memory_tier1",
        properties -> new MemoryItem(properties, 1, 64 * 1024),
        new Item.Properties().stacksTo(64)
    );

    public static final DeferredItem<Item> MEMORY_TIER2 = ITEMS.registerItem("memory_tier2",
        properties -> new MemoryItem(properties, 2, 256 * 1024),
        new Item.Properties().stacksTo(64)
    );

    public static final DeferredItem<Item> MEMORY_TIER3 = ITEMS.registerItem("memory_tier3",
        properties -> new MemoryItem(properties, 3, 1024 * 1024),
        new Item.Properties().stacksTo(64)
    );

    // Hard Drive
    public static final DeferredItem<Item> HDD_TIER1 = ITEMS.registerItem("hdd_tier1",
        properties -> new HardDriveItem(properties, 1, 1024 * 1024),
        new Item.Properties().stacksTo(16)
    );

    public static final DeferredItem<Item> HDD_TIER2 = ITEMS.registerItem("hdd_tier2",
        properties -> new HardDriveItem(properties, 2, 4 * 1024 * 1024),
        new Item.Properties().stacksTo(16)
    );

    public static final DeferredItem<Item> HDD_TIER3 = ITEMS.registerItem("hdd_tier3",
        properties -> new HardDriveItem(properties, 3, 16 * 1024 * 1024),
        new Item.Properties().stacksTo(8)
    );

    // CPU
    public static final DeferredItem<Item> CPU_TIER1 = ITEMS.registerItem("cpu_tier1",
        properties -> new Item(properties),
        new Item.Properties().stacksTo(16)
    );

    public static final DeferredItem<Item> CPU_TIER2 = ITEMS.registerItem("cpu_tier2",
        properties -> new Item(properties),
        new Item.Properties().stacksTo(16)
    );

    public static final DeferredItem<Item> CPU_TIER3 = ITEMS.registerItem("cpu_tier3",
        properties -> new Item(properties),
        new Item.Properties().stacksTo(8)
    );

    // Graphics Card
    public static final DeferredItem<Item> GPU_TIER1 = ITEMS.registerItem("gpu_tier1",
        properties -> new Item(properties),
        new Item.Properties().stacksTo(16)
    );

    public static final DeferredItem<Item> GPU_TIER2 = ITEMS.registerItem("gpu_tier2",
        properties -> new Item(properties),
        new Item.Properties().stacksTo(16)
    );

    public static final DeferredItem<Item> GPU_TIER3 = ITEMS.registerItem("gpu_tier3",
        properties -> new Item(properties),
        new Item.Properties().stacksTo(8)
    );

    // Network Card
    public static final DeferredItem<Item> NETWORK_CARD = ITEMS.registerItem("network_card",
        properties -> new Item(properties),
        new Item.Properties().stacksTo(16)
    );

    // Redstone Card
    public static final DeferredItem<Item> REDSTONE_CARD = ITEMS.registerItem("redstone_card",
        properties -> new Item(properties),
        new Item.Properties().stacksTo(16)
    );

    public static void register(net.neoforged.bus.api.IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}