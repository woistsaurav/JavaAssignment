import java.util.InputMismatchException;
import java.util.Scanner;

public class SafeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Brief Explanation: A single try block guards against mismatched input types and mathematical division by zero errors.
        // Remarks: Demonstrates handling multiple disparate exception types generated from a single code flow.
        try {
            System.out.print("Enter first integer: ");
            int a = scanner.nextInt();
            System.out.print("Enter second integer: ");
            int b = scanner.nextInt();

            int res = a / b;
            System.out.println("Result: " + res);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } catch (InputMismatchException e) {
            System.out.println("Error: Please provide integer inputs only.");
        }
    }
}