import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class LogReader {
    public static void main(String[] args) {
        ArrayList<String> errorLogs = new ArrayList<>();
        File file = new File("server.log");

        // Brief Explanation: Reads an external file line-by-line, filters items using .contains(), and saves results into an ArrayList.
        // Remarks: Demonstrates conditional string filtering during streaming data import routines.
        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (line.contains("ERROR")) {
                    errorLogs.add(line);
                }
            }
            System.out.println("Extracted error logs: " + errorLogs);
        } catch (FileNotFoundException e) {
            System.out.println("Log file 'server.log' not found. Please create it first.");
        }
    }
}