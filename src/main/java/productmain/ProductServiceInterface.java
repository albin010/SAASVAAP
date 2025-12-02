package productmain;

import java.util.Scanner;

public interface ProductServiceInterface {

    void addProduct(Product[] products, Scanner sc) throws Exception;

    void viewProducts(Product[] products);

    void updateStock(Product[] products, Scanner sc) throws Exception;

    void searchProduct(Product[] products, Scanner sc) throws Exception;
}
