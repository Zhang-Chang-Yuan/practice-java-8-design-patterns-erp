package erp.adapter.p1;

/**
 * 老接口抛的异常（不能改）
 */
public class LegacyException extends RuntimeException {
    public LegacyException(String message) {
        super(message);
        // TODO: 交给父类构造
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
