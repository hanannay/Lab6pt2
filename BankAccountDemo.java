import java.util.Scanner;

public class BankAccountDemo
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);

        int choice;

        System.out.print("Press 1 to use whole dollars or 2 to use currency: ");
        choice = keyboard.nextInt();

        while (choice != 1 && choice != 2)
        {
            System.out.print("Press 1 to use whole dollars or 2 to use currency: ");
            choice = keyboard.nextInt();
        }

        if (choice == 1)
        {
            useWholeDollarMode();
        }
        else
        {
            useCurrencyMode();
        }
    }

    // Whole dollar mode
    public static void useWholeDollarMode()
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("What is your starting balance: $");
        int balance = keyboard.nextInt();

        System.out.print("What is your interest rate? (ie enter 3.5 for 3.5%): ");
        double intRate = keyboard.nextDouble();

        System.out.print("How many months do you want to calculate? ");
        int months = keyboard.nextInt();

        System.out.println("===============================");

        BankAccount account = new BankAccount(balance, intRate);

        for (int i = 1; i <= months; i++)
        {
            System.out.print("Enter Month " + i + " deposits $");
            account.makeDeposit(keyboard.nextInt());

            System.out.print("Enter Month " + i + " withdraws $");
            account.makeWithdraw(keyboard.nextInt());

            account.calcInterest();
        }

        System.out.printf("\nEnding balance: $%,.2f", account.getBalance());
        System.out.printf("\nTotal deposits: $%,.2f", account.getDeposit());
        System.out.printf("\nTotal withdraw: $%,.2f", account.getWithdraw());
        System.out.printf("\nTotal interest: $%,.2f", account.getInterest());
    }

    // Currency mode
    public static void useCurrencyMode()
    {
        Scanner keyboard = new Scanner(System.in);

        System.out.print("What is your starting balance: $");
        double balance = keyboard.nextDouble();

        System.out.print("What is your interest rate? (ie enter 3.5 for 3.5%): ");
        double intRate = keyboard.nextDouble();

        System.out.print("How many months do you want to calculate? ");
        int months = keyboard.nextInt();

        System.out.println("===============================");

        BankAccount account = new BankAccount(balance, intRate);

        for (int i = 1; i <= months; i++)
        {
            System.out.print("Enter Month " + i + " deposits $");
            account.makeDeposit(keyboard.nextDouble());

            System.out.print("Enter Month " + i + " withdraws $");
            account.makeWithdraw(keyboard.nextDouble());

            account.calcInterest();
        }

        System.out.printf("\nEnding balance: $%,.2f", account.getBalance());
        System.out.printf("\nTotal deposits: $%,.2f", account.getDeposit());
        System.out.printf("\nTotal withdraw: $%,.2f", account.getWithdraw());
        System.out.printf("\nTotal interest: $%,.2f", account.getInterest());
    }
}