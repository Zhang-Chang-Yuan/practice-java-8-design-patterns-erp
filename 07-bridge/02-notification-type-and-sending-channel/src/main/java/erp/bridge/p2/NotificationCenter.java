package erp.bridge.p2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** 通知中心：按规则文件把通知类型映射到渠道并批量发送。 */
public class NotificationCenter {
    private final Map<String, MessageSender> senders =
            new LinkedHashMap<String, MessageSender>();
    private final Map<String, List<String>> rules =
            new LinkedHashMap<String, List<String>>();
    private final Path ruleFile = Paths.get("data/notify-rules.csv");

    public void register(MessageSender sender) {
        if (sender == null) {
            throw new IllegalArgumentException("sender 不能为空");
        }
        String channel = sender.channel();
        if (channel == null || channel.trim().isEmpty()) {
            throw new IllegalArgumentException("channel 不能为空");
        }
        senders.put(normalize(channel), sender);
    }

    /**
     * 按规则文件中 notification -> channel 的映射发送。
     * receivers 的 key 是渠道名（EMAIL/SMS/WECOM），值为收件地址。
     * 返回 {成功次数, 失败次数}。
     */
    public int[] dispatch(List<Notification> list, Map<String, String> receivers) {
        if (list == null) {
            throw new IllegalArgumentException("通知列表不能为空");
        }
        if (receivers == null) {
            throw new IllegalArgumentException("receivers 不能为空");
        }
        loadRules();
        int success = 0;
        int failure = 0;
        for (Notification notification : list) {
            if (notification == null) {
                failure++;
                System.out.println("[DISPATCH-FAIL] 通知对象为 null");
                continue;
            }
            String type = notification.getClass().getSimpleName();
            List<String> channels = rules.get(type);
            if (channels == null || channels.isEmpty()) {
                failure++;
                System.out.println("[NO-RULE] 通知类型没有渠道规则: " + type);
                continue;
            }
            for (String channel : channels) {
                MessageSender sender = senders.get(normalize(channel));
                if (sender == null) {
                    failure++;
                    System.out.println("[NO-SENDER] 渠道未注册: " + channel);
                    continue;
                }
                String to = receivers.get(normalize(channel));
                if (notification.send(sender, to)) {
                    success++;
                } else {
                    failure++;
                }
            }
        }
        return new int[]{success, failure};
    }

    /** 解析 data/notify-rules.csv，跳过空行与 # 注释行。 */
    public void loadRules() {
        rules.clear();
        try (BufferedReader reader = Files.newBufferedReader(ruleFile, StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (lineNo == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                String[] cols = trimmed.split(",", -1);
                if (cols.length < 2) {
                    throw new IllegalArgumentException("notify-rules.csv 第 " + lineNo
                            + " 行格式非法: " + line);
                }
                String type = cols[0].trim();
                String channel = normalize(cols[1]);
                if ("NOTIFICATION".equalsIgnoreCase(type) && "CHANNEL".equals(channel)) {
                    continue;
                }
                List<String> channels = rules.get(type);
                if (channels == null) {
                    channels = new ArrayList<String>();
                    rules.put(type, channels);
                }
                channels.add(channel);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("读取通知规则失败: " + ruleFile, e);
        }
    }

    public int ruleCount() {
        int count = 0;
        for (List<String> channels : rules.values()) {
            count += channels.size();
        }
        return count;
    }

    private static String normalize(String value) {
        return value == null ? "" : value.trim().toUpperCase(Locale.ROOT);
    }
}
