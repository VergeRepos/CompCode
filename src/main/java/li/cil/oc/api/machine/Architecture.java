package li.cil.oc.api.machine;

public interface Architecture {
    boolean isInitialized();
    boolean recomputeMemory(Iterable<?> components);
    void runSynchronized();
    ExecutionResult runThreaded(boolean isSynchronizedReturn);
    void onSignal();
    boolean initialize();
    void onConnect();
    void close();
    void save(net.minecraft.nbt.CompoundTag nbt);
    void load(net.minecraft.nbt.CompoundTag nbt);
}
