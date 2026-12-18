package umbcs680.LE_observer;

public class VolumeSensor extends Observable<NoiseEvent> {
    private int speaker;
    private int aWeightedDecibels;

    public VolumeSensor(int spkr) {
        this.speaker = spkr;
    }
    public void changeVolume(int new_dBA) {
        this.aWeightedDecibels = new_dBA;
        notifyObservers(new NoiseEvent(speaker, new_dBA));
    }
    public int getAWeightedDecibels() {
        return aWeightedDecibels;
    }
}