import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Bank Account System =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Check Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Account Number: ");
                        int acc1 = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Holder Name: ");
                        String name1 = sc.nextLine();
                        System.out.print("Initial Balance: ");
                        double bal1 = sc.nextDouble();
                        bank.addAccount(new SavingsAccount(acc1, name1, bal1));
                        break;
                    case 2:
                        System.out.print("Account Number: ");
                        int acc2 = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Holder Name: ");
                        String name2 = sc.nextLine();
                        System.out.print("Initial Balance: ");
                        double bal2 = sc.nextDouble();
                        bank.addAccount(new CurrentAccount(acc2, name2, bal2));
                        break;
                    case 3:
                        System.out.print("Account Number: ");
                        Account depAcc = bank.findAccount(sc.nextInt());
                        if (depAcc == null) { System.out.println("Account not found"); break; }
                        System.out.print("Amount: ");
                        depAcc.deposit(sc.nextDouble());
                        System.out.println("Deposit successful. Balance: " + depAcc.getBalance());
                        break;
                    case 4:
                        System.out.print("Account Number: ");
                        Account witAcc = bank.findAccount(sc.nextInt());
                        if (witAcc == null) { System.out.println("Account not found"); break; }
                        System.out.print("Amount: ");
                        witAcc.withdraw(sc.nextDouble());
                        System.out.println("Withdraw successful. Balance: " + witAcc.getBalance());
                        break;
                    case 5:
                        System.out.print("Account Number: ");
                        Account balAcc = bank.findAccount(sc.nextInt());
                        if (balAcc == null) { System.out.println("Account not found"); break; }
                        balAcc.displayDetails();
                        break;
                    case 6:
                        System.out.print("Account Number: ");
                        Account hisAcc = bank.findAccount(sc.nextInt());
                        if (hisAcc == null) { System.out.println("Account not found"); break; }
                        hisAcc.displayTransactionHistory();
                        break;
                    case 7:
                        System.out.println("Thank you!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (InsufficientFundsException | IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
