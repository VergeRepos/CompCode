package li.cil.oc.api.network;

public interface Component extends Node {
    String name();
    void setVisibility(Visibility visibility);
    boolean canBeSeenFrom(Node other);
    boolean canBeReachedFrom(Node other);
}
