package umbcs680.multicast;

public class DisplayObserver implements TemperatureObserver, NoiseObserver {
    private String noiseMessageToPrint = "";
    private String temperatureMessageToPrint = "";


    @Override
    public void updateTemperature(TemperatureEvent event) {
        temperatureMessageToPrint = "Speaker " + event.getSpeaker() + ": " + event.getTemperature() + " degrees C";
        System.out.println(temperatureMessageToPrint);
    }
    @Override
    public void updateNoise(NoiseEvent event) {
        noiseMessageToPrint = "Speaker " + event.getSpeaker() + ": " + event.getAWeightedDecibels() + " dBA";
        System.out.println(noiseMessageToPrint);
    }

    public String getTemperatureMessageToPrint() {
        return temperatureMessageToPrint;
    }
    public String getNoiseMessageToPrint() {
        return noiseMessageToPrint;
    }
}