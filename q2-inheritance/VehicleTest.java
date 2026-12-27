// Name: Emmanuel Boateng 
// Student ID: 22487579
// Question 2: Inheritance (test program)

public class VehicleTest {

    public static void main(String[] args) {
        double km = 20;

        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-2210-22", 15, 3.00, "Madina to Accra Central"),
            new Taxi("GW-4551-23", 10.00, true),
            new Taxi("GN-7782-21", 10.00, false),
            new IntercityBus("AS-3098-20", 50, 40.00, "Adom Express"),
            new VipBus("GE-6644-25", 30, 40.00, "Royal Coaches", true)
        };

        System.out.println("Fares for a " + km + " km trip");
        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("   Fare: GHS %.2f%n", v.calculateFare(km));
        }

        System.out.println("--- Getters ---");
        System.out.println("Registration number: " + vehicles[0].getRegistrationNumber());
        System.out.println("Taxi capacity (expect 4): " + vehicles[2].getCapacity());
        IntercityBus bus = new IntercityBus("BA-1177-19", 45, 35.00, "Savannah Lines");
        System.out.println("Bus company: " + bus.getCompany());
    }
}
