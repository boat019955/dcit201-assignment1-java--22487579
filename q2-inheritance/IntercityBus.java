// Name: [FULL_NAME]
// Student ID: [STUDENT_ID]
// Question 2: Inheritance (IntercityBus)

public class IntercityBus extends Vehicle {

    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // calculateFare() is not overridden, so the Vehicle version is inherited
    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
