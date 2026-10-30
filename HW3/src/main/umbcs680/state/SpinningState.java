package umbcs680.state;

public class SpinningState implements State {
    private static SpinningState instance = null;

    private SpinningState() {}

    public static SpinningState getInstance() {
        if (instance == null) {
            instance = new SpinningState();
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
    // already spinning
    @Override
    public void startSpinning(DiscoBall db) {}

    @Override
    public void stopSpinning(DiscoBall db) {
        db.changeState(StationaryState.getInstance());
    }
}