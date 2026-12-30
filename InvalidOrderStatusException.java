// Van Quach 1002196157 //

public class InvalidOrderStatusException extends Exception
{
    public InvalidOrderStatusException()
    {
        super("Invalid Order Status.");
    }

    public InvalidOrderStatusException(String message)
    {
        super(message);
    }
}
