import java.io.*;
import java.util.*;

class BankAccount implements Serializable {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private List<String> transactions;

    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        this.transactions = new ArrayList<>();
        transactions.add("Account created with opening balance: ₹" + balance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: ₹" + amount + " | Balance: ₹" + balance);
            System.out.printf("Deposit successful! New Balance: ₹%.2f%n", balance);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            transactions.add("Withdrew: ₹" + amount + " | Balance: ₹" + balance);
            System.out.printf("Withdrawal successful! New Balance: ₹%.2f%n", balance);
        }
    }

    public void checkBalance() {
        System.out.printf("Current Balance: ₹%.2f%n", balance);
    }

    public void displayAccountInfo() {
        System.out.println("=== Account Details ===");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.printf("Balance: ₹%.2f%n", balance);
    }

    public void showTransactions() {
        System.out.println("=== Transaction History ===");
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (String t : transactions) {
                System.out.println(t);
            }
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }
}

public class BankSystemCLI {
    private static Map<String, BankAccount> accounts = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);
    private static final String FILE_NAME = "accounts.dat";

    public static void main(String[] args) {
        // Load accounts from file at startup
        loadAccounts();

        int mainChoice;
        do {
            System.out.println("\n=== BANK SYSTEM ===");
            System.out.println("1. Create Account");
            System.out.println("2. Login to Account");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            mainChoice = safeIntInput();

            switch (mainChoice) {
                case 1 -> createAccount();
                case 2 -> loginAccount();
                case 3 -> {
                    saveAccounts(); // save before exiting
                    System.out.println("Thank you for using the Bank System!");
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        } while (mainChoice != 3);

        sc.close();
    }

    private static void createAccount() {
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();
        if (accounts.containsKey(accNo)) {
            System.out.println("Account number already exists!");
            return;
        }

        System.out.print("Enter account holder name: ");
        String accHolder = sc.nextLine();

        BankAccount account = new BankAccount(accNo, accHolder, 1000.0);
        accounts.put(accNo, account);
        saveAccounts();
        System.out.println("Bank Account Created Successfully with ₹1000 opening balance!");
    }

    private static void loginAccount() {
        System.out.print("Enter account number: ");
        String accNo = sc.nextLine();

        BankAccount account = accounts.get(accNo);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        showMenu(account);
    }

    private static void showMenu(BankAccount account) {
        int choice;
        do {
            System.out.println("\n=== ACCOUNT MENU ===");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Account Info");
            System.out.println("5. Transaction History");
            System.out.println("6. Logout");
            System.out.print("Enter your choice: ");

            choice = safeIntInput();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter deposit amount: ");
                    account.deposit(safeDoubleInput());
                    saveAccounts();
                }
                case 2 -> {
                    System.out.print("Enter withdrawal amount: ");
                    account.withdraw(safeDoubleInput());
                    saveAccounts();
                }
                case 3 -> account.checkBalance();
                case 4 -> account.displayAccountInfo();
                case 5 -> account.showTransactions();
                case 6 -> System.out.println("Logging out...");
                default -> System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 6);
    }

    private static int safeIntInput() {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number.");
            sc.nextLine();
        }
        int val = sc.nextInt();
        sc.nextLine(); // clear buffer
        return val;
    }

    private static double safeDoubleInput() {
        while (!sc.hasNextDouble()) {
            System.out.println("Invalid input! Please enter a valid amount.");
            sc.nextLine();
        }
        double val = sc.nextDouble();
        sc.nextLine(); // clear buffer
        return val;
    }

    // Save accounts to file
    private static void saveAccounts() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    // Load accounts from file
    @SuppressWarnings("unchecked")
    private static void loadAccounts() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            accounts = (HashMap<String, BankAccount>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading accounts: " + e.getMessage());
        }
    }
}
