package umbcs680.state;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class DiscoBallStateTest {
    private DiscoBall db;

    // this setup method sets up a new DiscoBall before each @Test method
    @BeforeEach
    public void setup() {
        db = new DiscoBall();
    }

    // these next three private methods are helpers to make the tests less cluttered
    private DiscoBall onBall() {
        db.turnOn();
        return db;
    }
    private DiscoBall stationaryBall() {
        db.turnOn();
        db.startSpinning();
        db.stopSpinning();
        return db;
    }
    private DiscoBall spinningBall() {
        db.turnOn();
        db.startSpinning();
        return db;
    }

    // testing:
    // for test names, the format is
    // initialState_action_expectedResultingState

    // OffState
    @Test
    public void off_turnOff_off() {
        db.turnOff();
        assertSame(OffState.getInstance(), db.getState());
    }
    @Test
    public void off_turnOn_on() {
        db.turnOn();
        assertSame(OnState.getInstance(), db.getState());
    }
    @Test
    public void off_startSpinning_off() {
        db.startSpinning();
        assertSame(OffState.getInstance(), db.getState());
    }
    @Test
    public void off_stopSpinning_off() {
        db.stopSpinning();
        assertSame(OffState.getInstance(), db.getState());
    }

    // OnState
    @Test
    public void on_turnOff_off() {
        onBall().turnOff();
        assertSame(OffState.getInstance(), db.getState());
    }
    @Test
    public void on_turnOn_on() {
        onBall().turnOn();
        assertSame(OnState.getInstance(), db.getState());
    }
    @Test
    public void on_stopSpinning_on() {
        onBall().stopSpinning();
        assertSame(OnState.getInstance(), db.getState());
    }
    @Test
    public void on_startSpinning_on() {
        onBall().startSpinning();
        assertSame(SpinningState.getInstance(), db.getState());
    }

    // StationaryState
    @Test
    public void stationary_turnOff_off() {
        stationaryBall().turnOff();
        assertSame(OffState.getInstance(), db.getState());
    }
    @Test
    public void stationary_turnOn_stationary() {
        stationaryBall().turnOn();
        assertSame(StationaryState.getInstance(), db.getState());
    }
    @Test
    public void stationary_startSpinning_spinning() {
        stationaryBall().startSpinning();
        assertSame(SpinningState.getInstance(), db.getState());
    }
    @Test
    public void stationary_stopSpinning_stationary() {
        stationaryBall().stopSpinning();
        assertSame(StationaryState.getInstance(), db.getState());
    }

    // SpinningState
    @Test
    public void spinning_turnOff_off() {
        spinningBall().turnOff();
        assertSame(OffState.getInstance(), db.getState());
    }
    @Test
    public void spinning_turnOn_spinning() {
        spinningBall().turnOn();
        assertSame(SpinningState.getInstance(), db.getState());
    }
    @Test
    public void spinning_startSpinning_spinning() {
        spinningBall().startSpinning();
        assertSame(SpinningState.getInstance(), db.getState());
    }
    @Test
    public void spinning_stopSpinning_stationary() {
        spinningBall().stopSpinning();
        assertSame(StationaryState.getInstance(), db.getState());
    }
}