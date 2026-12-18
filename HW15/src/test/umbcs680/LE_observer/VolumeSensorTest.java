package umbcs680.LE_observer;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class VolumeSensorTest {

    @Test
    void changeVolumeUpdatesSensorState() {
        VolumeSensor sensor = new VolumeSensor(1);
        sensor.changeVolume(30);
        assertEquals(30, sensor.getAWeightedDecibels());
        sensor.changeVolume(60);
        assertEquals(60, sensor.getAWeightedDecibels());
    }
}