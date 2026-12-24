package erp.singleton.p2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;

/**
 * 负责序号的磁盘读写。保存时先写同目录临时文件再原子 move，避免写一半或内容截断。
 */
public class SequenceStore {
    private static final Path DEFAULT_FILE = Paths.get("data/sequence.properties");

    private final Path file;

    public SequenceStore() {
        this(DEFAULT_FILE);
    }

    public SequenceStore(Path file) {
        this.file = Objects.requireNonNull(file, "file 不能为空");
    }

    /**
     * 读取 sequence.properties；文件不存在返回空 Map。
     * 文件内容格式为 key=value，key 为“前缀+yyyyMMdd”，value 为已使用的最大序号。
     */
    public Map<String, Integer> load() {
        Map<String, Integer> result = new HashMap<String, Integer>();
        if (!Files.exists(file)) {
            return result;
        }

        Properties properties = new Properties();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            properties.load(reader);
        } catch (IOException e) {
            throw new UncheckedIOException("读取序号文件失败: " + file, e);
        }

        for (String key : properties.stringPropertyNames()) {
            String raw = properties.getProperty(key);
            try {
                result.put(key, Integer.valueOf(raw.trim()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                        "序号文件 [" + file + "] 中 key [" + key + "] 的值 [" + raw + "] 不是合法整数", e);
            }
        }
        return result;
    }

    /**
     * 原子写盘：先写同目录临时文件，再 move 覆盖正式文件。
     */
    public void save(Map<String, Integer> snapshot) {
        Objects.requireNonNull(snapshot, "snapshot 不能为空");
        Path target = file.toAbsolutePath();
        Path parent = target.getParent();
        Path temp = null;
        try {
            if (parent != null) {
                Files.createDirectories(parent);
            }
            temp = Files.createTempFile(parent, "sequence-", ".tmp");

            List<String> keys = new ArrayList<String>(snapshot.keySet());
            Collections.sort(keys);
            List<String> lines = new ArrayList<String>();
            lines.add("# key = prefix + yyyyMMdd, value = used max sequence");
            for (String key : keys) {
                lines.add(key + "=" + snapshot.get(key));
            }
            Files.write(temp, lines, StandardCharsets.UTF_8);

            try {
                Files.move(temp, target, StandardCopyOption.ATOMIC_MOVE,
                        StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
            }
            temp = null;
        } catch (IOException e) {
            throw new UncheckedIOException("保存序号文件失败: " + file, e);
        } finally {
            if (temp != null) {
                try {
                    Files.deleteIfExists(temp);
                } catch (IOException ignored) {
                    // 清理临时文件失败不覆盖原始异常
                }
            }
        }
    }

    public Path file() {
        return file;
    }
}
