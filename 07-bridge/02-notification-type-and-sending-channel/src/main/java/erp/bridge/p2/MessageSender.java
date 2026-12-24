package erp.bridge.p2;

/** 发送渠道实现化接口。 */
public interface MessageSender {
    boolean send(String to, String subject, String body);

    String channel();
}
