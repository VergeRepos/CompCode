package li.cil.oc.server.network;

import li.cil.oc.api.network.*;
import java.util.*;

public class NetworkImpl implements Network {
    private final Map<String, Node> nodes = new HashMap<>();
    private final Map<Node, Set<Node>> edges = new HashMap<>();

    public void add(Node node) {
        nodes.put(node.address(), node);
        edges.put(node, new HashSet<>());
    }

    @Override
    public void remove(Node node) {
        nodes.remove(node.address());
        Set<Node> neighbors = edges.remove(node);
        if (neighbors != null) {
            for (Node neighbor : neighbors) {
                Set<Node> backNeighbors = edges.get(neighbor);
                if (backNeighbors != null) {
                    backNeighbors.remove(node);
                }
            }
        }
    }

    @Override
    public void connect(Node a, Node b) {
        edges.computeIfAbsent(a, k -> new HashSet<>()).add(b);
        edges.computeIfAbsent(b, k -> new HashSet<>()).add(a);
    }

    @Override
    public void disconnect(Node a, Node b) {
        Set<Node> neighborsA = edges.get(a);
        if (neighborsA != null) neighborsA.remove(b);
        Set<Node> neighborsB = edges.get(b);
        if (neighborsB != null) neighborsB.remove(a);
    }

    @Override
    public Node node(String address) { return nodes.get(address); }

    @Override
    public Iterable<Node> nodes() { return nodes.values(); }

    @Override
    public Iterable<Node> neighbors(Node node) { return edges.getOrDefault(node, Collections.emptySet()); }

    @Override
    public void sendToAddress(Node source, String target, String name, Object... data) {
        Node targetNode = nodes.get(target);
        if (targetNode != null && targetNode.host() != null) {
            targetNode.host().onMessage(new MessageImpl(source, name, data));
        }
    }

    @Override
    public void sendToNeighbors(Node source, String name, Object... data) {
        Set<Node> neighbors = edges.get(source);
        if (neighbors != null) {
            Message msg = new MessageImpl(source, name, data);
            for (Node n : neighbors) {
                if (n.host() != null) n.host().onMessage(msg);
            }
        }
    }

    @Override
    public void sendToReachable(Node source, String name, Object... data) {
        Message msg = new MessageImpl(source, name, data);
        for (Node n : nodes.values()) {
            if (n != source && n.host() != null) {
                n.host().onMessage(msg);
            }
        }
    }
}
