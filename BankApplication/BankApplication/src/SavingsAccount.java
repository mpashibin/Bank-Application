// Author: Mady Pashibin
// Date: 03/15/24
// Purpose: Create a Savings Account subclass that inherits from the Bank Account superclass
public class SavingsAccount extends BankAccount {

    // Assign MIN_BALANCE as a constant variable
    private static final double MIN_BALANCE = 5.00;

    // Overloaded Constructor

    public SavingsAccount(double balance) {
        super(balance);
    }

    // Override Methods

    // Override the superclasses withdraw method to make calculations using the Savings Account amounts

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            super.withdraw(amount);
        } else {
            System.out.println("Withdrawal amount exceeds minimum balance.");
        }
    }

    // Override the superclasses toString method to display the Savings Account amounts

    @Override
    public String toString() {
        return "Savings " + super.toString() + "\nMinimum Balance: $" + String.format("%.2f", MIN_BALANCE);
    }

}
