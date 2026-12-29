
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductService {

    private List<Product> products = new ArrayList<>();

    // BUG-104: Indexed product lookup
    private Map<Integer, Product> productIndex = new HashMap<>();

    public ProductService() {

        addProduct(new Product(101, "Laptop", 55000, 10));
        addProduct(new Product(102, "Smartphone", 25000, 15));
        addProduct(new Product(103, "Headphones", 2000, 20));
        addProduct(new Product(104, "Smart Watch", 3500, 12));
        addProduct(new Product(105, "Keyboard", 1500, 25));
    }

    private void addProduct(Product product) {
        products.add(product);
        productIndex.put(product.getId(), product);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    // BUG-104: Faster product lookup by ID
    public Product findProductById(int id) {
        return productIndex.get(id);
    }

    // BUG-107: Search products by name
    public List<Product> searchProductsByName(String keyword) {

        List<Product> matchingProducts = new ArrayList<>();

        if (keyword == null || keyword.isBlank()) {
            return matchingProducts;
        }

        String searchText = keyword.trim().toLowerCase();

if (searchText.isEmpty()) {
    return matchingProducts;
}

        for (Product product : products) {

            if (product.getName().toLowerCase().contains(searchText)) {
                matchingProducts.add(product);
            }
        }

        return matchingProducts;
    }
}
