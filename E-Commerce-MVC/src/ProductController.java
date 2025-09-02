import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductController {
    private List<Product> products;
    private ProductView view;
    private Scanner scanner;
    private int nextId = 1;

    public ProductController() {
        products = new ArrayList<>();
        view = new ProductView();
        scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;
        do {
            view.displayMenu();
            while (!scanner.hasNextInt()) {
                scanner.next(); // consume invalid input
                view.displayMessage("Please enter a valid number!");
                view.displayMenu();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addMultipleProducts();
                    break;
                case 2:
                    view.displayAllProducts(products);
                    break;
                case 3:
                    searchProductByName();
                    break;
                case 4:
                    updateProductPrice();
                    break;
                case 5:
                    deleteProductById();
                    break;
                case 6:
                    view.displayMessage("Exiting the application. Goodbye!");
                    break;
                default:
                    view.displayMessage("Invalid choice. Try again.");
            }
        } while (choice != 6);
    }

    private void addMultipleProducts() {
        view.displayMessage("How many products do you want to add?");
        int count = getPositiveIntInput();
        for (int i = 0; i < count; i++) {
            view.displayMessage("Enter details for product #" + (i + 1));
            System.out.print("Name: ");
            String name = scanner.nextLine();

            System.out.print("Price: ");
            double price = getPositiveDoubleInput();

            Product product = new Product(nextId++, name, price);
            products.add(product);
            view.displayMessage("Product added: " + product);
        }
    }

    private void searchProductByName() {
        System.out.print("Enter product name to search: ");
        String searchName = scanner.nextLine().toLowerCase();
        List<Product> foundProducts = new ArrayList<>();

        for (Product p : products) {
            if (p.getName().toLowerCase().contains(searchName)) {
                foundProducts.add(p);
            }
        }

        if (foundProducts.isEmpty()) {
            view.displayMessage("No products found matching \"" + searchName + "\".");
        } else {
            view.displayMessage("Search results:");
            view.displayAllProducts(foundProducts);
        }
    }

    private void updateProductPrice() {
        System.out.print("Enter product ID to update price: ");
        int id = getPositiveIntInput();
        Product product = findProductById(id);

        if (product == null) {
            view.displayMessage("Product with ID " + id + " not found.");
            return;
        }

        System.out.print("Enter new price: ");
        double newPrice = getPositiveDoubleInput();
        product.setPrice(newPrice);
        view.displayMessage("Price updated successfully. New product details:");
        view.displayProduct(product);
    }

    private void deleteProductById() {
        System.out.print("Enter product ID to delete: ");
        int id = getPositiveIntInput();
        Product product = findProductById(id);

        if (product == null) {
            view.displayMessage("Product with ID " + id + " not found.");
            return;
        }

        products.remove(product);
        view.displayMessage("Product with ID " + id + " deleted successfully.");
    }

    private Product findProductById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private int getPositiveIntInput() {
        int input;
        while (true) {
            if (scanner.hasNextInt()) {
                input = scanner.nextInt();
                scanner.nextLine();
                if (input > 0) {
                    return input;
                } else {
                    view.displayMessage("Please enter a positive number.");
                }
            } else {
                scanner.next();
                view.displayMessage("Invalid input. Please enter a number.");
            }
        }
    }

    private double getPositiveDoubleInput() {
        double input;
        while (true) {
            if (scanner.hasNextDouble()) {
                input = scanner.nextDouble();
                scanner.nextLine();
                if (input > 0) {
                    return input;
                } else {
                    view.displayMessage("Please enter a positive price.");
                }
            } else {
                scanner.next();
                view.displayMessage("Invalid input. Please enter a valid price.");
            }
        }
    }
}
