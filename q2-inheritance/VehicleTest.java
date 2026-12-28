// Name: Yasmin Jaafar
// Student ID: 22433093
// Question: 2 - Inheritance (Transport Fares)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 2.00, "Madina - Accra"),
            new Taxi("GR-5678-24", 4.00, true),
            new IntercityBus("GT-2468-24", 50, 10.00, "ABC Transport"),
            new VipBus("GT-1357-24", 30, 15.00, "XYZ Transport", true)
        };

        double tripDistance = 20.0;

        for (Vehicle vehicle : vehicles) {
            double fare = vehicle.calculateFare(tripDistance);
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", tripDistance, fare);
        }

    }
}