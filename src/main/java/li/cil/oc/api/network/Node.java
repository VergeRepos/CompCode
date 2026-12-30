package li.cil.oc.api.network;

import net.minecraft.nbt.CompoundTag;

public interface Node {
    String address();
    void remove();
    Network network();
    Environment host();
    Visibility reachability();

    void save(CompoundTag nbt);
    void load(CompoundTag nbt);
}
