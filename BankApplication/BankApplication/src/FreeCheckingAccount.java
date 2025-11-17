// Author: Mady Pashibin
// Date: 03/15/24
// Purpose: Create a Free Checking Account subclass that inherits from the Bank Account superclass
public class FreeCheckingAccount extends BankAccount{

    // Assign MIN_BALANCE as a constant variable
    private static final double MIN_BALANCE = 100.00;

    // Overloaded Constructor

    public FreeCheckingAccount(double balance) {
        super(balance);
    }

    // Override Methods

    // Override the superclasses withdraw method to make calculations using the Free Checking Accounts amounts

    @Override
    public void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            super.withdraw(amount);
        } else {
            System.out.println("Withdrawal amount exceeds minimum balance.");
        }
    }

    // Override the superclasses toString method to display the Free Checking Account amounts

    @Override
    public String toString() {
        return "Free Checking " + super.toString() + "\nMinimum Balance: $" + String.format("%.2f", MIN_BALANCE);
    }

}
