package umbcs680.observer;

public class DisplayObserver implements Observer<NoiseEvent> {
    private String messageToPrint = "";

    @Override
    public void update(Observable<NoiseEvent> sender, NoiseEvent event) {
        messageToPrint = "Speaker " + event.getSpeaker() + ": " + event.getAWeightedDecibels() + " dBA";
        System.out.println(messageToPrint);
    }

    public String getMessageToPrint() {
        return messageToPrint;
    }
}