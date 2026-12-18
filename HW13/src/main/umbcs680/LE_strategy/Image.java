package umbcs680.LE_strategy;

import java.util.ArrayList;

public class Image {

    private int height;
    private int width;
    private ArrayList<ArrayList<Color>> pixels = new ArrayList<>();

    public Image(int h, int w) {
        this.height = h;
        this.width = w;
        for (int y = 0; y < h; y++) {
            ArrayList<Color> row = new ArrayList<>();
            for (int x = 0; x < w; x++) {
                row.add(new Color(0, 0, 0)); // default each pixel to black
            }
            pixels.add(row);
        }
    }

    public int getHeight() { return this.height; }
    public int getWidth() { return this.width; }

    public Color getColor(int x, int y) { return pixels.get(y).get(x); }
    public void setColor(int x, int y, Color c) {
        pixels.get(y).set(x, c);
    }

}