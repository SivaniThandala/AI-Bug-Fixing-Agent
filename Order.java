
import java.util.List;

public class Order {

    private int orderId;
    private List<Product> products;
    private double totalAmount;
    private String status;
    private String paymentStatus;
    private String transactionId;

    public Order(int orderId, List<Product> products, double totalAmount) {

        this.orderId = orderId;
        this.products = products;
        this.totalAmount = totalAmount;
        this.status = "PLACED";
        this.paymentStatus = "PENDING";
        this.transactionId = "NOT AVAILABLE";
    }

    public int getOrderId() {
        return orderId;
    }

    public List<Product> getProducts() {
        return products;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPaymentDetails(String paymentStatus, String transactionId) {
        this.paymentStatus = paymentStatus;
        this.transactionId = transactionId;
    }
}
