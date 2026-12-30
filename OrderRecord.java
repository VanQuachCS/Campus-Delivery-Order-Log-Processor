// Van Quach 1002196157 //

public class OrderRecord
{
    private String orderID;

    private String customerName;

    private String orderCategory;

    private int orderQuantity;

    private double orderUnitPrice;

    private OrderStatus orderStatus;

    // Initialize the order record with the provided information. //

    public OrderRecord(String newOrderID, String newCustomerName, String newOrderCategory, int newOrderQuantity, double newOrderUnitPrice, OrderStatus newOrderStatus)
    {
        this.orderID = newOrderID;

        this.customerName = newCustomerName;

        this.orderCategory = newOrderCategory;

        this.orderQuantity = newOrderQuantity;

        this.orderUnitPrice = newOrderUnitPrice;

        this.orderStatus = newOrderStatus;
    }

    public String getOrderID()
    {
        return this.orderID;
    }

    public String getCustomerName()
    {
        return this.customerName;
    }

    public String getOrderCategory()
    {
        return this.orderCategory;
    }

    public int getOrderQuantity()
    {
        return this.orderQuantity;
    }

    public double getOrderUnitPrice()
    {
        return this.orderUnitPrice;
    }

    public OrderStatus getOrderStatus()
    {
        return this.orderStatus;
    }

    // Calculate the total cost by multiplying quantity and unit price. //

    public double getOrderTotal()
    {
        return (this.orderQuantity) * (this.orderUnitPrice);
    }

    public String toString()
    {
        return "Order ID: " + orderID + "\n" + "Customer: " + customerName + "\n" + "Category: " + orderCategory + "\n" + "Quantity: " + orderQuantity + "\n" + "Unit Price: " + String.format("%.2f", orderUnitPrice) + "\n" + "Status: " + orderStatus + "\n" + "Order Total: " + String.format("%.2f", getOrderTotal());
    }
}
