package erp.facade.p3;

/** 对账门面统一异常。 */
public class ReconciliationException extends RuntimeException {
    public ReconciliationException(String message, Throwable cause) {
        super(message, cause);
    }

    public ReconciliationException(String message) {
        super(message);
    }
}
