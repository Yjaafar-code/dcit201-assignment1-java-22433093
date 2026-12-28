// Name: Yasmin Jaafar
// Student ID: 22433093
// Question 3: polymorphism

public class Intern extends Employee {
    private static final double STIPEND = 1200.0;
    
    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}