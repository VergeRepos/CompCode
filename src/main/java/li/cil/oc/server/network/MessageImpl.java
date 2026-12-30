package li.cil.oc.server.network;

import li.cil.oc.api.network.*;

public class MessageImpl implements Message {
    private final Node source;
    private final String name;
    private final Object[] data;
    private boolean canceled = false;

    public MessageImpl(Node source, String name, Object[] data) {
        this.source = source;
        this.name = name;
        this.data = data;
    }

    @Override public Node source() { return source; }
    @Override public String name() { return name; }
    @Override public Object[] data() { return data; }
    @Override public void cancel() { canceled = true; }
    @Override public boolean isCanceled() { return canceled; }
}
