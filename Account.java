import java.util.ArrayList;

public class Account {

    private String accountId;
    private String pin;
    private double balance;
    private ArrayList<Transaction> history;

    public Account(String accountId, String pin, double balance) {
        this.accountId = accountId;
        this.pin = pin;
        this.balance = balance;
        this.history = new ArrayList<>();
    }

    public String getAccountId() {
        return accountId;
    }

    public boolean checkPin(String enteredPin) {
        return pin.equals(enteredPin);
    }

    public double getBalance() {
        return balance;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }

        balance -= amount;
        return true;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }

        balance += amount;
        return true;
    }

    public void addTransaction(String details) {
        history.add(new Transaction(details));
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions available.");
            return;
        }

        for (Transaction t : history) {
            System.out.println(t.getDetails());
        }
    }
}