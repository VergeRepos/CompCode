package li.cil.oc.server.machine;

import li.cil.oc.api.machine.*;
import net.minecraft.nbt.CompoundTag;

public class MachineImpl implements Machine {
    private final MachineHost host;
    private Architecture architecture;
    private boolean running = false;
    private String lastError = null;
    private double costPerTick = 0.0;

    public MachineImpl(MachineHost host) {
        this.host = host;
        this.architecture = new li.cil.oc.server.machine.luaj.LuaJArchitecture(this);
    }

    @Override public li.cil.oc.api.network.Node node() { return host.node(); }
    @Override public boolean isRunning() { return running; }
    @Override public boolean isPaused() { return false; }

    @Override
    public boolean start() {
        if (running) return false;
        if (architecture.initialize()) {
            running = true;
            return true;
        }
        return false;
    }

    @Override
    public boolean stop() {
        if (!running) return false;
        running = false;
        architecture.close();
        return true;
    }

    @Override public boolean pause() { return false; }
    @Override public String lastError() { return lastError; }
    @Override public void setCostPerTick(double cost) { this.costPerTick = cost; }
    @Override public void signal(String name, Object... args) {}

    @Override
    public void save(CompoundTag nbt) {
        nbt.putBoolean("running", running);
        architecture.save(nbt);
    }

    @Override
    public void load(CompoundTag nbt) {
        running = nbt.getBoolean("running");
        if (running) {
            architecture.initialize();
            architecture.load(nbt);
        }
    }
}
