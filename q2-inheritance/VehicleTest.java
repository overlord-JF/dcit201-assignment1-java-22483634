// Name: Emmanuel John Quainoo | Student ID: 22483634 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina to Legon"),
            new Taxi("GT-4567-24", 10.00, true),
            new IntercityBus("GW-2222-24", 45, 25.00, "STC"),
            new VipBus("GV-8888-24", 30, 40.00, "VIP Jeoun", true)
        };

        System.out.println("=== QUESTION 2: INHERITANCE TEST ===");
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", vehicle.calculateFare(20));
            System.out.println();
        }
    }
}
