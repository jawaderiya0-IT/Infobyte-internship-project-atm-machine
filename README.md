<div align="center">

# 🏧 Java ATM Machine

**A console-based ATM simulation built with Core Java — no frameworks, no libraries.**

![Java](https://img.shields.io/badge/Java-8%2B-orange?style=flat-square&logo=java)
![Core Java](https://img.shields.io/badge/Core%20Java-Only-blue?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-green?style=flat-square)
![Status](https://img.shields.io/badge/Status-Complete-brightgreen?style=flat-square)

</div>

---

## 📌 About the Project

This project simulates a real-world **ATM Machine** using only Core Java concepts. It is designed as a beginner-to-intermediate level project to practice Object-Oriented Programming, data structures, and console I/O — without any external dependencies.

---

## ✨ Features

| Feature | Description |
|---|---|
| 🔐 Secure Login | Account number + PIN authentication |
| 🔁 PIN Retry Lock | Blocks card after 3 wrong PIN attempts |
| 💰 Check Balance | View current account balance |
| ⬆️ Deposit | Add money to the account |
| ⬇️ Withdraw | Withdraw with insufficient-balance protection |
| 📋 Mini Statement | Session-wise transaction history with timestamps |
| 🔄 Multi-Session | Switch between accounts without restarting |

---

## 📁 Project Structure

```
ATMMachine/
├── src/
│   └── atm/
│       ├── Main.java            →  Entry point
│       ├── Bank.java            →  Manages all accounts (HashMap)
│       ├── Account.java         →  Account data, PIN validation, balance ops
│       ├── ATM.java             →  Session handling, menu, user interaction
│       └── Transaction.java     →  Records transactions with timestamps
└── README.md
```

---

## 🚀 Getting Started

### Prerequisites

- Java JDK 8 or higher installed
- Any terminal / command prompt

### Clone the Repository

```bash
git clone https://github.com/your-username/ATMMachine.git
cd ATMMachine
```

### Compile

```bash
javac -d out src/atm/*.java
```

### Run

```bash
java -cp out atm.Main
```

---

## 💻 IDE Setup

<details>
<summary><strong>IntelliJ IDEA</strong></summary>

1. Open IntelliJ → `File` → `Open` → Select the `ATMMachine` folder
2. Right-click `src` → `Mark Directory as` → `Sources Root`
3. Open `Main.java` → Click the ▶️ Run button

</details>

<details>
<summary><strong>Eclipse</strong></summary>

1. `File` → `New` → `Java Project` → Name it `ATMMachine`
2. Copy the `src/atm/` files into the project's `src` folder
3. Right-click `Main.java` → `Run As` → `Java Application`

</details>

<details>
<summary><strong>VS Code</strong></summary>

1. Install the **Extension Pack for Java**
2. Open the `ATMMachine` folder in VS Code
3. Open `Main.java` → Click **Run** above the `main` method

</details>

---

## 🧾 Demo Accounts

> These accounts are pre-loaded in `Bank.java` for testing.

| Account No | PIN  | Holder Name  | Balance      |
|:----------:|:----:|:------------:|:------------:|
| `1234`     | `2004` | Riya jawade | Rs 25000    |
| `5678`     | `1991` | Rajesh jawade| Rs 100000  |
| `9999`     | `1994` | Manjusha jawade | Rs 50000|

---

## 🖥️ Sample Output

```
  ╔══════════════════════════════════════╗
  ║        JAVA ATM MACHINE v1.0         ║
  ║     Insert Card to Get Started       ║
  ╚══════════════════════════════════════╝

  Demo Accounts:
  Acc: 1234 PIN: 2004  (Riya jawade)
  Acc: 5678  PIN: 1991  (Rajesh jawade)
  Acc: 9999  PIN: 1994  (Manjusha jawade)

  Enter Account Number: 1234
  Enter PIN: 2004
  ✓ Welcome, Riya jawade!

  ┌──────────────────────────┐
  │        ATM MENU          │
  ├──────────────────────────┤
  │  1. Check Balance        │
  │  2. Deposit              │
  │  3. Withdraw             │
  │  4. Mini Statement       │
  │  5. Exit / Eject Card    │
  └──────────────────────────┘

  Choose option: 3
  Enter withdrawal amount: Rs 5000
  ✓ Please collect Rs 5000.00.

  Choose option: 4
  ── Mini Statement ──────────────────────────────────
  Account: 1234  |  Holder:  Riya jawade
  ────────────────────────────────────────────────────
  [05-05-2026 10:23:11]  WITHDRAW    Amount: Rs 5000.00  |  Balance: Rs 45000.00
  ────────────────────────────────────────────────────
```

---

## 🧠 Core Java Concepts Used

```
✔ Classes & Objects         →  Account, Bank, ATM, Transaction
✔ Encapsulation             →  Private fields with public methods
✔ HashMap                   →  Bank stores accounts by account number
✔ ArrayList                 →  Transaction history per session
✔ Scanner                   →  Console input from user
✔ Switch-Case               →  Menu navigation
✔ Loops                     →  PIN retry, menu loop
✔ Exception Handling        →  Invalid amount input (try-catch)
✔ LocalDateTime             →  Timestamps on each transaction
✔ String.format             →  Clean, formatted console output
```

---

## 🗺️ Flow Diagram

```
START
  │
  ▼
Enter Account Number
  │
  ▼
Account Found? ──No──▶ Show Error ──▶ END
  │ Yes
  ▼
Enter PIN (max 3 attempts)
  │
  ├── Wrong × 3 ──▶ Card Blocked ──▶ END
  │
  └── Correct ──▶ Show ATM Menu
                        │
          ┌─────────────┼─────────────┐
          ▼             ▼             ▼
     Check Balance   Deposit      Withdraw
          │             │             │
          └─────────────┼─────────────┘
                        ▼
                  Mini Statement
                        │
                        ▼
                   Exit / Eject Card
```



<div align="center">
  <sub>Built as a learning project · Core Java · No external dependencies</sub>
</div>
<img width="1868" height="1022" alt="Screenshot 2026-05-12 124538" src="https://github.com/user-attachments/assets/e7b4d46b-c31f-46c6-b81b-1bb9bfba1577" />
<img width="1722" height="1021" alt="Screenshot 2026-05-12 124559" src="https://github.com/user-attachments/assets/b86c292b-bbd8-4a5b-ba99-d4509d6ce36d" />
<img width="1716" height="1028" alt="Screenshot 2026-05-12 124613" src="https://github.com/user-attachments/assets/96cd4528-62b9-4ab4-852d-62f9de2fc114" />
<img width="1918" height="1007" alt="Screenshot 2026-05-12 122839" src="https://github.com/user-attachments/assets/71dfb09a-8b98-4c43-a811-097d3c4d0009" />
<img width="1672" height="997" alt="Screenshot 2026-05-12 124638" src="https://github.com/user-attachments/assets/3dc9b446-9890-42d4-bad5-2f213b86c4a7" />
<img width="1738" height="1028" alt="Screenshot 2026-05-12 124651" src="https://github.com/user-attachments/assets/a440a4cd-941d-4680-8ae9-adeb479e9ef8" />




