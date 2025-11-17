// Author: Mady Pashibin
// Date: 03/15/24
// Purpose: Create an Bank Account super class

public class BankAccount {

    // Attributes
    protected double balance;

    // Overloaded Constructor
    public BankAccount(double balance) {
        this.balance = balance;
    }

    // Methods

    // Create a method to get the current balance for each account
    public double getBalance() {
        return balance;
    }

    // Create a method to pass the withdrawal amount to each subclass

    public void withdraw(double amount) {
        if (balance - amount >= 0) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds.");
        }
    }

    // Override Method

    @Override
    public String toString() {
        // Return the string value of employee information so that it can be
        return "Account Balance: $" + String.format("%.2f", balance);
    }

}
