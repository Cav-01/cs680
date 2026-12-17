package umbcs680.strategy;


public class BinarizationAdjuster implements ColorAdjuster {

    private GrayScaleAdjuster grayScaleAdj = new GrayScaleAdjuster();

    @Override
    public Color adjust(Color color) {

        // it doesn't matter if we use getRedScale() or one of the other two
        // getters, as after adjusting a color to grayscale, each has the same value.
        int value = grayScaleAdj.adjust(color).getRedScale() <= 127 ? 0 : 255;
        return new Color(value, value, value);

    }

}