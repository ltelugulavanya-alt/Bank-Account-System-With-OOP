public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(int accountNumber, String holderName, double initialBalance) {
        super(accountNumber, holderName, initialBalance);
        this.overdraftLimit = 5000;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        if (getBalance() - amount < -overdraftLimit) {
            throw new InsufficientFundsException("Overdraft limit exceeded");
        }
        setBalance(getBalance() - amount);
        addTransaction("WITHDRAW", amount);
    }
}
