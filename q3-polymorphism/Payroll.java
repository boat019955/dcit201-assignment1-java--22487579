// Name: Emmanuel Boateng 
// Student ID: 22487579
// Question 3: Polymorphism (payroll calculations)

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay(); // each object works out its own pay
        }
        return total;
    }

    // Default bonus is 10% of pay
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // percent is a whole percentage, for example 15 means 15%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f", c.getName(), c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}
