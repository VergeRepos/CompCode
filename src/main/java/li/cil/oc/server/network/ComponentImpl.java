package li.cil.oc.server.network;

import li.cil.oc.api.network.*;

public class ComponentImpl extends NodeImpl implements Component {
    private final String name;
    private Visibility visibility;

    public ComponentImpl(Environment host, String name, Visibility visibility) {
        super(host, visibility);
        this.name = name;
        this.visibility = visibility;
    }

    @Override public String name() { return name; }

    @Override
    public void setVisibility(Visibility visibility) {
        this.visibility = visibility;
    }

    @Override
    public boolean canBeSeenFrom(Node other) {
        return visibility != Visibility.None;
    }

    @Override
    public boolean canBeReachedFrom(Node other) {
        return visibility != Visibility.None;
    }
}
