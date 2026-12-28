// Name: Emmanuel Boateng
// Student ID: 22487579 
// Question 3: Polymorphism (sales staff on commission)

public class CommissionEmployee extends Employee {

    private double salesTotal;
    private double commissionRate; // a fraction, for example 0.05 means 5%

    public CommissionEmployee(String name, String staffId, double baseSalary,
                              double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }

    public double getSalesTotal() {
        return salesTotal;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + salesTotal * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
