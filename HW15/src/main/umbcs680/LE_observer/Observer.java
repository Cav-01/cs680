package umbcs680.LE_observer;

public interface Observer<T> {
	public void update(Observable<T> sender, T event);
}
