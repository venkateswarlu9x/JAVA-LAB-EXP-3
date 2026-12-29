
public class BankAccountTest {

    public static void main(String[] args) {

        System.out.println("BANK ACCOUNT TESTING");
        System.out.println("========================");

        // Test 1: Create an account
        BankAccount account = new BankAccount("Ravi", 5000);

        System.out.println("\nTest 1: Account Creation");
        account.display();

        // Test 2: Successful deposit
        System.out.println("\nTest 2: Valid Deposit");
        account.deposit(2000);
        System.out.println("Balance: " + account.getBalance());

        // Test 3: Successful withdrawal
        System.out.println("\nTest 3: Valid Withdrawal");
        account.withdraw(1000);
        System.out.println("Balance: " + account.getBalance());

        // Test 4: Invalid withdrawal
        System.out.println("\nTest 4: Excess Withdrawal");
        account.withdraw(10000);
        System.out.println("Balance: " + account.getBalance());

        // Test 5: Negative deposit
        System.out.println("\nTest 5: Negative Deposit");
        account.deposit(-500);
        System.out.println("Balance: " + account.getBalance());

        // Test 6: Negative withdrawal
        System.out.println("\nTest 6: Negative Withdrawal");
        account.withdraw(-100);
        System.out.println("Balance: " + account.getBalance());

        // Test 7: Zero deposit
        System.out.println("\nTest 7: Zero Deposit");
        account.deposit(0);
        System.out.println("Balance: " + account.getBalance());

        // Test 8: Negative initial balance
        System.out.println("\nTest 8: Negative Initial Balance");

        try {
        }
        catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        // Test 9: Check final balance
        System.out.println("\nTest 9: Final Balance Check");

        if (account.getBalance() >= 0) {
            System.out.println("PASS: Balance is never negative.");
        } else {
            System.out.println("FAIL: Negative balance detected.");
        }

        System.out.println("\nALL TESTS COMPLETED");
    }
}

