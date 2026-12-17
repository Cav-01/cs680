package umbcs680.strategy;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GrayScaleAdjusterTest {

    @Test
    public void RGBValuesAreAveraged() {
        Color input = new Color(10, 10, 40);
        Color c = new GrayScaleAdjuster().adjust(input);

        assertEquals(20, c.getRedScale());
        assertEquals(20, c.getGreenScale());
        assertEquals(20, c.getBlueScale());
    }
}