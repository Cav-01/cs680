package umbcs680.LE_comparator;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

public class CarComparatorTest {

    private Car a = new Car("Suzuki", "Esteem", 350000, 2002, 499);
    private Car b = new Car("Honda", "Pilot", 190000, 2008, 1999);
    private Car c = new Car("Ford", "Ranger", 200000, 2007, 7999);
    private Car d = new Car("Toyota", "Corolla", 20000, 2020, 20000);
    private Car e = new Car("Toyota", "Camry", 350000, 2024, 15000);
    private Car f = new Car("Ford", "Fiesta", 19000, 2021, 19000);
    private Car g = new Car("Honda", "Accord", 180000, 2021, 7500);

    private ArrayList<Car> createCarList() {
        return new ArrayList<>(List.of(a, b, c, d, e, f, g));
    }

    @Test
    public void testPriceComparator() {
        ArrayList<Car> cars = createCarList();

        // without Comparator.comparing()
        Collections.sort(cars, (Car c1, Car c2) -> Float.compare(c1.getPrice(), c2.getPrice()));

        assertEquals(List.of(a, b, g, c, e, f, d), cars);
    }

    @Test
    public void testMileageComparator() {
        ArrayList<Car> cars = createCarList();

        // with Comparator.comparing()
        Collections.sort(cars, Comparator.comparing(Car::getMileage));

        assertEquals(List.of(f, d, g, b, c, a, e), cars);
    }

    @Test
    public void testYearComparator() {
        ArrayList<Car> cars = createCarList();
        Collections.sort(cars, Comparator.comparing(Car::getYear, Comparator.reverseOrder()));
        assertEquals(List.of(e, f, g, d, b, c, a), cars);
    }

    @Test
    public void testParetoComparator() {
        ArrayList<Car> cars = createCarList();
        for (Car car : cars) {
            car.setDominationCount(cars);
        }

        Collections.sort(cars, Comparator.comparing(Car::getDominationCount));
        assertEquals(List.of(a, b, f, g, d, c, e), cars);
    }

}