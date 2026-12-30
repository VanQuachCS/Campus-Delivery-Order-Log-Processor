// Van Quach 1002196157 //

public class InvalidRecordFormatException extends Exception
{
    public InvalidRecordFormatException()
    {
        super("Invalid Record Format.");
    }

    public InvalidRecordFormatException(String message)
    {
        super(message);
    }
}
