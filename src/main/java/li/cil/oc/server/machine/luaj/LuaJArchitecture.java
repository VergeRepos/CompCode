package li.cil.oc.server.machine.luaj;

import li.cil.oc.api.machine.*;
import net.minecraft.nbt.CompoundTag;
import org.luaj.vm2.*;
import org.luaj.vm2.lib.jse.JsePlatform;

public class LuaJArchitecture implements Architecture {
    private final Machine machine;
    private Globals lua;
    private LuaThread thread;
    private boolean initialized = false;

    public LuaJArchitecture(Machine machine) {
        this.machine = machine;
    }

    @Override
    public boolean isInitialized() {
        return initialized;
    }

    @Override
    public boolean recomputeMemory(Iterable<?> components) {
        return true;
    }

    @Override
    public void runSynchronized() {}

    @Override
    public ExecutionResult runThreaded(boolean isSynchronizedReturn) {
        if (!initialized) {
            initialized = true;
            return new ExecutionResult.Sleep(0);
        }
        return new ExecutionResult.Sleep(20);
    }

    @Override
    public void onSignal() {}

    @Override
    public boolean initialize() {
        lua = JsePlatform.debugGlobals();
        initialized = false;
        return true;
    }

    @Override
    public void onConnect() {}

    @Override
    public void close() {
        lua = null;
        thread = null;
        initialized = false;
    }

    @Override
    public void save(CompoundTag nbt) {}

    @Override
    public void load(CompoundTag nbt) {}
}
