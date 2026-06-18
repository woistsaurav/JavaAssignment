class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class VotingApp {
    static void checkEligibility(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18 to register.");
        }
        System.out.println("Eligibility confirmed! Registration successful.");
    }

    public static void main(String[] args) {
        // Brief Explanation: The method uses 'throw' to halt if rules fail, forcing 'main' to handle it with try-catch.
        // Remarks: Shows how to define, throw, and catch custom exceptions to guard business logic constraints.
        try {
            checkEligibility(16);
        } catch (InvalidAgeException e) {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}