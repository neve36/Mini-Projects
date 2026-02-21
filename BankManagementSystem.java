import java.util.Scanner;

class BankAccount
{
    int accountNumber;
    String accountHolder;
    double balance;

    Scanner sc = new Scanner(System.in);

    void createAccount()
    {
        System.out.print("Enter Account Number: ");
        accountNumber = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        accountHolder = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        balance = sc.nextDouble();
        System.out.println("Account created successfully!");
    }

    void deposit()
    {
        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();
        balance += amount;
        System.out.println("Deposit successful.");
        System.out.println("Updated Balance: " + balance);
    }

    void withdraw()
    {
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();

        if(amount <= balance)
        {
            balance -= amount;
            System.out.println("Withdrawal successful.");
            System.out.println("Updated Balance: " + balance);
        }
        else
        {
            System.out.println("Insufficient balance!");
        }
    }

    void checkBalance()
    {
        System.out.println("Current Balance: " + balance);
    }

    void displayDetails()
    {
        System.out.println("----- ACCOUNT DETAILS -----");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Balance        : " + balance);
        System.out.println("---------------------------");
    }
}

public class BankManagementSystem
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount();
        int choice;

        do
        {
            System.out.println("\n--- BANK ACCOUNT MANAGEMENT SYSTEM ---");
            System.out.println("1.Create Account");
            System.out.println("2.Deposit");
            System.out.println("3.Withdraw");
            System.out.println("4.Check Balance");
            System.out.println("5.Display Account Details");
            System.out.println("6.Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    account.createAccount();
                    break;
                case 2:
                    account.deposit();
                    break;
                case 3:
                    account.withdraw();
                    break;
                case 4:
                    account.checkBalance();
                    break;
                case 5:
                    account.displayDetails();
                    break;
                case 6:
                    System.out.println("Thank you for using Bank Account Management System");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while(choice != 6);
    }
}
