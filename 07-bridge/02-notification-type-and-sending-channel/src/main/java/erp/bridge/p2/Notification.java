package erp.bridge.p2;

/**
 * 通知抽象（内容侧）
 */
public abstract class Notification {
    private final String bizNo;

    public Notification(String bizNo) {
        // TODO: 保存业务单号
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void notify(MessageSender sender, String to) {
        // TODO: 用 subject()/body() 调 sender.send，失败要打印渠道与原因
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getBizNo() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 标题 */
    protected abstract String subject();

    /** TODO: 正文 */
    protected abstract String body();

    public int priority() {
        // TODO: 优先级，默认 5，可被子类覆盖
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
