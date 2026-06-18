import java.util.ArrayList;
import java.util.Arrays;

public class DuplicateFinder {
    public static void main(String[] args) {
        ArrayList<String> guestList = new ArrayList<>(Arrays.asList("Alice", "Bob", "Alice", "Charlie", "Bob", "David"));

        System.out.println("Duplicate names found:");
        // Brief Explanation: Uses a nested loop mechanism to systematically check items against subsequent elements using .equals().
        // Remarks: Teaches collection scanning techniques using classic nested loop index tracking.
        for (int i = 0; i < guestList.size(); i++) {
            for (int j = i + 1; j < guestList.size(); j++) {
                if (guestList.get(i).equals(guestList.get(j))) {
                    System.out.println("- " + guestList.get(i));
                    break;
                }
            }
        }
    }
}