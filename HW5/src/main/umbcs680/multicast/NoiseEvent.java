package umbcs680.multicast;

public class NoiseEvent {
    private final int speaker;
    private final int aWeightedDecibels;

    public NoiseEvent(int spkr, int dBA) {
        this.speaker = spkr;
        this.aWeightedDecibels = dBA;
    }
    public int getSpeaker() {
        return speaker;
    }
    public int getAWeightedDecibels() {
        return aWeightedDecibels;
    }
}