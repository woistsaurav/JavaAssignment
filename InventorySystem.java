interface Discountable {
    void applyDiscount(double pct);
}

class Electronics implements Discountable {
    String name;
    double price;

    public Electronics(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public void applyDiscount(double pct) {
        this.price -= this.price * (pct / 100.0);
        System.out.println(name + " discounted price: $" + this.price);
    }
}

public class InventorySystem {
    public static void main(String[] args) {
        Electronics[] inventory = {
                new Electronics("Laptop", 1000.0),
                new Electronics("Smartphone", 500.0)
        };

        // Brief Explanation: Loops through an array of objects bound by an interface to apply price manipulations.
        // Remarks: Combines processing loops with arrays to uniformly run interface methods across objects.
        for (Electronics e : inventory) {
            e.applyDiscount(10.0);
        }
    }
}