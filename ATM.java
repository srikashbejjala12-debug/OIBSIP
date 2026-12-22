import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner sc;

    public ATM(Bank bank, Scanner sc) {
        this.bank = bank;
        this.sc = sc;
    }

    public void start() {

        System.out.println("===== WELCOME TO ATM =====");

        Account account = null;

        for (int i = 1; i <= 3; i++) {

            System.out.print("Enter User ID: ");
            String userId = sc.nextLine();

            System.out.print("Enter PIN: ");
            String pin = sc.nextLine();

            Account found = bank.getAccount(userId);

            if (found != null && found.checkPin(pin)) {
                account = found;
                System.out.println("Login Successful!");
                break;
            }

            System.out.println("Invalid User ID or PIN.");
            System.out.println("Attempts remaining: " + (3 - i));
        }

        if (account == null) {
            System.out.println("Access Denied! Too many attempts.");
            return;
        }

        showMenu(account);
    }

    private void showMenu(Account account) {

        boolean running = true;

        while (running) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Quit");

            System.out.print("Choose an option: ");

            String choice = sc.nextLine();

            switch (choice) {

                case "1":
                    System.out.println("\nTransaction History:");
                    account.showHistory();
                    break;

                case "2":
                    withdrawMoney(account);
                    break;

                case "3":
                    depositMoney(account);
                    break;

                case "4":
                    transferMoney(account);
                    break;

                case "5":
                    System.out.println("Current Balance: Rs. "
                            + account.getBalance());
                    break;

                case "6":
                    System.out.println("Thank you for using our ATM!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private void withdrawMoney(Account account) {

        System.out.print("Enter withdrawal amount: ");

        double amount = readAmount();

        if (amount <= 0) {
            System.out.println("Enter a valid amount.");
        } else if (account.withdraw(amount)) {

            account.addTransaction("Withdrawn Rs. " + amount);

            System.out.println("Withdrawal successful!");
            System.out.println("Remaining Balance: Rs. "
                    + account.getBalance());

        } else {
            System.out.println("Insufficient Funds!");
        }
    }

    private void depositMoney(Account account) {

        System.out.print("Enter deposit amount: ");

        double amount = readAmount();

        if (account.deposit(amount)) {

            account.addTransaction("Deposited Rs. " + amount);

            System.out.println("Deposit successful!");
            System.out.println("Current Balance: Rs. "
                    + account.getBalance());

        } else {
            System.out.println("Enter a valid amount.");
        }
    }

    private void transferMoney(Account account) {

        System.out.print("Enter recipient account ID: ");
        String receiverId = sc.nextLine();

        System.out.print("Enter transfer amount: ");
        double amount = readAmount();

        bank.transfer(account, receiverId, amount);
    }

    private double readAmount() {

        try {
            return Double.parseDouble(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.");
            return -1;
        }
    }
}