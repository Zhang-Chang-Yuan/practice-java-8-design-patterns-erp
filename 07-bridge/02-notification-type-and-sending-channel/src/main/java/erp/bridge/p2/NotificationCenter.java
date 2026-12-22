package erp.bridge.p2;

import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * 通知中心（按规则批量发）
 */
public class NotificationCenter {
    private final Map<String, MessageSender> senders = new LinkedHashMap<String, MessageSender>();
    private final Path ruleFile = Paths.get("data/notify-rules.csv");

    public void register(MessageSender sender) {
        // TODO: 按 channel() 注册
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int[] dispatch(List<Notification> list, Map<String, String> receivers) {
        // TODO: 读规则文件，按通知类名找渠道发送；返回 {成功数, 失败数}
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void loadRules() {
        // TODO: 解析 CSV 到 Map<通知类型, 渠道>
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
