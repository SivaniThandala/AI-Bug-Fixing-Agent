public class StartupBenchmark {

    public static void main(String[] args) {

        long startTime = System.nanoTime();

        ProductService productService = new ProductService();
        UserService userService = new UserService();
        PaymentService paymentService = new PaymentService();
        CheckoutService checkoutService = new CheckoutService();
        DashboardService dashboardService = new DashboardService();
        OrderService orderService = new OrderService();

        Cart cart = new Cart();

        long endTime = System.nanoTime();

        double timeTaken =
            (endTime - startTime) / 1_000_000.0;

        System.out.println("===== STARTUP PERFORMANCE =====");
        System.out.println(
            "Service Initialization Time: " + timeTaken + " ms"
        );
    }
}