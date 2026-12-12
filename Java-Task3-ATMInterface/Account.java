
public class Account {

    private String accountId;
    private String userId;
    private String pin;
    private double balance;

    // Constructor
    public Account(String accountId, String userId, String pin, double balance) {
        this.accountId = accountId;
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
    }

    // Get account ID
    public String getAccountId() {
        return accountId;
    }

    // Get user ID
    public String getUserId() {
        return userId;
    }

    // Verify PIN
    public boolean verifyPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    // Get account balance
    public double getBalance() {
        return balance;
    }

    // Withdraw money
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            return true;
        }
        return false;
    }

    // Deposit money
    public boolean deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            return true;
        }
        return false;
    }

    // Transfer money
    public boolean transfer(Account receiver, double amount) {
        if (amount > 0 && amount <= balance) {
            this.balance = this.balance - amount;
            receiver.balance = receiver.balance + amount;
            return true;
        }
        return false;
    }
}
