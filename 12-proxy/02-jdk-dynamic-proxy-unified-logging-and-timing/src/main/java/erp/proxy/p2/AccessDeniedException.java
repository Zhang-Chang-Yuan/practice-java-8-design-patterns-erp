package erp.proxy.p2;

/** 动态代理权限校验失败异常。 */
public class AccessDeniedException extends RuntimeException {
    public AccessDeniedException(String message) {
        super(message);
    }
}
