package li.cil.oc.common.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class MemoryItem extends Item implements li.cil.oc.api.driver.item.Memory {
    public final int tier;
    public final int amount;

    public MemoryItem(Properties properties, int tier, int amount) {
        super(properties);
        this.tier = tier;
        this.amount = amount;
    }

    @Override
    public int tier(ItemStack stack) {
        return tier;
    }

    @Override
    public int amount(ItemStack stack) {
        return amount;
    }
}