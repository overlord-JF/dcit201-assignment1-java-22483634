// Name: Emmanuel John Quainoo | Student ID: 22483634 | Question 2
public class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;

    public static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        if (registrationNumber == null || registrationNumber.isBlank()
                || capacity <= 0 || baseFare < 0) {
            throw new IllegalArgumentException("Invalid vehicle details.");
        }
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber() {
        return registrationNumber;
    }

    public int getCapacity() {
        return capacity;
    }

    public double calculateFare(double km) {
        if (km < 0) {
            throw new IllegalArgumentException("Distance cannot be negative.");
        }
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails() {
        return "Reg: " + registrationNumber + " | Capacity: " + capacity;
    }
}
