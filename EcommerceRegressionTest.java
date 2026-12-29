
public class EcommerceRegressionTest {

    public static String runTests() {

        StringBuilder result = new StringBuilder();

        int passed = 0;
        int failed = 0;

        result.append("===== E-COMMERCE REGRESSION TESTS =====\n");

        // BUG-101: Login validation
        UserService userService = new UserService();

        if (userService.login("admin", "Admin@123") != null
                && userService.login("admin", "wrong") == null) {
            result.append("PASS: BUG-101 Login validation\n");
            passed++;
        } else {
            result.append("FAIL: BUG-101 Login validation\n");
            failed++;
        }

        // BUG-102: Payment processing
        PaymentService paymentService = new PaymentService();

        String payment = paymentService.processPayment(
            1000, "CARD", "TEST-CARD"
        );

        if (payment.startsWith("PAYMENT SUCCESSFUL")
                && paymentService.processPayment(
                    1000, "INVALID", "DETAILS"
                ).startsWith("PAYMENT FAILED")) {
            result.append("PASS: BUG-102 Payment processing\n");
            passed++;
        } else {
            result.append("FAIL: BUG-102 Payment processing\n");
            failed++;
        }

        // BUG-103: Customer dashboard
        DashboardService dashboardService = new DashboardService();

        String dashboard = dashboardService.generateDashboard(
            userService.login("admin", "Admin@123"),
            new Cart(),
            new OrderService()
        );

        if (dashboard.contains("CUSTOMER DASHBOARD")
                && dashboard.contains("Administrator")) {
            result.append("PASS: BUG-103 Customer dashboard\n");
            passed++;
        } else {
            result.append("FAIL: BUG-103 Customer dashboard\n");
            failed++;
        }

        // BUG-104: Product lookup performance
        ProductService productService = new ProductService();

        if (productService.findProductById(101) != null
                && productService.findProductById(999) == null) {
            result.append("PASS: BUG-104 Indexed product lookup\n");
            passed++;
        } else {
            result.append("FAIL: BUG-104 Indexed product lookup\n");
            failed++;
        }

        // BUG-105: User registration
        String registration = userService.registerUser(
            "testuser",
            "TestPass123",
            "test@example.com",
            "Test User",
            "9876543210",
            "Hyderabad"
        );

        if (registration.equals("Registration successful!")
                && userService.login("testuser", "TestPass123") != null) {
            result.append("PASS: BUG-105 User registration\n");
            passed++;
        } else {
            result.append("FAIL: BUG-105 User registration\n");
            failed++;
        }

        // BUG-106: Password reset
        String otpResult = userService.generateResetCode(
            "testuser", "test@example.com"
        );

        String otpLabel = "Your OTP is: ";
int otpPosition = otpResult.indexOf(otpLabel);

String otp = "";

if (otpPosition >= 0) {
    otp = otpResult.substring(
        otpPosition + otpLabel.length()
    ).trim();
}

        String resetResult = userService.resetPassword(
            "testuser", otp, "NewPass123"
        );

        if (resetResult.equals("Password reset successful!")
                && userService.login("testuser", "NewPass123") != null) {
            result.append("PASS: BUG-106 Password reset\n");
            passed++;
        } else {
            result.append("FAIL: BUG-106 Password reset\n");
            failed++;
        }

        // BUG-107: Product search
        if (productService.searchProductsByName("lap").size() == 1
                && productService.searchProductsByName("UNKNOWN").isEmpty()) {
            result.append("PASS: BUG-107 Product search\n");
            passed++;
        } else {
            result.append("FAIL: BUG-107 Product search\n");
            failed++;
        }

        // BUG-108: Profile update
        String profileResult = userService.updateProfile(
            "testuser",
            "Updated User",
            "9123456789",
            "Secunderabad"
        );

        if (profileResult.equals("Profile updated successfully!")
                && userService.findUser("testuser")
                    .getFullName().equals("Updated User")) {
            result.append("PASS: BUG-108 Profile update\n");
            passed++;
        } else {
            result.append("FAIL: BUG-108 Profile update\n");
            failed++;
        }

        // BUG-109: Cart total calculation
        Cart cart = new Cart();

        cart.addToCart(productService.findProductById(101));
        cart.addToCart(productService.findProductById(102));

        if (cart.calculateTotal() == 80000.0) {
            result.append("PASS: BUG-109 Cart total calculation\n");
            passed++;
        } else {
            result.append("FAIL: BUG-109 Cart total calculation\n");
            failed++;
        }

        // BUG-110: Out-of-stock validation
        Product outOfStock = new Product(
            999, "Unavailable Product", 1000, 0
        );

        Cart stockTestCart = new Cart();
        stockTestCart.addToCart(outOfStock);

        if (stockTestCart.getCartItems().isEmpty()) {
            result.append("PASS: BUG-110 Stock validation\n");
            passed++;
        } else {
            result.append("FAIL: BUG-110 Stock validation\n");
            failed++;
        }

        result.append("\n===== TEST SUMMARY =====\n");
        result.append("Total Tests: ").append(passed + failed).append("\n");
        result.append("Tests Passed: ").append(passed).append("\n");
        result.append("Tests Failed: ").append(failed).append("\n");

        if (failed == 0) {
            result.append("RESULT: ALL AVAILABLE TESTS PASSED.\n");
        } else {
            result.append("RESULT: SOME TESTS FAILED.\n");
        }

        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println(runTests());
    }
}
