// Name: Emmanuel Boateng 
// Student ID: 22487579
// Question 2: Inheritance (Trotro)

public class Trotro extends Vehicle {

    private static final double TROTRO_RATE_PER_KM = 0.80;

    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    // Uses a cheaper rate, so it replaces the Vehicle formula completely
    @Override
    public double calculateFare(double km) {
        return baseFare + TROTRO_RATE_PER_KM * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}
