package erp.facade.p1;

/** 下单门面统一异常。 */
public class PlaceOrderException extends RuntimeException {
    public PlaceOrderException(String message, Throwable cause) {
        super(message, cause);
    }

    public PlaceOrderException(String message) {
        super(message);
    }
}
