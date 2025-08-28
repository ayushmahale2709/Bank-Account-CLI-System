import java.util.Scanner;

class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // Constructor
    public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    // Deposit money
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposit successful! New Balance: ₹" + balance);
        } else {
            System.out.println("⚠ Invalid deposit amount!");
        }
    }

    // Withdraw money
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("⚠ Invalid withdrawal amount!");
        } else if (amount > balance) {
            System.out.println("⚠ Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("✅ Withdrawal successful! New Balance: ₹" + balance);
        }
    }

    // Check balance
    public void checkBalance() {
        System.out.println("💰 Current Balance: ₹" + balance);
    }

    // Get account details
    public void displayAccountInfo() {
        System.out.println("=== Account Details ===");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: ₹" + balance);
    }
}

public class BankSystemCLI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // For simplicity: Creating one account at the start
        System.out.println("Enter account number: ");
        String accNo = sc.nextLine();
        System.out.println("Enter account holder name: ");
        String accHolder = sc.nextLine();

        BankAccount account = new BankAccount(accNo, accHolder, 1000.0); // initial balance ₹1000
        System.out.println("✅ Bank Account Created Successfully with ₹1000 opening balance!");

        int choice;
        do {
            System.out.println("\n=== BANK MENU ===");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Account Info");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmt = sc.nextDouble();
                    account.deposit(depositAmt);
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmt = sc.nextDouble();
                    account.withdraw(withdrawAmt);
                    break;

                case 3:
                    account.checkBalance();
                    break;

                case 4:
                    account.displayAccountInfo();
                    break;

                case 5:
                    System.out.println("👋 Thank you for using the Bank System!");
                    break;

                default:
                    System.out.println("⚠ Invalid choice! Please try again.");
            }
        } while (choice != 5);

        sc.close();
    }
}
