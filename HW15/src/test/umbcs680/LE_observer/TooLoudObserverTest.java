package umbcs680.LE_observer;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class TooLoudObserverTest {
    private VolumeSensor sensor;

    private boolean[] isTooLoud;


    // for testing: speaker = 1, threshold = 85
    @BeforeEach
    public void setup() {
        int threshold = 85;
        sensor = new VolumeSensor(1);
        isTooLoud = new boolean[] {false};

        sensor.addObserver(
                (sender, event) -> {
                    isTooLoud[0] = event.getAWeightedDecibels() > threshold;
                    if (isTooLoud[0]) {
                        System.out.println("Warning: speaker " + event.getSpeaker() + " is operating at " + event.getAWeightedDecibels() + " dBA which can lead to hearing loss");
                    }
                    }
                    );
    }

    @Test
    void notTooLoudBeforeChangingVolume() {
        assertFalse(isTooLoud[0]);
    }
    @Test
    void belowThresholdNotTooLoud() {
        sensor.changeVolume(84);
        assertFalse(isTooLoud[0]);
    }
    @Test
    void atThresholdNotTooLoud() {
        sensor.changeVolume(85);
        assertFalse(isTooLoud[0]);
    }
    @Test
    void aboveThresholdTooLoud() {
        sensor.changeVolume(86);
        assertTrue(isTooLoud[0]);
    }
    @Test
    void notTooLoudAfterLoweringVolumeBelowThreshold() {
        sensor.changeVolume(86);
        sensor.changeVolume(84);
        assertFalse(isTooLoud[0]);
    }
}