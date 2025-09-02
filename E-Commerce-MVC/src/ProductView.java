import java.util.List;

public class ProductView {

    public void displayProduct(Product product) {
        System.out.println(product);
    }

    public void displayAllProducts(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        System.out.println("\n--- Product List ---");
        for (Product p : products) {
            displayProduct(p);
        }
    }

    public void displayMenu() {
        System.out.println("\n--- E-Commerce Menu ---");
        System.out.println("1. Add Multiple Products");
        System.out.println("2. View All Products");
        System.out.println("3. Search Product By Name");
        System.out.println("4. Update Product Price By ID");
        System.out.println("5. Delete Product By ID");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}
