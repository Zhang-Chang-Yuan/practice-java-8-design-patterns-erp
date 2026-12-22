package erp.singleton.p3;

import java.io.*;
import java.nio.file.*;

/**
 * 枚举实现的审计日志单例（天然防反射、防序列化破坏）
 */
public class AuditLogger {
    private final Path logFile = Paths.get("data/audit.log");
    private final Object lock = new Object();

    public void log(String user, String action) {
        // TODO: 追加一行 时间|用户|动作，写入要串行且立即 flush
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
