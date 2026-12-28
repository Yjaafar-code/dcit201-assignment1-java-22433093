// Name: Yasmin Jaafar
// Student ID: 22433093
// Question 3: polymorphism

import java.util.Locale;

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    public static double calculateBonus(Employee employee) {
        return calculateBonus(employee, 10.0);
    }

    public static double calculateBonus(Employee employee, double percent) {
        return employee.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee employee) {
        if (employee instanceof HourlyEmployee hourly) {
            return String.format(Locale.ROOT, "%s worked %.2f hours.", employee.getName(), hourly.getHoursWorked());
        } 
        
        if (employee instanceof CommissionEmployee commission) {
            return String.format(Locale.ROOT, "%s sold GHS %.2f.", employee.getName(), commission.getSalesTotal());
        } 
        
        if (employee instanceof Intern intern) {
            return String.format(Locale.ROOT, "%s is on a fixed amount of GHS %.2f.", employee.getName(), intern.calculatePay());
        } 
        
        return String.format(Locale.ROOT, "%s is on a fixed amount of GHS %.2f.", employee.getName(), employee.calculatePay());
    }
}