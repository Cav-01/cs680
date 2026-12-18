package umbcs680.LE_observer;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class DisplayObserverTest {

    @Test
    void updateStoresSpeaker5AndAWeightedDecibels45() {
        VolumeSensor sensor = new VolumeSensor(5);

        String[] messageToPrint = {""}; // if this were created inside the lambda, we
                                        // wouldn't be able to use it outside of it.
        // making it a string array is how i allow the lambda to "mutate" it.

        sensor.addObserver(
                    (sender, event) -> {
                            messageToPrint[0] = "Speaker " + event.getSpeaker() + ": " + event.getAWeightedDecibels() + " dBA";
                            System.out.println(messageToPrint[0]);
                            }
                        );

        sensor.changeVolume(45);
        assertEquals("Speaker 5: 45 dBA", messageToPrint[0]);
    }
}