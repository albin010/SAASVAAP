package productmain;

public class StockFullException extends Exception {
    public StockFullException(String msg) {
        super(msg);
    }
}
