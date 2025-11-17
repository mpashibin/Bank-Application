// Author: Mady Pashibin
// Date: 03/15/24
// Purpose: Create a Business Checking Account subclass that inherits from the Bank Account superclass

import java.text.DecimalFormat;
public class BusinessCheckingAccount extends BankAccount{

    // Assign MIN_BALANCE as a constant variable
    private static final double MIN_BALANCE = 1000.00;

    // Overloaded Constructor

    public BusinessCheckingAccount(double balance) {
        super(balance);
    }

    // Override Methods

    //
    @Override
    public void withdraw(double amount) {
        if (balance - amount >= MIN_BALANCE) {
            super.withdraw(amount);
        } else {
            System.out.println("Withdrawal amount exceeds minimum balance.");
        }
    }

    //

    @Override
    public String toString() {

        return "Business Checking " + super.toString() + "\nMinimum Balance: $" + String.format("%.2f", MIN_BALANCE);
    }

}
