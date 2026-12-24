package erp.adapter.p1;

/** 扣减失败业务异常。 */
public class StockDeductException extends RuntimeException {
    public StockDeductException(String message) {
        super(message);
    }

    public StockDeductException(String message, Throwable cause) {
        super(message, cause);
    }
}
