package umbcs680.multicast;

import java.util.LinkedList;
import java.util.List;

public class VolumeSensor {
    private LinkedList<NoiseObserver> observers = new LinkedList<>();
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


    public void addObserver(NoiseObserver o) {
        observers.add(o);
    }

    public void clearObservers() {
        observers.clear();

    }
    public List<NoiseObserver> getObservers(){
        return observers;
    }

    public int countObservers() {
        return observers.size();

    }
    public void removeObserver(NoiseObserver o) {
        observers.remove(o);
    }

    public void notifyObservers(NoiseEvent event) {
        for(NoiseObserver ob: observers) {
            ob.updateNoise(event);
        }
//		observers.forEach( (observer)->{observer.update(this, event);} );
    }

}
