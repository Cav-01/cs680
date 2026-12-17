package umbcs680.strategy;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ImageTest {

    @Test
    public void newImageHasCorrectDimensions() {
        Image img = new Image(10, 5);
        assertEquals(10, img.getHeight());
        assertEquals(5, img.getWidth());
    }

    @Test
    public void getColorReturnsProperColor() {
        Image img = new Image(10, 10);

        img.setColor(1, 1, new Color(1, 2, 3));
        assertEquals(1, img.getColor(1, 1).getRedScale());
        assertEquals(2, img.getColor(1, 1).getGreenScale());
        assertEquals(3, img.getColor(1, 1).getBlueScale());
    }

    @Test
    public void ColorIsBlackByDefault() {
        Image img = new Image(10, 10);

        assertEquals(0, img.getColor(1, 1).getRedScale());
        assertEquals(0, img.getColor(1, 1).getGreenScale());
        assertEquals(0, img.getColor(1, 1).getBlueScale());
    }

}