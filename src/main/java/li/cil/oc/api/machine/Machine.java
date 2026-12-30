package li.cil.oc.api.machine;

import li.cil.oc.api.network.Node;
import net.minecraft.nbt.CompoundTag;

public interface Machine {
    Node node();
    boolean isRunning();
    boolean isPaused();
    boolean start();
    boolean stop();
    boolean pause();
    String lastError();
    void setCostPerTick(double cost);
    void signal(String name, Object... args);
    void save(CompoundTag nbt);
    void load(CompoundTag nbt);
}
