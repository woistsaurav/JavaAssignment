import java.util.ArrayList;
import java.util.Arrays;

public class GradeFilter {
    public static void main(String[] args) {
        ArrayList<Integer> scores = new ArrayList<>(Arrays.asList(95, 82, 35, 40, 90, 12));

        // Brief Explanation: Uses an enhanced for-each loop to iterate and apply standard sequential if-else logic to filter grades.
        // Remarks: Focuses on dynamic collection iteration and basic multi-way conditional decision logic.
        for (int score : scores) {
            if (score >= 90) {
                System.out.println(score + ": Distinction");
            } else if (score >= 40) {
                System.out.println(score + ": Pass");
            } else {
                System.out.println(score + ": Fail");
            }
        }
    }
}