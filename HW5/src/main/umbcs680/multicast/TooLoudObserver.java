package umbcs680.multicast;

public class TooLoudObserver implements NoiseObserver {
    private final int threshold;
    private boolean isTooLoud = false;

    public TooLoudObserver(int threshold) {
        this.threshold = threshold;
    }

    @Override
    public void updateNoise(NoiseEvent event) {
        isTooLoud = event.getAWeightedDecibels() > threshold;
        if (isTooLoud) {
            System.out.println("Warning: speaker " + event.getSpeaker() + " is operating at " + event.getAWeightedDecibels() + " dBA which can lead to hearing loss");
        }
    }
    public boolean getIsTooLoud() {
        return isTooLoud;
    }
}