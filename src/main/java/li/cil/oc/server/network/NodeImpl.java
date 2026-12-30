package li.cil.oc.server.network;

import li.cil.oc.api.network.*;
import net.minecraft.nbt.CompoundTag;
import java.util.*;

public class NodeImpl implements Node {
    protected final Environment host;
    protected final Visibility reachability;
    protected String address;
    protected Network network;

    public NodeImpl(Environment host, Visibility reachability) {
        this.host = host;
        this.reachability = reachability;
        this.address = UUID.randomUUID().toString();
    }

    @Override
    public String address() { return address; }

    @Override
    public void remove() {
        if (network != null) {
            network.remove(this);
            network = null;
        }
    }

    @Override
    public Network network() { return network; }

    @Override
    public Environment host() { return host; }

    @Override
    public Visibility reachability() { return reachability; }

    @Override
    public void save(CompoundTag nbt) {
        nbt.putString("address", address);
    }

    @Override
    public void load(CompoundTag nbt) {
        if (nbt.contains("address")) {
            address = nbt.getString("address");
        }
    }
}
