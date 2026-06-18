abstract class StorageUnit {
    int id;
    double capacity;

    public StorageUnit(int id, double capacity) {
        this.id = id;
        this.capacity = capacity;
    }
}

interface Refrigerated {
    void adjustTemp(int t);
}

class ColdBox extends StorageUnit implements Refrigerated {
    private int currentTemp;

    public ColdBox(int id, double capacity, int initialTemp) {
        super(id, capacity);
        this.currentTemp = initialTemp;
    }

    @Override
    public void adjustTemp(int t) {
        this.currentTemp = t;
        System.out.println("ColdBox " + id + " temperature adjusted to: " + currentTemp + "°C");
    }
}

public class WarehouseSystem {
    public static void main(String[] args) {
        // Brief Explanation: ColdBox inherits attributes from StorageUnit and implements the Refrigerated interface contract.
        ColdBox myBox = new ColdBox(101, 500.5, 4);
        myBox.adjustTemp(2);
    }
}