package umbcs680.LE_strategy;


public class Images {

    public static Image transform(Image image, ColorAdjuster adjuster) {
        Image adjusted = new Image(image.getHeight(), image.getWidth());

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                adjusted.setColor(x, y, adjuster.adjust(image.getColor(x, y)));
            }
        }
        return adjusted;
    }
}