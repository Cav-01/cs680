package umbcs680.strategy;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BinarizationAdjusterTest {

    @Test
    public void RGBValues127BecomeBlack() {
        Color input = new Color(127, 127, 127);
        Color c = new BinarizationAdjuster().adjust(input);

        assertEquals(0, c.getRedScale());
        assertEquals(0, c.getGreenScale());
        assertEquals(0, c.getBlueScale());
    }

    @Test
    public void RGBValues128BecomeWhite() {
        Color input = new Color(128, 128, 128);
        Color c = new BinarizationAdjuster().adjust(input);

        assertEquals(255, c.getRedScale());
        assertEquals(255, c.getGreenScale());
        assertEquals(255, c.getBlueScale());
    }

    @Test
    public void usesAverageRGBValueAndNotJustOneChannel() {
        Color input = new Color(255, 0, 0);
        Color c = new BinarizationAdjuster().adjust(input);
        // GrayScaleAdjuster runs before the binarization step, and ((255 + 0 + 0) / 3) <= 127
        assertEquals(0, c.getRedScale());
        assertEquals(0, c.getGreenScale());
        assertEquals(0, c.getBlueScale());
    }
}