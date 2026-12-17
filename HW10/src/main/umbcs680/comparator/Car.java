package umbcs680.comparator;

import java.util.List;

public class Car {
    private final String model, make;
    private final int mileage, year;
    private final float price;

    private int dominationCount;

    public Car(String make, String model, int mileage, int year, float price) {
        this.make = make;
        this.model = model;
        this.mileage = mileage;
        this.year = year;
        this.price = price;
    }

    public float getPrice() { return this.price; }
    public int getMileage() { return this.mileage; }
    public int getYear() { return this.year; }

    public int getDominationCount() { return this.dominationCount; }

    public void setDominationCount(List<Car> usedCars) {
        int count = 0;
        for (Car c : usedCars) {
            if (c.dominates(this)) {
                count++;
            }
        }
        dominationCount = count;
    }

    private boolean dominates(Car other) {
        boolean asGood = this.price <= other.getPrice() && this.mileage <= other.mileage;
        boolean better = this.price < other.getPrice() || this.mileage < other.mileage;
        return asGood && better;
    }
}















