
public class CheckoutService {

    private int nextOrderId = 1001;

    // BUG-102: Checkout with payment processing
    public Order checkout(
            Cart cart,
            PaymentService paymentService,
            String paymentMethod,
            String paymentDetails) {

        if (cart == null || cart.getCartItems().isEmpty()
                || cart.calculateTotal() <= 0) {

            System.out.println("Your cart is empty!");
            return null;
        }

        double totalAmount = cart.calculateTotal();

        // Process payment before creating the order
        String paymentResult = paymentService.processPayment(
            totalAmount,
            paymentMethod,
            paymentDetails
        );

        System.out.println(paymentResult);

        if (!paymentResult.startsWith("PAYMENT SUCCESSFUL")) {
            System.out.println("Checkout cancelled. Payment failed.");
            return null;
        }

        String transactionId = paymentResult.split("\n")[1]
                .replace("Transaction ID: ", "");

        Order order = new Order(
            nextOrderId++,
            cart.getCartItems(),
            totalAmount
        );

        order.setPaymentDetails("SUCCESS", transactionId);

        System.out.println("\nOrder placed successfully!");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Total Amount: Rs. " + order.getTotalAmount());
        System.out.println("Payment Status: " + order.getPaymentStatus());
        System.out.println("Transaction ID: " + order.getTransactionId());

        cart.clearCart();

        return order;
    }

    // Retain the original method for compatibility
    public Order checkout(Cart cart) {

        if (cart == null || cart.getCartItems().isEmpty()
                || cart.calculateTotal() <= 0) {

            System.out.println("Your cart is empty!");
            return null;
        }

        System.out.println("Please use payment-enabled checkout.");

        return null;
    }
}
