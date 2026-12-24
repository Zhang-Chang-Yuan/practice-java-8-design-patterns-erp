package erp.adapter.p1;

/** 库存不足业务异常。 */
public class StockShortageException extends RuntimeException {
    public StockShortageException(String message) {
        super(message);
    }

    public StockShortageException(String message, Throwable cause) {
        super(message, cause);
    }
}
