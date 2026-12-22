import java.util.HashMap;

public class Bank {

    private HashMap<String, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();

        // Demo accounts
        accounts.put("1001", new Account("1001", "1234", 10000));
        accounts.put("1002", new Account("1002", "5678", 5000));
    }

    public Account getAccount(String accountId) {
        return accounts.get(accountId);
    }

    public boolean transfer(Account sender,
                            String receiverId, double amount) {

        Account receiver = accounts.get(receiverId);

        if (receiver == null) {
            System.out.println("Recipient account not found.");
            return false;
        }

        if (sender.getAccountId().equals(receiverId)) {
            System.out.println("Cannot transfer to your own account.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Enter a valid amount.");
            return false;
        }

        if (sender.getBalance() < amount) {
            System.out.println("Insufficient Funds!");
            return false;
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        sender.addTransaction(
                "Transferred Rs. " + amount + " to " + receiverId);

        receiver.addTransaction(
                "Received Rs. " + amount + " from "
                + sender.getAccountId());

        System.out.println("Transfer successful!");
        return true;
    }
}