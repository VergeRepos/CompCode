package li.cil.oc.api.network;

public interface Connector extends Node {
    double localBuffer();
    void setLocalBuffer(double value);

    double localBufferSize();
    void setLocalBufferSize(double value);

    double globalBuffer();
    double globalBufferSize();

    double changeBuffer(double delta);
}
