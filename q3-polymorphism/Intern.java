// Name: Emmanuel Boateng 
// Student ID: 22487579
// Question 3: Polymorphism (interns)

public class Intern extends Employee {

    private static final double STIPEND = 1200.0;

    // The stipend goes to super, so calculatePay() does not need overriding
    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
