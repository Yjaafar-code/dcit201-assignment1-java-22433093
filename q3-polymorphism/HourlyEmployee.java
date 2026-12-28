// Name: Yasmin Jaafar
// Student ID: 22433093
// Question 3: polymorphism

public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final int hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, int hoursWorked) {
        super(name, staffId, 0.0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hourlyRate * hoursWorked;
        }
        return (160 * hourlyRate) + ((hoursWorked - 160) * hourlyRate * 1.5);
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}