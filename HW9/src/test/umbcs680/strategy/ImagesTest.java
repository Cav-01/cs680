package umbcs680.strategy;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ImagesTest {

    @Test
    public void transformAdjustsAllPixels() {
        Image img = new Image(3, 3);
        img.setColor(0, 0, new Color(10, 20, 30));
        img.setColor(2, 2, new Color(40, 50, 60));

        Image adjusted = Images.transform(img, new GrayScaleAdjuster());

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
}