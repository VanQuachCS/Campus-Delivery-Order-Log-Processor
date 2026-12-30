// Van Quach 1002196157 //

public class InvalidOrderDataException extends Exception
{
    public InvalidOrderDataException()
    {
        super("Invalid Order Data.");
    }

    public InvalidOrderDataException(String message)
    {
        super(message);
    }
}
