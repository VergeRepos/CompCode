package li.cil.oc.api.network;

import net.minecraft.world.level.block.entity.BlockEntity;

public interface Network {
    void connect(Node a, Node b);
    void disconnect(Node a, Node b);
    void remove(Node node);
    Node node(String address);
    Iterable<Node> nodes();
    Iterable<Node> neighbors(Node node);

    void sendToAddress(Node source, String target, String name, Object... data);
    void sendToNeighbors(Node source, String name, Object... data);
    void sendToReachable(Node source, String name, Object... data);

    static void joinOrCreateNetwork(BlockEntity tileEntity) {
        // TODO: Implement network joining logic
    }

    static Network joinNewNetwork(Node node) {
        // TODO: Implement network creation
        return null;
    }
}
