public class BankAccount
{
    private double balance;
    private double deposit;
    private double withdraw;
    private double interest;
    private double monthlyIntRate;

    // No-arg constructor
    public BankAccount()
    {
        balance = 0.0;
        deposit = 0.0;
        withdraw = 0.0;
        interest = 0.0;
        monthlyIntRate = 0.044 / 12.0;
    }

    // int constructor
    public BankAccount(int inBalance, double intRate)
    {
        balance = inBalance;
        deposit = 0.0;
        withdraw = 0.0;
        interest = 0.0;
        monthlyIntRate = (intRate / 100.0) / 12.0;
    }

    // double constructor
    public BankAccount(double inBalance, double intRate)
    {
        balance = inBalance;
        deposit = 0.0;
        withdraw = 0.0;
        interest = 0.0;
        monthlyIntRate = (intRate / 100.0) / 12.0;
    }

    // deposit methods (overloaded)
    public void makeDeposit(double add)
    {
        balance += add;
        deposit += add;
    }

    public void makeDeposit(int add)
    {
        balance += add;
        deposit += add;
    }

    // withdraw methods (overloaded)
    public void makeWithdraw(double sub)
    {
        balance -= sub;
        withdraw += sub;
    }

    public void makeWithdraw(int sub)
    {
        balance -= sub;
        withdraw += sub;
    }

    // interest calculation
    public void calcInterest()
    {
        if (balance > 0)
        {
            double monthly = balance * monthlyIntRate;
            balance += monthly;
            interest += monthly;
        }
    }

    // getters
    public double getBalance()
    {
        return balance;
    }

    public double getDeposit()
    {
        return deposit;
    }

    public double getWithdraw()
    {
        return withdraw;
    }

    public double getInterest()
    {
        return interest;
    }
}