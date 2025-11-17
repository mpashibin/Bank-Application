// Author: Mady Pashibin
// Date: 03/15/24
// Purpose: Create a program that uses the information from the other
// classes to calculate balance information

// Driver Program

public class BankAccountDemo {

    public static void main(String[] args) {

        // Declare Objects for each account

        BankAccount savingsAccount = new SavingsAccount(250.00);
        BankAccount freeCheckingAccount = new FreeCheckingAccount(500.00);
        BankAccount businessCheckingAccount = new BusinessCheckingAccount(2000.00);

        // Declare an array of type Bank accounts with the accounts we declared

        BankAccount[] accounts = {savingsAccount, freeCheckingAccount, businessCheckingAccount};

        // Fill the array with amounts for each object

        double[] withdrawalAmounts = {200.00, 360.00, 2.00};

        // Create sample withdrawals to test the program and print out balances
        // before and after withdrawal
        for (double withdrawalAmount : withdrawalAmounts) {
            System.out.println("\nWithdrawing [$" + String.format("%.2f", withdrawalAmount) + "] from accounts.\n");

            for (BankAccount account : accounts) {
                System.out.println(account);
                account.withdraw(withdrawalAmount);
                System.out.println(account);
                System.out.println();
            }

        }
    }
}
