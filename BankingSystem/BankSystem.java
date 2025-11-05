import java.util.*;

public class BankSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account account = null;

        System.out.println("=== Welcome to Bank Account Management System ===");
        System.out.println("1. Create Savings Account");
        System.out.println("2. Create Current Account");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Account Number: ");
        String accNo = sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Initial Balance: ₹");
        double bal = sc.nextDouble();

        switch (choice) {
            case 1:
                System.out.print("Enter Interest Rate (%): ");
                double rate = sc.nextDouble();
                account = new SavingsAccount(accNo, name, bal, rate);
                break;

            case 2:
                System.out.print("Enter Overdraft Limit: ₹");
                double limit = sc.nextDouble();
                account = new CurrentAccount(accNo, name, bal, limit);
                break;

            default:
                System.out.println("Invalid choice!");
                System.exit(0);
        }

        int option;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Display Account Details");
            if (account instanceof SavingsAccount)
                System.out.println("4. Add Interest");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    System.out.print("Enter deposit amount: ₹");
                    account.deposit(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Enter withdraw amount: ₹");
                    account.withdraw(sc.nextDouble());
                    break;
                case 3:
                    account.displayDetails();
                    break;
                case 4:
                    if (account instanceof SavingsAccount)
                        ((SavingsAccount) account).addInterest();
                    else
                        System.out.println("Interest option not available for current account.");
                    break;
                case 0:
                    System.out.println("Thank you for using our Bank System!");
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        } while (option != 0);

        sc.close();
    }
}
