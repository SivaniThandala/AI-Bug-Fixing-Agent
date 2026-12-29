
import java.util.List;
import java.util.Scanner;

public class EcommerceApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        ProductService productService = new ProductService();
        UserService userService = new UserService();
        PaymentService paymentService = new PaymentService();
        CheckoutService checkoutService = new CheckoutService();
        DashboardService dashboardService = new DashboardService();
        OrderService orderService = new OrderService();

        Cart cart = new Cart();
        User loggedInUser = null;

        int choice;

        do {
            System.out.println("\n===== ONLINE SHOPPING =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. View Products");
            System.out.println("4. Search Products");
            System.out.println("5. Add Product to Cart");
            System.out.println("6. View Cart");
            System.out.println("7. Checkout");
            System.out.println("8. Customer Dashboard");
            System.out.println("9. Update Profile");
            System.out.println("10. View Order History");
            System.out.println("11. Generate Password Reset OTP");
            System.out.println("12. Reset Password");
            System.out.println("13. Logout");
            System.out.println("14. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Username: ");
                    String username = scanner.nextLine();

                    System.out.print("Password: ");
                    String password = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Full Name: ");
                    String fullName = scanner.nextLine();

                    System.out.print("Phone: ");
                    String phone = scanner.nextLine();

                    System.out.print("Address: ");
                    String address = scanner.nextLine();

                    System.out.println(
                        userService.registerUser(
                            username, password, email,
                            fullName, phone, address
                        )
                    );

                    break;

                case 2:

                    System.out.print("Username: ");
                    String loginUsername = scanner.nextLine();

                    System.out.print("Password: ");
                    String loginPassword = scanner.nextLine();

                    loggedInUser = userService.login(
                        loginUsername, loginPassword
                    );

                    if (loggedInUser != null) {
                        System.out.println("Login successful!");
                    } else {
                        System.out.println("Invalid username or password.");
                    }

                    break;

                case 3:

                    System.out.println("\n----- PRODUCTS -----");

                    for (Product product : productService.getAllProducts()) {
                        System.out.println(
                            product.getId() + " - "
                            + product.getName() + " - Rs. "
                            + product.getPrice() + " - Stock: "
                            + product.getStock()
                        );
                    }

                    break;

                case 4:

                    System.out.print("Enter product name to search: ");
                    String keyword = scanner.nextLine();

                    List<Product> results =
                        productService.searchProductsByName(keyword);

                    if (results.isEmpty()) {
                        System.out.println("No matching products found.");
                    } else {
                        for (Product product : results) {
                            System.out.println(
                                product.getId() + " - "
                                + product.getName() + " - Rs. "
                                + product.getPrice()
                            );
                        }
                    }

                    break;

                case 5:

                    System.out.print("Enter Product ID: ");
                    int productId = scanner.nextInt();
                    scanner.nextLine();

                    Product product =
                        productService.findProductById(productId);

                    cart.addToCart(product);

                    break;

                case 6:

                    cart.viewCart();

                    System.out.println(
                        "Total: Rs. " + cart.calculateTotal()
                    );

                    break;

                case 7:

                    if (loggedInUser == null) {
                        System.out.println("Please login before checkout.");
                        break;
                    }

                    System.out.print("Payment Method (UPI/CARD): ");
                    String paymentMethod = scanner.nextLine();

                    System.out.print(
                        paymentMethod.equalsIgnoreCase("UPI")
                            ? "Enter UPI ID: "
                            : "Enter Card Reference: "
                    );

                    String paymentDetails = scanner.nextLine();

                    Order order = checkoutService.checkout(
                        cart,
                        paymentService,
                        paymentMethod,
                        paymentDetails
                    );

                    orderService.addOrder(order);

                    break;

                case 8:

                    System.out.println(
                        dashboardService.generateDashboard(
                            loggedInUser, cart, orderService
                        )
                    );

                    break;

                case 9:

                    if (loggedInUser == null) {
                        System.out.println("Please login first.");
                        break;
                    }

                    System.out.print("Enter Full Name: ");
                    String newName = scanner.nextLine();

                    System.out.print("Enter Phone: ");
                    String newPhone = scanner.nextLine();

                    System.out.print("Enter Address: ");
                    String newAddress = scanner.nextLine();

                    System.out.println(
                        userService.updateProfile(
                            loggedInUser.getUsername(),
                            newName, newPhone, newAddress
                        )
                    );

                    break;

                case 10:

                    if (loggedInUser == null) {
                        System.out.println("Please login first.");
                    } else {
                        orderService.displayOrderHistory();
                    }

                    break;

                case 11:

                    System.out.print("Enter Username: ");
                    String resetUsername = scanner.nextLine();

                    System.out.print("Enter Registered Email: ");
                    String resetEmail = scanner.nextLine();

                    System.out.println(
                        userService.generateResetCode(
                            resetUsername, resetEmail
                        )
                    );

                    break;

                case 12:

                    System.out.print("Enter Username: ");
                    String verifyUsername = scanner.nextLine();

                    System.out.print("Enter OTP: ");
                    String otp = scanner.nextLine();

                    System.out.print("Enter New Password: ");
                    String newPassword = scanner.nextLine();

                    System.out.println(
                        userService.resetPassword(
                            verifyUsername, otp, newPassword
                        )
                    );

                    break;

                case 13:

                    loggedInUser = null;
                    System.out.println("Logged out successfully.");

                    break;

                case 14:

                    System.out.println("Thank you for shopping!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 14);

        scanner.close();
    }
}
