package li.cil.oc.test;

import li.cil.oc.server.network.NodeImpl;
import li.cil.oc.server.network.NetworkImpl;
import li.cil.oc.server.network.ComponentImpl;
import li.cil.oc.api.network.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class NetworkGraphTest {
    @Test
    public void testNodeCreation() {
        Environment host = new Environment() {
            @Override public Node node() { return null; }
            @Override public void onConnect(Node node) {}
            @Override public void onDisconnect(Node node) {}
            @Override public void onMessage(Message message) {}
        };

        NodeImpl node = new NodeImpl(host, Visibility.Neighbors);
        assertNotNull(node.address());
        assertEquals(Visibility.Neighbors, node.reachability());
        assertNull(node.network());
    }

    @Test
    public void testNetworkConnection() {
        Environment host1 = new Environment() {
            @Override public Node node() { return null; }
            @Override public void onConnect(Node node) {}
            @Override public void onDisconnect(Node node) {}
            @Override public void onMessage(Message message) {}
        };

        Environment host2 = new Environment() {
            @Override public Node node() { return null; }
            @Override public void onConnect(Node node) {}
            @Override public void onDisconnect(Node node) {}
            @Override public void onMessage(Message message) {}
        };

        NodeImpl node1 = new NodeImpl(host1, Visibility.Network);
        NodeImpl node2 = new NodeImpl(host2, Visibility.Network);

        NetworkImpl network = new NetworkImpl();
        network.add(node1);
        network.add(node2);
        network.connect(node1, node2);

        assertTrue(network.neighbors(node1).contains(node2));
        assertTrue(network.neighbors(node2).contains(node1));
    }

    @Test
    public void testComponentVisibility() {
        Environment host = new Environment() {
            @Override public Node node() { return null; }
            @Override public void onConnect(Node node) {}
            @Override public void onDisconnect(Node node) {}
            @Override public void onMessage(Message message) {}
        };

        ComponentImpl component = new ComponentImpl(host, "gpu", Visibility.Network);
        assertEquals("gpu", component.name());
        assertTrue(component.canBeSeenFrom(null));
        assertTrue(component.canBeReachedFrom(null));
    }
}