package umbcs680.multicast;

public class TemperatureEvent {
    private final int speaker;
    private final int temperature;

    TemperatureEvent(int spkr, int temp) {
        this.speaker = spkr;
        this.temperature = temp;
    }
    public int getSpeaker() {
        return speaker;
    }
    public int getTemperature() {
        return temperature;
    }
}