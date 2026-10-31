package umbcs680.multicast;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class TooLoudObserverTest {
    private VolumeSensor sensor;
    private TooLoudObserver tooLoudObs;

    // for testing: speaker = 1, threshold = 85
    @BeforeEach
    public void setup() {
        sensor = new VolumeSensor(1);
        tooLoudObs = new TooLoudObserver(85);
        sensor.addObserver(tooLoudObs);
    }
    @Test
    void notTooLoudBeforeChangingVolume() {
        assertFalse(tooLoudObs.getIsTooLoud());
    }
    @Test
    void belowThresholdNotTooLoud() {
        sensor.changeVolume(84);
        assertFalse(tooLoudObs.getIsTooLoud());
    }
    @Test
    void atThresholdNotTooLoud() {
        sensor.changeVolume(85);
        assertFalse(tooLoudObs.getIsTooLoud());
    }
    @Test
    void aboveThresholdTooLoud() {
        sensor.changeVolume(86);
        assertTrue(tooLoudObs.getIsTooLoud());
    }
    @Test
    void notTooLoudAfterLoweringVolumeBelowThreshold() {
        sensor.changeVolume(86);
        sensor.changeVolume(84);
        assertFalse(tooLoudObs.getIsTooLoud());
    }
}