class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public void withdraw(double amt) {
        if (amt > 0 && amt <= balance) {
            balance -= amt;
            System.out.println("Successfully withdrew: $" + amt + " | Current Balance: $" + balance);
        } else {
            System.out.println("Transaction Failed: Invalid amount or insufficient balance.");
        }
    }

    public double getBalance() { return balance; }
}

public class ATMSimulation {
    public static void main(String[] args) {
        // Brief Explanation: The core field is kept private, forcing data mutations through a safe, validated method.
        // Remarks: Shows data shielding using visibility keywords to protect inner object states from bad inputs.
        BankAccount account = new BankAccount(500.0);
        account.withdraw(150.0);
        account.withdraw(600.0);
    }
}