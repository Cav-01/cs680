package umbcs680.comparator;

import java.util.Comparator;

public class PriceComparator implements Comparator<Car> {

    @Override
    public int compare(Car c1, Car c2) {
        return Float.compare(c1.getPrice(), c2.getPrice());
    }

}