// Name: Emmanuel Boateng 
// Student ID: 22487579
// Question 2: Inheritance (VipBus)

public class VipBus extends IntercityBus {

    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    // super here means IntercityBus, which itself inherits the Vehicle fare
    @Override
    public double calculateFare(double km) {
        return 1.5 * super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}
