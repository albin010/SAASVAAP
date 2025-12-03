package productmain;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductMain {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Product> products=new ArrayList<>();
        ProductMethod service = new ProductMethod(); // Create instance
        int choice;

        while (true) {
                System.out.println("\n======= STOCK MENU =======");
                System.out.println("1. Add Product");
                System.out.println("2. View Products");
                System.out.println("3. Update Stock");
                System.out.println("4. Search Product");
                System.out.println("5. Delete Product");
                System.out.println("6. Exit");
                System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    try {
                        service.addProduct(products, sc);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 2:
                    service.viewProducts(products);
                    break;

                case 3:
                    try {
                        service.updateStock(products, sc);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    try {
                        service.searchProduct(products, sc);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 5:
                    try {
                        service.deleteProduct(products, sc);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Option!");
            }
        }
    }
}
