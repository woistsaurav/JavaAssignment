import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

abstract class Employee {
    String name;
    abstract double calculatePay();

    public Employee(String name) { this.name = name; }
}

class FullTime extends Employee {
    double salary = 4000.0;
    public FullTime(String name) { super(name); }
    @Override double calculatePay() { return salary; }
}

class Contractor extends Employee {
    double hoursWorked = 40;
    double hourlyRate = 35.0;
    public Contractor(String name) { super(name); }
    @Override double calculatePay() { return hoursWorked * hourlyRate; }
}

public class PayrollSystem {
    public static void main(String[] args) {
        ArrayList<Employee> staff = new ArrayList<>();
        staff.add(new FullTime("Alice"));
        staff.add(new Contractor("Bob"));

        // Brief Explanation: Combines a dynamic loop execution over polymorphic objects with file streaming log exporters.
        // Remarks: Demonstrates full feature integration by combining custom polymorphism, lists, and file persistence pipelines.
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("payroll_report.txt"))) {
            for (Employee emp : staff) {
                String output = emp.name + " Gross Pay: $" + emp.calculatePay();
                bw.write(output);
                bw.newLine();
            }
            System.out.println("Report completed and exported to 'payroll_report.txt'.");
        } catch (IOException e) {
            System.out.println("Error saving payroll records.");
        }
    }
}