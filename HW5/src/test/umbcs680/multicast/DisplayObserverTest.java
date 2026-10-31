package umbcs680.multicast;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DisplayObserverTest {

    @Test
    void updateStoresSpeaker5AndAWeightedDecibels45() {
        VolumeSensor sensor = new VolumeSensor(5);
        DisplayObserver displayObserver = new DisplayObserver();
        sensor.addObserver(displayObserver);
        sensor.changeVolume(45);
        assertEquals("Speaker 5: 45 dBA", displayObserver.getNoiseMessageToPrint());
    }
    @Test
    void updateStoresSpeaker6AndTemperature50() {
        TemperatureSensor sensor = new TemperatureSensor(6);
        DisplayObserver displayObserver = new DisplayObserver();
        sensor.addObserver(displayObserver);
        sensor.changeTemperature(50);
        assertEquals("Speaker 6: 50 degrees C", displayObserver.getTemperatureMessageToPrint());
    }
    @Test
    void singleDisplayObserverObservesBothSensorTypes() {
        VolumeSensor vSensor = new VolumeSensor(5);
        DisplayObserver displayObserver = new DisplayObserver();
        vSensor.addObserver(displayObserver);
        vSensor.changeVolume(45);

        TemperatureSensor tSensor = new TemperatureSensor(6);
        tSensor.addObserver(displayObserver);
        tSensor.changeTemperature(50);

        assertEquals("Speaker 5: 45 dBA", displayObserver.getNoiseMessageToPrint());
        assertEquals("Speaker 6: 50 degrees C", displayObserver.getTemperatureMessageToPrint());
    }
}