package erp.bridge.p2;

/** 通知抽象（内容侧），与发送渠道通过组合协作。 */
public abstract class Notification {
    private final String bizNo;

    public Notification(String bizNo) {
        if (bizNo == null || bizNo.trim().isEmpty()) {
            throw new IllegalArgumentException("bizNo 不能为空");
        }
        this.bizNo = bizNo.trim();
    }

    /** 保留骨架的 void 入口，内部调用可返回结果的 send。 */
    public void notify(MessageSender sender, String to) {
        send(sender, to);
    }

    /** 执行发送并返回渠道结果，供通知中心统计成功/失败。 */
    public boolean send(MessageSender sender, String to) {
        if (sender == null) {
            throw new IllegalArgumentException("MessageSender 不能为空");
        }
        String recipient = to == null ? "" : to;
        System.out.println("[NOTIFY] type=" + getClass().getSimpleName()
                + ", channel=" + sender.channel() + ", bizNo=" + bizNo
                + ", to=" + recipient + ", priority=" + priority());
        boolean ok = sender.send(recipient, subject(), body());
        if (!ok) {
            System.out.println("[NOTIFY-FAIL] type=" + getClass().getSimpleName()
                    + ", channel=" + sender.channel() + ", bizNo=" + bizNo
                    + ", to=" + recipient + ", reason=渠道返回 false");
        }
        return ok;
    }

    public String getBizNo() {
        return bizNo;
    }

    protected abstract String subject();

    protected abstract String body();

    public int priority() {
        return 5;
    }
}
