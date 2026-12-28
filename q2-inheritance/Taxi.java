// Name: Yasmin Jaafar
// Student ID: 22433093
// Question: 2 - Inheritance (Transport Fares)

public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airconditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airconditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        return airConditioned ? fare * 1.20 : fare;
    }

    @Override
    public String getDetails() {
        String acStatus = airConditioned ? "Yes" : "No";
        return super.getDetails() + ", Air Conditioned: " + acStatus;
    }
}