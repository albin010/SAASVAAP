package productmain;

import java.util.Scanner;
import java.util.List;

public class ProductMethod implements ProductServiceInterface {

    @Override
    public void addProduct(List<Product> products, Scanner sc) throws Exception {
        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Check if product already exists
        for (Product p : products) {
            if (p.getId() == id) {
                throw new ProductAlreadyExistsException("Error: Product already exists!");
            }
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine(); // consume leftover newline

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
        for (Product p : products) {
            System.out.println(p);
        }
    }

    @Override
    public void updateStock(List<Product> products, Scanner sc) throws Exception {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Product p : products) {
            if (p.getId() == id) {
                System.out.print("Enter New Quantity: ");
                int qty = sc.nextInt();
                sc.nextLine();
                if (qty < 0) throw new StockNegativeException("Error: Quantity can't be negative!");
                p.setQuantity(qty);
                System.out.println("Stock Updated Successfully!");
                return;
            }
        }

        throw new ProductNotFoundException("Error: Product Not Found!");
    }

    @Override
    public void searchProduct(List<Product> products, Scanner sc) throws Exception {
        System.out.print("Enter Product ID to search: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Product p : products) {
            if (p.getId() == id) {
                System.out.println("Product Found: " + p);
                return;
            }
        }

        throw new ProductNotFoundException("Error: Product Not Found!");
    }

    @Override
    public void deleteProduct(List<Product> products, Scanner sc) throws Exception {
        if (products.isEmpty()) {
            System.out.println("No Products Available to Delete!");
            return;
        }

        System.out.print("Enter Product ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume leftover newline

        for (Product p : products) {
            if (p.getId() == id) {
                products.remove(p);
                System.out.println("Product Deleted Successfully!");
                return;
            }
        }

        throw new ProductNotFoundException("Error: Product Not Found!");
    }

}
