
public class BankAccount {

    // Private fields
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountHolder, double balance) {

        if (accountHolder == null || accountHolder.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name is required");
        }

        if (!Double.isFinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative or invalid");
        }

        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Accessor (Getter)
    public String getAccountHolder() {
        return accountHolder;
    }

    // Accessor (Getter)
    public double getBalance() {
        return balance;
    }

    // Mutator for deposit
    public void deposit(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        balance += amount;
        System.out.println("Deposit successful: Rs. " + amount);
    }

    // Mutator for withdrawal
    public void withdraw(double amount) {

        if (!Double.isFinite(amount) || amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        }
        else if (amount > balance) {
            System.out.println("Insufficient balance!");
        }
        else {
            balance -= amount;
            System.out.println("Withdrawal successful: Rs. " + amount);
        }
    }

    // Display account details
    public void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: Rs. " + balance);
    }
}
