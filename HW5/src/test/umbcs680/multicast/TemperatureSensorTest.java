package umbcs680.multicast;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TemperatureSensorTest {

    @Test
    void changeTemperatureUpdatesSensorState() {
        TemperatureSensor sensor = new TemperatureSensor(1);
        sensor.changeTemperature(45);
        assertEquals(45, sensor.getTemperature());
        sensor.changeTemperature(60);
        assertEquals(60, sensor.getTemperature());
    }
}