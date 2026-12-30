// Van Quach 1002196157 //

import java.util.Scanner;
import java.io.FileNotFoundException;

public class OrderLogFrontEnd
{
    private static String fileName;

    private static Scanner keyboardScanner;

    private static OrderLogProcessor orderProcessor;

    public static void main(String[] args)
    {
        keyboardScanner = new Scanner(System.in);

        orderProcessor = new OrderLogProcessor();

        greeting();

        System.out.println("Enter the input file name: ");

        try
        {
            fileName = keyboardScanner.nextLine();

            orderProcessor.loadOrders(fileName);

            orderProcessor.writeProcessedOrders("processed_orders.txt");

            orderProcessor.writeErrors("order_errors.txt");

            System.out.println("\n");

            System.out.println("Processing complete.");

            System.out.println("Valid orders: " + (orderProcessor.getValidOrderCount()));

            System.out.println("Invalid records: " + (orderProcessor.getInvalidRecordCount()));

            System.out.printf("Delivered revenue: $%.2f%n", (orderProcessor.getDeliveredRevenue()));

            if ((orderProcessor.getHighestValueOrder()) != null)
            {
                System.out.printf("Highest-value order: %s ($%.2f)\n", (orderProcessor.getHighestValueOrder()).getOrderID(), (orderProcessor.getHighestValueOrder()).getOrderTotal());
            }
            else
            {
                System.out.println("Highest-value order: None");
            }

            System.out.println("\n");

            System.out.println("Order counts by status:");

            System.out.println("PENDING: " + (orderProcessor.countStatus(OrderStatus.PENDING)));

            System.out.println("PREPARING: " + (orderProcessor.countStatus(OrderStatus.PREPARING)));

            System.out.println("OUT_FOR_DELIVERY: " + (orderProcessor.countStatus(OrderStatus.OUT_FOR_DELIVERY)));

            System.out.println("DELIVERED: " + (orderProcessor.countStatus(OrderStatus.DELIVERED)));

            System.out.println("CANCELLED: " + (orderProcessor.countStatus(OrderStatus.CANCELLED)));

            System.out.println("\n");

            System.out.println("Processed orders written to processed_orders.txt");

            System.out.println("Errors written to order_errors.txt");
        }
        catch (FileNotFoundException exception)
        {
            System.out.println(exception.getMessage());
        }

        keyboardScanner.close();
    }

    public static void greeting()
    {
        System.out.println("Welcome to the Campus Delivery Order Log Processor!");
    }
}
