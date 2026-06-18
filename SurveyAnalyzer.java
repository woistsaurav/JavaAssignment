public class SurveyAnalyzer {
    public static void main(String[] args) {
        int[] responses = {1, 2, 5, 4, 3, 5, 2, 1, 4, 5, 3, 2, 4, 4, 5, 1, 2, 3};
        int[] freq = new int[6];

        // Brief Explanation: Eliminates standard if-else blocks by directly mapping response numbers to index values of a tracker array.
        // Remarks: Focuses on using value-to-index mapping transformations to create count tracking arrays.
        for (int r : responses) {
            freq[r]++;
        }

        System.out.println("Rating : Frequency Count");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + "      : " + freq[i]);
        }
    }
}