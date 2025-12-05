package productmain;

import java.util.List;
import java.util.Scanner;

public interface ProductServiceInterface {

    void addProduct(List<Product> products) throws Exception;

    void viewProducts(List<Product> products);

    void updateStock(List<Product> products) throws Exception;

    void searchProduct(List<Product> productsc) throws Exception;

    void deleteProduct(List<Product> productsc) throws Exception;
}
