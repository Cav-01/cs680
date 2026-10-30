package umbcs680.state;

public class OnState implements State {
    private static OnState instance = null;

    private OnState() {}

    public static OnState getInstance() {
        if (instance == null) {
            instance = new OnState();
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