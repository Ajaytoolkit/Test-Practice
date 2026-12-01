package UserdefinedException;

public class InsufficientBalanceException extends Exception{

    public InsufficientBalanceException(String message)
    {
        super(message);
    }
    public InsufficientBalanceException(String message, Throwable t)
    {
        super(message, t);
    }
}
