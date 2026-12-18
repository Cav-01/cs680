package umbcs680.LE_strategy;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ColorAdjusterTest {


    // 2 new lambda expressions that replaced the strategy classes:

    private final ColorAdjuster grayScaleAdjuster =
            (Color color) -> {
                    int r = color.getRedScale();
                    int g = color.getGreenScale();
                    int b = color.getBlueScale();
                    int avg = (r + g + b) / 3;
                    return new Color(avg, avg, avg);
            };

    private final ColorAdjuster binarizationAdjuster =
            (Color color) -> {
                int value = grayScaleAdjuster.adjust(color).getRedScale() <= 127 ? 0 : 255;
                return new Color(value, value, value);
            };


    // adjuster testing:

    @Test
    public void RGBValuesAreAveraged() {

        Color c = grayScaleAdjuster.adjust(new Color(10, 10, 40));

        assertEquals(20, c.getRedScale());
        assertEquals(20, c.getGreenScale());
        assertEquals(20, c.getBlueScale());
    }

    @Test
    public void RGBValues127BecomeBlack() {
        Color input = new Color(127, 127, 127);
        Color c = binarizationAdjuster.adjust(input);

        assertEquals(0, c.getRedScale());
        assertEquals(0, c.getGreenScale());
        assertEquals(0, c.getBlueScale());
    }

    @Test
    public void RGBValues128BecomeWhite() {
        Color input = new Color(128, 128, 128);
        Color c = binarizationAdjuster.adjust(input);

        assertEquals(255, c.getRedScale());
        assertEquals(255, c.getGreenScale());
        assertEquals(255, c.getBlueScale());
    }

    @Test
    public void usesAverageRGBValueAndNotJustOneChannel() {
        Color input = new Color(255, 0, 0);
        Color c = binarizationAdjuster.adjust(input);
        // GrayScaleAdjuster runs before the binarization step, and ((255 + 0 + 0) / 3) <= 127
        assertEquals(0, c.getRedScale());
        assertEquals(0, c.getGreenScale());
        assertEquals(0, c.getBlueScale());
    }


    // images testing:

    @Test
    public void transformAdjustsAllPixels() {
        Image img = new Image(3, 3);
        img.setColor(0, 0, new Color(10, 20, 30));
        img.setColor(2, 2, new Color(40, 50, 60));

        Image adjusted = Images.transform(img, grayScaleAdjuster);

        int[][] expected = { {20, 0, 0}, {0, 0, 0}, {0, 0, 50} };

        for (int y = 0; y < img.getHeight(); y++) {
            for (int x = 0; x < img.getWidth(); x++) {
                Color c = adjusted.getColor(x, y);
                assertEquals(expected[y][x], c.getRedScale());
                assertEquals(expected[y][x], c.getGreenScale());
                assertEquals(expected[y][x], c.getBlueScale());
            }
        }
    }


    // image testing:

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