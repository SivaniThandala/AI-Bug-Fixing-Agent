
import java.util.ArrayList;
import java.util.List;

public class Cart {

    private List<Product> cartItems = new ArrayList<>();

    public void addToCart(Product product) {

        if (product == null) {
            System.out.println("Product not found!");
            return;
        }

        if (product.getStock() <= 0) {
            System.out.println("Product is out of stock!");
            return;
        }

        cartItems.add(product);

        product.setStock(product.getStock() - 1);

        System.out.println(product.getName() + " added to cart!");
    }

    public void viewCart() {

        if (cartItems.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }

        System.out.println("\n----- SHOPPING CART -----");

        for (Product product : cartItems) {
            System.out.println(
                product.getName() + " - Rs. " + product.getPrice()
            );
        }
    }

    
public double calculateTotal() {

    double total = 0;

    for (Product product : cartItems) {
        total += product.getPrice();
    }

    return total;
}


    public List<Product> getCartItems() {
        return new ArrayList<>(cartItems);
    }

    public void clearCart() {
        cartItems.clear();
    }

}
