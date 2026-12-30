// Van Quach 1002196157 //

import java.io.File;
import java.util.Scanner;
import java.io.PrintWriter;
import java.io.FileNotFoundException;

public class OrderLogProcessor
{
    private OrderRecord[] orders;

    private String[] errorMessages;

    private int validOrderCount;

    private int invalidRecordCount;

    // Initialize the order and error arrays and reset both counters. //

    public OrderLogProcessor()
    {
        this.orders = new OrderRecord[50];

        this.errorMessages = new String[50];

        this.validOrderCount = 0;

        this.invalidRecordCount = 0;
    }

    // Read the input file and store valid orders and invalid record errors. //

    public void loadOrders(String fileName) throws FileNotFoundException
    {
        int lineNumber = 1;

        String inputLine;

        File inputFile = new File(fileName);

        Scanner fileScanner = new Scanner(inputFile);

        while (fileScanner.hasNextLine())
        {
            inputLine = fileScanner.nextLine();

            if ((inputLine.startsWith("#")) || (inputLine.isBlank()))
            {
                lineNumber++;
            }
            else if ((!(inputLine.startsWith("#"))) && (!(inputLine.isBlank())))
            {
                try
                {
                    orders[validOrderCount] = parseOrder(inputLine);

                    validOrderCount++;
                }
                catch (InvalidOrderDataException exception)
                {
                    errorMessages[invalidRecordCount] = "Line: " + lineNumber + " | " + "InvalidOrderDataException" + " | " + exception.getMessage() + " | " + inputLine;

                    invalidRecordCount++;
                }
                catch (InvalidOrderStatusException exception)
                {
                    errorMessages[invalidRecordCount] = "Line: " + lineNumber + " | " + "InvalidOrderStatusException" + " | " + exception.getMessage() + " | " + inputLine;

                    invalidRecordCount++;
                }
                catch (InvalidRecordFormatException exception)
                {
                    errorMessages[invalidRecordCount] = "Line: " + lineNumber + " | " + "InvalidRecordFormatException" + " | " + exception.getMessage() + " | " + inputLine;

                    invalidRecordCount++;
                }

                lineNumber++;
            }
        }

        fileScanner.close();
    }

    public int getValidOrderCount()
    {
        return this.validOrderCount;
    }

    public int getInvalidRecordCount()
    {
        return this.invalidRecordCount;
    }

    // Validate the input fields and create an order record. //

    public OrderRecord parseOrder(String line) throws InvalidRecordFormatException, InvalidOrderDataException, InvalidOrderStatusException
    {
        int index;

        int orderQuantity = 0;

        double orderUnitPrice = 0.0;

        String[] orderFields = line.split("\\|");

        if ((orderFields.length) == 6)
        {
            for (index = 0; index < (orderFields.length); index++)
            {
                if (index == 3)
                {
                    try
                    {
                        orderQuantity = Integer.parseInt(orderFields[index]);

                        if (orderQuantity <= 0)
                        {
                            throw new InvalidOrderDataException("Invalid Quantity: Must Be Greater Than 0.");
                        }
                    }
                    catch (NumberFormatException exception)
                    {
                        throw new InvalidOrderDataException("Invalid Quantity: Must Be A Valid Integer.");
                    }
                }
                else if (index == 4)
                {
                    try
                    {
                        orderUnitPrice = Double.parseDouble(orderFields[index]);

                        if (orderUnitPrice < 0.0)
                        {
                            throw new InvalidOrderDataException("Invalid Unit Price: Must Be Greater Than Or Equal To 0.0.");
                        }
                    }
                    catch (NumberFormatException exception)
                    {
                        throw new InvalidOrderDataException("Invalid Unit Price: Must Be A Valid Number.");
                    }
                }
                else if (index == 5)
                {
                    try
                    {
                        OrderStatus.valueOf(orderFields[index]);
                    }
                    catch (IllegalArgumentException exception)
                    {
                        throw new InvalidOrderStatusException("Invalid Order Status: " + orderFields[index]);
                    }
                }
                else if (index == 0)
                {
                    if (((orderFields[index]).isBlank()))
                    {
                        throw new InvalidOrderDataException("Invalid Order ID: Cannot Be Blank.");
                    }
                }
                else if (index == 1)
                {
                    if (((orderFields[index]).isBlank()))
                    {
                        throw new InvalidOrderDataException("Invalid Customer Name: Cannot Be Blank.");
                    }
                }
                else if (index == 2)
                {
                    if ((!((orderFields[index]).equals("MEAL"))) && (!((orderFields[index]).equals("DRINK"))) && (!((orderFields[index]).equals("SNACK"))) && (!((orderFields[index]).equals("DESSERT"))))
                    {
                        throw new InvalidOrderDataException("Invalid Category: Must Be MEAL, DRINK, SNACK, Or DESSERT.");
                    }
                }
            }
        }
        else
        {
            throw new InvalidRecordFormatException("Invalid Record Format: Expected Exactly 6 Fields.");
        }

        return new OrderRecord(orderFields[0], orderFields[1], orderFields[2], orderQuantity, orderUnitPrice, OrderStatus.valueOf(orderFields[5]));
    }

    // Calculate the total revenue from delivered orders. //

    public double getDeliveredRevenue()
    {
        int index;

        double deliveredRevenue = 0.0;

        for (index = 0; index < validOrderCount; index++)
        {
            if ((orders[index].getOrderStatus()).equals(OrderStatus.DELIVERED))
            {
                deliveredRevenue = (deliveredRevenue) + (orders[index].getOrderTotal());
            }
        }

        return deliveredRevenue;
    }

    public OrderRecord getHighestValueOrder()
    {
        int index;

        OrderRecord highestValueOrder = orders[0];

        if (validOrderCount == 0)
        {
            return null;
        }
        else
        {
            for (index = 1; index < validOrderCount; index++)
            {
                if ((orders[index].getOrderTotal()) > (highestValueOrder.getOrderTotal()))
                {
                    highestValueOrder = orders[index];
                }
            }
        }

        return highestValueOrder;
    }

    public int countStatus(OrderStatus status)
    {
        int index;

        int statusCount = 0;

        for (index = 0; index < validOrderCount; index++)
        {
            if ((orders[index].getOrderStatus()).equals(status))
            {
                statusCount++;
            }
        }

        return statusCount;
    }

    // Write all valid orders and summary information to the output file. //

    public void writeProcessedOrders(String fileName) throws FileNotFoundException
    {
        int index;

        PrintWriter fileWriter = new PrintWriter(fileName);

        fileWriter.println("orderID|customerName|category|quantity|unitPrice|status|orderTotal");

        for (index = 0; index < validOrderCount; index++)
        {
            fileWriter.printf("%s|%s|%s|%d|%.2f|%s|%.2f%n", orders[index].getOrderID(), orders[index].getCustomerName(), orders[index].getOrderCategory(), orders[index].getOrderQuantity(), orders[index].getOrderUnitPrice(), orders[index].getOrderStatus(), orders[index].getOrderTotal());
        }

        fileWriter.println("\n\n# SUMMARY");

        fileWriter.println("Valid orders: " + validOrderCount);

        fileWriter.println("Invalid records: " + invalidRecordCount);

        fileWriter.printf("Delivered revenue: $%.2f%n", getDeliveredRevenue());

        if (getHighestValueOrder() != null)
        {
            fileWriter.print("Highest-value order: " + (getHighestValueOrder().getOrderID()));

            fileWriter.print("|" + (getHighestValueOrder().getCustomerName()));

            fileWriter.print("|" + (getHighestValueOrder().getOrderCategory()));

            fileWriter.print("|" + (getHighestValueOrder().getOrderQuantity()));

            fileWriter.printf("|%.2f", (getHighestValueOrder().getOrderUnitPrice()));

            fileWriter.print("|" + (getHighestValueOrder().getOrderStatus()));

            fileWriter.printf("|%.2f%n", (getHighestValueOrder().getOrderTotal()));
        }

        fileWriter.println("PENDING: " + countStatus(OrderStatus.PENDING));

        fileWriter.println("PREPARING: " + countStatus(OrderStatus.PREPARING));

        fileWriter.println("OUT_FOR_DELIVERY: " + countStatus(OrderStatus.OUT_FOR_DELIVERY));

        fileWriter.println("DELIVERED: " + countStatus(OrderStatus.DELIVERED));

        fileWriter.println("CANCELLED: " + countStatus(OrderStatus.CANCELLED));

        fileWriter.close();
    }

    public void writeErrors(String fileName) throws FileNotFoundException
    {
        int index;

        PrintWriter fileWriter = new PrintWriter(fileName);

        for (index = 0; index < invalidRecordCount; index++)
        {
            fileWriter.println(errorMessages[index]);
        }

        fileWriter.close();
    }
}
