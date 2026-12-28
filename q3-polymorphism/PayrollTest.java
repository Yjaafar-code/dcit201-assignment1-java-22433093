// Name: Yasmin Jaafar
// Student ID: 22433093
// Question 3: polymorphism

import java.util.Locale;

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
             new Employee("John", "E001", 5000.0),
             new HourlyEmployee("Jane", "E002", 25.0, 170),
             new CommissionEmployee("Alice", "E003", 3000.00, 20000.00, 0.05),
             new Intern("Bob", "E004"),
        };

        for (Employee employee : staff) {
            System.out.println(employee);
            System.out.println(Payroll.describe(employee));
            System.out.println();
        }

        System.out.printf(Locale.ROOT, "Total Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee bonusEmployee = staff[2];
        System.out.printf(Locale.ROOT, "10%% bonus for %s: GHS %.2f%n", bonusEmployee.getName(), Payroll.calculateBonus(bonusEmployee));
        System.out.printf(Locale.ROOT, "15%% bonus for %s: GHS %.2f%n", bonusEmployee.getName(), Payroll.calculateBonus(bonusEmployee, 15.0));
    }
}