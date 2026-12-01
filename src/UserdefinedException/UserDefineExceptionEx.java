package UserdefinedException;

public class UserDefineExceptionEx {
    public static void main(String[] args) {

        Account ac = new Account(1000);
        System.out.println("Initial Balance "+ ac.getBalance());

        ac.deposit(2000);
        System.out.println("Deposited");

        try {
            ac.withdraw(200);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
        try {
            ac.withdraw(5000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

        try {
            ac.withdraw(-100);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

        //Check final balance
        System.out.println(ac.getBalance());

    }
}
