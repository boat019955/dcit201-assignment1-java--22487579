// Name: Emmanuel Boateng 
// Student ID: 22487579
// Question 2: Inheritance (Taxi)

public class Taxi extends Vehicle {

    private static final int TAXI_CAPACITY = 4;

    private boolean airConditioned;

    // No capacity parameter: a taxi always has a capacity of 4
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20; // 20% more for A/C
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}
