import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class ConfigLoader {
    static void readConfig() throws FileNotFoundException {
        File file = new File("config.txt");
        Scanner scanner = new Scanner(file);
        System.out.println("Configuration loaded smoothly: " + scanner.nextLine());
        scanner.close();
    }

    static void createDefaultConfig() {
        try (FileWriter fw = new FileWriter("config.txt")) {
            fw.write("theme=dark\nversion=1.0");
            System.out.println("Missing 'config.txt'. Created new file with default settings.");
        } catch (IOException e) {
            System.out.println("Error saving default configurations.");
        }
    }

    public static void main(String[] args) {
        // Brief Explanation: Catching a missing file exception triggers an automatic operational routine to generate a default fallback file.
        // Remarks: Uses structural exception catching to trigger initialization setup patterns.
        try {
            readConfig();
        } catch (FileNotFoundException e) {
            createDefaultConfig();
        }
    }
}