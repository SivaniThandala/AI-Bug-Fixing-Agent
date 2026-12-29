
public class PaymentService {

    private int nextTransactionId = 5001;

    public String processPayment(double amount, String paymentMethod) {

    if (amount <= 0) {
        return "PAYMENT FAILED: Invalid payment amount.";
    }

    if (paymentMethod == null ||
            (!paymentMethod.equalsIgnoreCase("UPI")
            && !paymentMethod.equalsIgnoreCase("CARD"))) {

        return "PAYMENT FAILED: Unsupported payment method.";
    }

    return "PAYMENT FAILED: Payment details are required.";
}

    public String processPayment(
            double amount,
            String paymentMethod,
            String paymentDetails) {

        if (amount <= 0) {
            return "PAYMENT FAILED: Invalid payment amount.";
        }

        if (paymentMethod == null || paymentDetails == null
                || paymentDetails.isBlank()) {
            return "PAYMENT FAILED: Payment details are missing.";
        }

        if (!paymentMethod.equalsIgnoreCase("UPI")
                && !paymentMethod.equalsIgnoreCase("CARD")) {
            return "PAYMENT FAILED: Unsupported payment method.";
        }

        String transactionId = "TXN-" + nextTransactionId++;

        return "PAYMENT SUCCESSFUL\n"
                + "Transaction ID: " + transactionId + "\n"
                + "Amount: Rs. " + amount + "\n"
                + "Payment Method: " + paymentMethod.toUpperCase();
    }
}
