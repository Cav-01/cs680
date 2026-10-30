package umbcs680.state;

public interface State {

    void turnOn(DiscoBall db);
    void turnOff(DiscoBall db);
    void startSpinning(DiscoBall db);
    void stopSpinning(DiscoBall db);
}