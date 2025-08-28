
# 🏦 Bank System CLI (Java)

A simple **Command-Line Banking System** built in Java.
It allows users to **create accounts, deposit money, withdraw funds, check balances, and view transaction history**.
All data is stored in a file (`accounts.dat`), so even after restarting the program, accounts remain available.

---

## ✨ Features

* **Create Account**

  * Default opening balance of ₹1000.
  * Prevents duplicate account numbers.

* **Login to Account**

  * Access account operations after entering your account number.

* **Account Operations**

  * Deposit Money (updates balance & logs transaction).
  * Withdraw Money (with balance checks & validations).
  * Check Balance.
  * View Account Info.
  * Transaction History.

* **Persistent Storage**

  * Accounts are stored in `accounts.dat` using Java Serialization.
  * Data is automatically loaded on program start and saved on exit.

---

## ⚙️ How It Works

1. On program start → Accounts are loaded from `accounts.dat`.
2. Main Menu → Create a new account or login to an existing one.
3. Account Menu → Deposit, Withdraw, Check Balance, View Info, Transactions, Logout.
4. On exit → All accounts are saved back to `accounts.dat`.

---

## 🛠️ Technologies Used

* **Java** (Collections, OOP, Serialization)
* **CLI (Console Input/Output)**
* **File Handling** for persistent data

---

## ▶️ How to Run

1. Save the file as `BankSystemCLI.java`.
2. Compile the program:

   ```bash
   javac BankSystemCLI.java
   ```
3. Run the program:

   ```bash
   java BankSystemCLI
   ```

---

## 📂 Files

* `BankSystemCLI.java` → Main code.
* `accounts.dat` → Stores all bank accounts and transactions.

---
## 🎥 Demo


👉 [Watch the Demo](https://drive.google.com/file/d/1toOuy_jmrpT2eJDI3EA6y1dWBmyxNMMy/view?usp=sharing)

---
## 📌 Example Run & Outcomes

### 1. Creating a new account

```
=== BANK SYSTEM ===
1. Create Account
2. Login to Account
3. Exit
Enter your choice: 1
Enter account number: 1001
Enter account holder name: Ayush
Bank Account Created Successfully with ₹1000 opening balance!
```

### 2. Depositing money

```
=== ACCOUNT MENU ===
1. Deposit Money
2. Withdraw Money
3. Check Balance
4. Account Info
5. Transaction History
6. Logout
Enter your choice: 1
Enter deposit amount: 2000
Deposit successful! New Balance: ₹3000.00
```

### 3. Withdrawing money

```
Enter your choice: 2
Enter withdrawal amount: 500
Withdrawal successful! New Balance: ₹2500.00
```

### 4. Checking balance

```
Enter your choice: 3
Current Balance: ₹2500.00
```

### 5. Viewing account info

```
Enter your choice: 4
=== Account Details ===
Account Holder: Ayush
Account Number: 1001
Balance: ₹2500.00
```

### 6. Viewing transaction history

```
Enter your choice: 5
=== Transaction History ===
Account created with opening balance: ₹1000.0
Deposited: ₹2000.0 | Balance: ₹3000.0
Withdrew: ₹500.0 | Balance: ₹2500.0
```

---

## 🔮 Future Improvements

* Add **PIN/Password authentication**.
* Allow **custom opening balance**.
* Add **interest, loans, or recurring deposits**.
* Create a **GUI version** with JavaFX/Swing.

---
