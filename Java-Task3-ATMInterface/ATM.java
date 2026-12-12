
import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Account currentAccount;
    private Scanner scanner;
    private ArrayList<Transaction> transactions;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
        this.transactions = new ArrayList<>();
    }

    // Start ATM
    public void start() {

        System.out.println("================================");
        System.out.println("          WELCOME TO ATM");
        System.out.println("================================");

        if (!login()) {
            System.out.println("Too many incorrect attempts. Access denied.");
            return;
        }

        showMenu();
    }

    // Login with maximum 3 attempts
    private boolean login() {

        for (int i = 1; i <= 3; i++) {

            System.out.print("\nEnter User ID: ");
            String userId = scanner.nextLine();

            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine();

            Account account = bank.findByUserId(userId);

            if (account != null && account.verifyPin(pin)) {
                currentAccount = account;
                System.out.println("\nLogin successful!");
                return true;
            }

            System.out.println("Incorrect User ID or PIN.");
            System.out.println("Attempts remaining: " + (3 - i));
        }

        return false;
    }

    // Main menu
    private void showMenu() {

        int choice;

        do {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Quit");
            System.out.println("6. Check Balance");
            System.out.println("==============================");

            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid choice.");
                choice = 0;
                continue;
            }

            switch (choice) {

                case 1:
                    showTransactionHistory();
                    break;

                case 2:
                    withdrawMoney();
                    break;

                case 3:
                    depositMoney();
                    break;

                case 4:
                    transferMoney();
                    break;

                case 5:
                    System.out.println("Thank you for using our ATM!");
                    break;

                case 6:
                    System.out.println("Available Balance: Rs. "
                            + currentAccount.getBalance());
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);
    }

    // Withdraw money
    private void withdrawMoney() {

        System.out.print("Enter amount to withdraw: ");

        try {
            double amount = Double.parseDouble(scanner.nextLine());

            if (currentAccount.withdraw(amount)) {

                transactions.add(new Transaction(
                        "Withdrawal", amount, "Money withdrawn"));

                System.out.println("Please collect your cash.");
                System.out.println("Remaining Balance: Rs. "
                        + currentAccount.getBalance());

            } else {
                System.out.println("Insufficient Funds or Invalid Amount.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid amount.");
        }
    }

    // Deposit money
    private void depositMoney() {

        System.out.print("Enter amount to deposit: ");

        try {
            double amount = Double.parseDouble(scanner.nextLine());

            if (currentAccount.deposit(amount)) {

                transactions.add(new Transaction(
                        "Deposit", amount, "Money deposited"));

                System.out.println("Money deposited successfully.");
                System.out.println("Updated Balance: Rs. "
                        + currentAccount.getBalance());

            } else {
                System.out.println("Please enter a valid amount.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid amount.");
        }
    }

    // Transfer money
    private void transferMoney() {

        System.out.print("Enter receiver Account ID: ");
        String receiverId = scanner.nextLine();

        Account receiver = bank.findByAccountId(receiverId);

        if (receiver == null || receiver == currentAccount) {
            System.out.println("Invalid receiver account.");
            return;
        }

        System.out.print("Enter amount to transfer: ");

        try {
            double amount = Double.parseDouble(scanner.nextLine());

            if (currentAccount.transfer(receiver, amount)) {

                transactions.add(new Transaction(
                        "Transfer", amount,
                        "Transferred to Account " + receiverId));

                System.out.println("Transfer successful!");
                System.out.println("Remaining Balance: Rs. "
                        + currentAccount.getBalance());

            } else {
                System.out.println("Insufficient Funds or Invalid Amount.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid amount.");
        }
    }

    // Show transaction history
    private void showTransactionHistory() {

        System.out.println("\n======= TRANSACTION HISTORY =======");

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (Transaction transaction : transactions) {
                System.out.println(transaction);
            }
        }

        System.out.println("===================================");
    }
}
