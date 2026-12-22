package erp.adapter.p1;

/**
 * 库存不足业务异常
 */
public class StockShortageException extends RuntimeException {
    public StockShortageException(String message) {
        super(message);
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
