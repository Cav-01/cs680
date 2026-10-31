package umbcs680.multicast;

import java.util.LinkedList;
import java.util.List;

public class TemperatureSensor {
    private LinkedList<TemperatureObserver> observers = new LinkedList<>();
    private int speaker;
    private int temperature;

    public TemperatureSensor(int spkr) {
        this.speaker = spkr;
    }
    public void changeTemperature(int newTemp) {
        this.temperature = newTemp;
        notifyObservers(new TemperatureEvent(speaker, newTemp));
    }
    public int getTemperature() {
        return temperature;
    }


    public void addObserver(TemperatureObserver o) {
        observers.add(o);
    }

    public void clearObservers() {
        observers.clear();

    }
    public List<TemperatureObserver> getObservers(){
        return observers;
    }

    public int countObservers() {
        return observers.size();

    }
    public void removeObserver(TemperatureObserver o) {
        observers.remove(o);
    }

    public void notifyObservers(TemperatureEvent event) {
        for(TemperatureObserver ob: observers) {
            ob.updateTemperature(event);
        }
//		observers.forEach( (observer)->{observer.update(this, event);} );
    }

}
