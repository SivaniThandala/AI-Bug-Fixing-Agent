
import java.util.ArrayList;
import java.util.List;

public class OrderService {

    private List<Order> orders = new ArrayList<>();

    // Save a successfully placed order
    public void addOrder(Order order) {

        if (order != null && order.getPaymentStatus().equals("SUCCESS")) {
            orders.add(order);
        }
    }

    // Get all orders
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    // Get total number of orders
    public int getOrderCount() {
        return orders.size();
    }

    // Calculate total successful purchases
    public double getTotalSpent() {

        double total = 0;

        for (Order order : orders) {
            total += order.getTotalAmount();
        }

        return total;
    }

    // Display order history
    public void displayOrderHistory() {

        if (orders.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }

        System.out.println("\n===== ORDER HISTORY =====");

        for (Order order : orders) {

            System.out.println("Order ID: " + order.getOrderId());
            System.out.println("Amount: Rs. " + order.getTotalAmount());
            System.out.println("Payment: " + order.getPaymentStatus());
            System.out.println("Transaction ID: " + order.getTransactionId());
            System.out.println("-------------------------");
        }
    }
}
