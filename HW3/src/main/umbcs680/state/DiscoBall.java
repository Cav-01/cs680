package umbcs680.state;

public class DiscoBall {
    private State state = OffState.getInstance();

    protected void changeState(State newState) {
        state = newState;
    }

    public State getState() {
        return state;
    }

    public void turnOn() { state.turnOn(this); }
    public void turnOff() { state.turnOff(this); }
    public void startSpinning() { state.startSpinning(this); }
    public void stopSpinning() { state.stopSpinning(this); }
}