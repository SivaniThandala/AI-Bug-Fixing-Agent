
public class DashboardService {

    public String generateDashboard(
            User user,
            Cart cart,
            OrderService orderService) {

        if (user == null) {
            return "Dashboard unavailable. Please login first.";
        }

        StringBuilder dashboard = new StringBuilder();

        dashboard.append("\n===== CUSTOMER DASHBOARD =====\n");

        dashboard.append("Welcome, ")
         .append(user.getFullName() == null
                 ? "Customer" : user.getFullName())
         .append("!\n");

        dashboard.append("Username: ")
                 .append(user.getUsername())
                 .append("\n");

        dashboard.append("Email: ")
                 .append(user.getEmail())
                 .append("\n");

        dashboard.append("Phone: ")
                 .append(user.getPhone())
                 .append("\n");

        dashboard.append("Address: ")
                 .append(user.getAddress())
                 .append("\n");

        dashboard.append("\n----- CART SUMMARY -----\n");

        if (cart == null || cart.getCartItems().isEmpty()) {
            dashboard.append("Your cart is empty.\n");
        } else {
            dashboard.append("Items in Cart: ")
                     .append(cart.getCartItems().size())
                     .append("\n");

            dashboard.append("Cart Total: Rs. ")
                     .append(cart.calculateTotal())
                     .append("\n");
        }

        dashboard.append("\n----- ORDER SUMMARY -----\n");

        if (orderService == null) {
            dashboard.append("Order information unavailable.\n");
        } else {
            dashboard.append("Total Orders: ")
                     .append(orderService.getOrderCount())
                     .append("\n");

            dashboard.append("Total Amount Spent: Rs. ")
                     .append(orderService.getTotalSpent())
                     .append("\n");
        }

        dashboard.append("===============================\n");

        return dashboard.toString();
    }
}
