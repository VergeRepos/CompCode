package li.cil.oc.common.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class HardDriveItem extends Item implements li.cil.oc.api.driver.item.Container {
    public final int tier;
    public final int capacity;

    public HardDriveItem(Properties properties, int tier, int capacity) {
        super(properties);
        this.tier = tier;
        this.capacity = capacity;
    }

    @Override
    public int tier(ItemStack stack) {
        return tier;
    }

    @Override
    public li.cil.oc.api.driver.Slot slot(ItemStack stack) {
        return li.cil.oc.api.driver.Slot.HDD;
    }

    @Override
    public int providedSlot(ItemStack stack) {
        return 0;
    }
}