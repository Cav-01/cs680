package umbcs680.comparator;

import java.util.Comparator;

public class YearComparator implements Comparator<Car> {

    @Override
    public int compare(Car c1, Car c2) {
        return Integer.compare(c2.getYear(), c1.getYear());
    }

}