package erp.singleton.p3;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 枚举实现的审计日志单例。
 *
 * <p>枚举单例天然防反射、防反序列化重复创建；所有写操作在同一把锁内完成，
 * 每次追加一行并立即关闭文件，保证多线程下不出现半行交错。生产环境不应
 * 提供 resetForTest() 这类清空共享日志的操作。</p>
 */
public enum AuditLogger {
    INSTANCE;

    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    private final Path logFile = Paths.get("data/audit.log");
    private final Object writeLock = new Object();

    /**
     * 追加一行“时间|用户|动作”。用户/动作中的换行会被替换为空格，避免破坏日志行结构。
     */
    public void log(String user, String action) {
        if (user == null || user.trim().isEmpty()) {
            throw new IllegalArgumentException("审计用户不能为空");
        }
        if (action == null || action.trim().isEmpty()) {
            throw new IllegalArgumentException("审计动作不能为空");
        }
        String line = LocalDateTime.now().format(TIME_FORMAT)
                + "|" + sanitize(user)
                + "|" + sanitize(action) + "\n";
        synchronized (writeLock) {
            try {
                Path parent = logFile.toAbsolutePath().getParent();
                if (parent != null) {
                    Files.createDirectories(parent);
                }
                Files.write(logFile, line.getBytes(StandardCharsets.UTF_8),
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (IOException e) {
                throw new UncheckedIOException("写入审计日志失败: " + logFile, e);
            }
        }
    }

    /**
     * 仅供测试清空日志文件；生产环境禁止调用。
     */
    public void resetForTest() {
        synchronized (writeLock) {
            try {
                Files.deleteIfExists(logFile);
            } catch (IOException e) {
                throw new UncheckedIOException("清理审计日志失败: " + logFile, e);
            }
        }
    }

    public Path logFile() {
        return logFile;
    }

    private static String sanitize(String value) {
        return value.replace('\r', ' ').replace('\n', ' ').trim();
    }
}
