package productmain;

import java.util.Scanner;
import java.util.List;

public class ProductMethod implements ProductServiceInterface {
    Scanner sc = new Scanner(System.in);

    @Override
    public void addProduct(List<Product> products) throws Exception {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Using streams to check product exists
        boolean exists = products.stream()
                .anyMatch(p -> p.getId() == id);

        if (exists) {
            throw new ProductAlreadyExistsException("Error: Product already exists!");
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        if (qty < 0) {
            throw new StockNegativeException("Error: Quantity cannot be negative!");
        }

        products.add(new Product(id, name, qty));
        System.out.println("Product Added Successfully!");
    }

    @Override
    public void viewProducts(List<Product> products) {
        if (products.isEmpty()) {
            System.out.println("No Products Available!");
            return;
        }

        System.out.println("\n--- Product List ---");

        // Using stream + forEach
        products.stream()
                .forEach(System.out::println);
    }

    @Override
    public void updateStock(List<Product> products) throws Exception {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Stream find product
        Product found = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);

        if (found == null) {
            throw new ProductNotFoundException("Error: Product Not Found!");
        }

        System.out.print("Enter New Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();
        if (qty < 0) throw new StockNegativeException("Error: Quantity can't be negative!");

        found.setQuantity(qty);
        System.out.println("Stock Updated Successfully!");
    }

    @Override
    public void searchProduct(List<Product> products) throws Exception {
        System.out.print("Enter Product ID to search: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Stream find
        Product found = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);

        if (found == null) {
            throw new ProductNotFoundException("Error: Product Not Found!");
        }

        System.out.println("Product Found: " + found);
    }

    @Override
    public void deleteProduct(List<Product> products) throws Exception {
        if (products.isEmpty()) {
            System.out.println("No Products Available to Delete!");
            return;
        }

        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Find product using stream
        Product found = products.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);

        if (found == null) {
            throw new ProductNotFoundException("Error: Product Not Found!");
        }

        products.remove(found);
        System.out.println("Product Deleted Successfully!");
    }
}
