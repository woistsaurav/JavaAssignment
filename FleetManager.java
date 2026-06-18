import java.util.ArrayList;

abstract class Vehicle {
    abstract double calculateFee();
}

class Bike extends Vehicle {
    @Override
    double calculateFee() { return 15.0; }
}

class Bus extends Vehicle {
    @Override
    double calculateFee() { return 80.0; }
}

public class FleetManager {
    public static void main(String[] args) {
        ArrayList<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Bike());
        fleet.add(new Bus());

        // Brief Explanation: Subclasses override calculateFee() uniquely, and instances are managed within a unified dynamic list.
        // Remarks: Integrates method overriding and standard parent collection processing within an ArrayList.
        for (Vehicle v : fleet) {
            System.out.println("Vehicle Rental Fee: $" + v.calculateFee());
        }
    }
}