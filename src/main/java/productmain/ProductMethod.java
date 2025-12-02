package productmain;

import java.util.Scanner;

public class ProductMethod implements ProductServiceInterface {

    private int count = 0; // Instance variable instead of static

    @Override
    public void addProduct(Product[] products, Scanner sc) throws Exception {
        if (count == products.length) {
            throw new StockFullException("Error: Stock list is full!");
        }

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {
            if (products[i].getId() == id) {
                throw new ProductAlreadyExistsException("Error: Product already exists!");
            }
        }

        System.out.print("Enter Product Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();
        if (qty < 0) {
            throw new StockNegativeException("Error: Quantity cannot be negative!");
        }

        products[count++] = new Product(id, name, qty);
        System.out.println("Product Added Successfully!");
    }

    @Override
    public void viewProducts(Product[] products) {
        if (count == 0) {
            System.out.println("No Products Available!");
            return;
        }

        System.out.println("\n--- Product List ---");
        for (int i = 0; i < count; i++) {
            System.out.println(products[i]);
        }
    }

    @Override
    public void updateStock(Product[] products, Scanner sc) throws Exception {
        System.out.print("Enter Product ID to update: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (products[i].getId() == id) {
                System.out.print("Enter New Quantity: ");
                int qty = sc.nextInt();
                if (qty < 0) throw new StockNegativeException("Error: Quantity can't be negative!");

                products[i].setQuantity(qty);
                System.out.println("Stock Updated Successfully!");
                return;
            }
        }

        throw new ProductNotFoundException("Error: Product Not Found!");
    }

    @Override
    public void searchProduct(Product[] products, Scanner sc) throws Exception {
        System.out.print("Enter Product ID to search: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (products[i].getId() == id) {
                System.out.println("Product Found: " + products[i]);
                return;
            }
        }

        throw new ProductNotFoundException("Error: Product Not Found!");
    }
}
