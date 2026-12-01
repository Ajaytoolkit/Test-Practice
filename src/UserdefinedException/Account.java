package UserdefinedException;

public class Account {

    private double balance;

    //constructor
    public Account(double initialBalance) {
        if (initialBalance < 0) {
            System.out.println("Initial balance can not be negative. Setting balance to zero.");
            this.balance = 0;
        } else {
            this.balance = initialBalance;
        }
    }

public double getBalance()
{
    return balance;
}

public void deposit(double amount)
{
    if(amount>0)
    {
        balance +=amount;
        System.out.println("Amount deposited to account."+amount);
    }
    else
    {
        System.out.println("Amount value should be positive");
    }
}

public void withdraw(double amount) throws InsufficientBalanceException
{
    if(amount> balance)
    {
        throw new InsufficientBalanceException("Withdraw amount exceeds the balance. Current balance"+balance);
    }
    else if (amount <= 0)
    {
        System.out.println("Amount value should be positive." +amount);
    }
    else if (amount <  balance)
    {
        balance -= amount;
        System.out.println("Amount withdrawn successfully."+ balance);
    }
}

}
