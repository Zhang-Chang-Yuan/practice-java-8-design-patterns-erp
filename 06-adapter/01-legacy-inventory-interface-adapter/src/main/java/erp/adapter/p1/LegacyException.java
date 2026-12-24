package erp.adapter.p1;

/** 老接口抛出的异常（第三方，不能改）。 */
public class LegacyException extends RuntimeException {
    public LegacyException(String message) {
        super(message);
    }

    public LegacyException(String message, Throwable cause) {
        super(message, cause);
    }
}
