package erp.bridge.p2;

/**
 * 渠道实现化接口
 */
public interface MessageSender {
    /** TODO: 发送 */
    boolean send(String to, String subject, String body);

    /** TODO: 渠道名 */
    String channel();
}
