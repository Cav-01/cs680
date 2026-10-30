package umbcs680.state;

public class OffState implements State {
    private static OffState instance = null;

    private OffState() {}

    public static OffState getInstance() {
        if (instance == null) {
            instance = new OffState();
        }
        return instance;
    }
    @Override
    public void turnOn(DiscoBall db) {
        db.changeState(OnState.getInstance());
    }
    // already off
    @Override
    public void turnOff(DiscoBall db) {}

    // cannot start spinning when off
    @Override
    public void startSpinning(DiscoBall db) {}

    // cannot stop spinning when already off
    @Override
    public void stopSpinning(DiscoBall db) {}
}

