package umbcs680.state;

public class StationaryState implements State {
    private static StationaryState instance = null;

    private StationaryState() {}

    public static StationaryState getInstance() {
        if (instance == null) {
            instance = new StationaryState();
        }
        return instance;
    }
    // already on
    @Override
    public void turnOn(DiscoBall db) {}

    @Override
    public void turnOff(DiscoBall db) {
        db.changeState(OffState.getInstance());
    }
    @Override
    public void startSpinning(DiscoBall db) {
        db.changeState(SpinningState.getInstance());
    }
    // already not spinning
    @Override
    public void stopSpinning(DiscoBall db) {}
}

