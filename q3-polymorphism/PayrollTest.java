// Name: Emmanuel Boateng 
// Student ID: 22487579
// Question 3: Polymorphism (test program)

public class PayrollTest {

    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Osei", "S001", 4500),
            new HourlyEmployee("Kwame Asante", "H001", 20, 170),
            new CommissionEmployee("Efua Quaye", "C001", 2000, 30000, 0.05),
            new Intern("Yaw Darko", "I001")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("--- Total payroll ---");
        System.out.printf("Total: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default 10%%: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Chosen 15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        System.out.println("--- Overtime check at GHS 20 per hour ---");
        Employee noOvertime = new HourlyEmployee("Test Worker", "H002", 20, 160);
        Employee oneExtraHour = new HourlyEmployee("Test Worker", "H003", 20, 161);
        System.out.printf("160 hours (expect 3200.00): %.2f%n", noOvertime.calculatePay());
        System.out.printf("161 hours (expect 3230.00): %.2f%n", oneExtraHour.calculatePay());
    }
}
