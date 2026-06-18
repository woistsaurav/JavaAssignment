import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class SalesLogger {
    public static void main(String[] args) {
        double[] sales = {120.50, 340.00, 210.75, 450.20, 95.00, 610.30, 305.40};

        // Brief Explanation: Utilizes a try-with-resources block to write elements of a primitive array to a file line-by-line.
        // Remarks: Demonstrates basic file writing, buffer management, and automatic resource closing.
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("weekly_sales.txt"))) {
            for (double s : sales) {
                bw.write(String.valueOf(s));
                bw.newLine();
            }
            System.out.println("Sales successfully logged to 'weekly_sales.txt'!");
        } catch (IOException e) {
            System.out.println("An error occurred while writing the file.");
        }
    }
}