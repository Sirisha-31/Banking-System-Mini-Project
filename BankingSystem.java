import java.util.ArrayList;
import java.util.Scanner;

class BankAccount {
    private final int accountNumber;
    private final String accountHolderName;
    private double balance;

    public BankAccount(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited Successfully!");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Amount Withdrawn Successfully!");
        } else {
            System.out.println("Insufficient Balance!");
        }
    }
}

public class BankingSystem {
    public static void main(String[] args){ 
    try (Scanner sc = new Scanner(System.in)){
        ArrayList<BankAccount> accounts = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    BankAccount newAccount = new BankAccount(accNo, name, balance);
                    accounts.add(newAccount);
                    System.out.println("Account Created Successfully!");
                }

                case 2 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    for (BankAccount acc : accounts) {
                        if (acc.getAccountNumber() == accNo) {
                            System.out.print("Enter Deposit Amount: ");
                            double amount = sc.nextDouble();
                            acc.deposit(amount);
                        }
                    }
                }

                case 3 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    for (BankAccount acc : accounts) {
                        if (acc.getAccountNumber() == accNo) {
                            System.out.print("Enter Withdraw Amount: ");
                            double amount = sc.nextDouble();
                            acc.withdraw(amount);
                        }
                    }
                }

                case 4 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();
                    for (BankAccount acc : accounts) {
                        if (acc.getAccountNumber() == accNo) {
                            System.out.println("Account Holder: " + acc.getAccountHolderName());
                            System.out.println("Balance: " + acc.getBalance());
                        }
                    }
                }

                case 5 -> System.out.println("Thank You for Using Banking System!");

                default -> System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
}