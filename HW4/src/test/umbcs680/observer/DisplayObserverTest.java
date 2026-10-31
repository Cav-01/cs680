package umbcs680.observer;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DisplayObserverTest {

    @Test
    void updateStoresSpeaker5AndAWeightedDecibels45() {
        VolumeSensor sensor = new VolumeSensor(5);
        DisplayObserver displayObserver = new DisplayObserver();
        sensor.addObserver(displayObserver);
        sensor.changeVolume(45);
        assertEquals("Speaker 5: 45 dBA", displayObserver.getMessageToPrint());
    }
}