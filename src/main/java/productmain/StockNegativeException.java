package productmain;

public class StockNegativeException extends Exception {
    public StockNegativeException(String msg) {
        super(msg);
    }
}
