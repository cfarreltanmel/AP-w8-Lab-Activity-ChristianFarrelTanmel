package ap.w8.christianfarreltanmel;

public class HourSalariedEmployee extends Employee {
    private double hourlySalary;
    public HourSalariedEmployee(String name, String id, double salary) {
        super(name, id);
        this.hourlySalary = salary;
    }
    @Override
    public double getPaymentAmount() {
        return hourlySalary;
    }
}
