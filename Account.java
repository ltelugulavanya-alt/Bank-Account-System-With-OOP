import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private int accountNumber;
    private String holderName;
    private double balance;
    private List<Transaction> transactionHistory;

    public Account(int accountNumber, String holderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        if (initialBalance > 0) {
            addTransaction("OPENING", initialBalance);
        }
    }

    public int getAccountNumber() { return accountNumber; }
    public String getHolderName() { return holderName; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactionHistory() { return transactionHistory; }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    protected void addTransaction(String type, double amount) {
        transactionHistory.add(new Transaction(type, amount, balance));
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
        addTransaction("DEPOSIT", amount);
    }

    public abstract void withdraw(double amount) throws InsufficientFundsException;

    public void printStatement() {
        System.out.println("\n--- Statement for Account: " + accountNumber + " (" + holderName + ") ---");
        System.out.println("Current Balance: " + balance);
        for (Transaction t : transactionHistory) {
            System.out.println(t);
        }
    }
}
