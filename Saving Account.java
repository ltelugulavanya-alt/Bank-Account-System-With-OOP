public class SavingsAccount extends Account {
    private double minimumBalance;
    private double interestRate;

    public SavingsAccount(int accountNumber, String holderName, double initialBalance) {
        super(accountNumber, holderName, initialBalance);
        this.minimumBalance = 1000;
        this.interestRate = 4.0;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }
        if (getBalance() - amount < minimumBalance) {
            throw new InsufficientFundsException("Cannot go below minimum balance of " + minimumBalance);
        }
        setBalance(getBalance() - amount);
        addTransaction("WITHDRAW", amount);
    }

    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        deposit(interest);
        System.out.println("Interest added: " + interest);
    }
}
