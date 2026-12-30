package li.cil.oc.api.machine;

import li.cil.oc.api.network.Node;

public interface MachineHost {
    Node node();
    Iterable<?> installedComponents();
    void onMachineConnect(Node node);
    void onMachineDisconnect(Node node);
}
