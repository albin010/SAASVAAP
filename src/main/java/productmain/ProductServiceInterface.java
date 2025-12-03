package productmain;

import java.util.List;
import java.util.Scanner;

public interface ProductServiceInterface {

    void addProduct(List<Product> products, Scanner sc) throws Exception;

    void viewProducts(List<Product> products);

    void updateStock(List<Product> products, Scanner sc) throws Exception;

    void searchProduct(List<Product> products, Scanner sc) throws Exception;

    void deleteProduct(List<Product> products, Scanner sc) throws Exception;
}
