abstract class ElectronicDevice {
    abstract void powerOn();
}

class Printer extends ElectronicDevice {
    @Override
    void powerOn() { System.out.println("Printer is heating up and powering on."); }
}

class Scanner extends ElectronicDevice {
    @Override
    void powerOn() { System.out.println("Scanner light is flashing and powering on."); }
}

public class DeviceManager {
    public static void main(String[] args) {
        // Brief Explanation: Printer and Scanner instances are stored inside a uniform ElectronicDevice reference array.
        // Remarks: Highlights runtime polymorphism where a common parent reference executes subclass-specific methods.
        ElectronicDevice[] devices = {new Printer(), new Scanner()};

        for (ElectronicDevice d : devices) {
            d.powerOn();
        }
    }
}