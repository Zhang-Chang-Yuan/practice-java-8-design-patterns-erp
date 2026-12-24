package erp.command.p3;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Saga 执行器：顺序执行、失败逆序补偿、日志落盘与断点续跑。 */
public class SagaExecutor {
    private static final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS");

    private final List<CompensableCommand> steps = new ArrayList<CompensableCommand>();
    private final Path dir = Paths.get("out");

    public SagaExecutor add(CompensableCommand cmd) {
        if (cmd == null) {
            throw new IllegalArgumentException("cmd 不能为空");
        }
        steps.add(cmd);
        return this;
    }

    public boolean run(String sagaId) {
        if (sagaId == null || sagaId.trim().isEmpty()) {
            return false;
        }
        try {
            Path parent = logFile(sagaId).toAbsolutePath().getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            // 新一轮执行重新开始写该 saga 的日志
            Files.write(logFile(sagaId), new byte[0],
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            return false;
        }

        for (int i = 0; i < steps.size(); i++) {
            CompensableCommand cmd = steps.get(i);
            int seq = i + 1;
            log(sagaId, seq, cmd.id(), "PENDING");
            try {
                cmd.execute();
                log(sagaId, seq, cmd.id(), "DONE");
            } catch (RuntimeException e) {
                log(sagaId, seq, cmd.id(), "FAILED");
                // 逆序补偿已成功的步骤；单个补偿失败只记录、不中断后续补偿
                for (int j = i - 1; j >= 0; j--) {
                    CompensableCommand previous = steps.get(j);
                    try {
                        previous.compensate();
                        log(sagaId, j + 1, previous.id(), "COMPENSATED");
                    } catch (RuntimeException compensationError) {
                        log(sagaId, j + 1, previous.id(), "COMPENSATE_FAILED");
                    }
                }
                return false;
            }
        }
        return true;
    }

    /**
     * 读取日志，对状态为 DONE 且尚未 COMPENSATED 的步骤按序号逆序补偿；
     * 已 COMPENSATED 的步骤跳过，PENDING/FAILED 步骤不补偿。
     */
    public boolean resume(String sagaId) {
        if (sagaId == null || sagaId.trim().isEmpty()) {
            return false;
        }
        List<String> lines;
        try {
            lines = readLog(sagaId);
        } catch (RuntimeException e) {
            return false;
        }
        if (lines.isEmpty()) {
            return false;
        }

        Map<String, CompensableCommand> byId = new HashMap<String, CompensableCommand>();
        for (CompensableCommand step : steps) {
            byId.put(step.id(), step);
        }
        Map<Integer, String> idBySeq = new HashMap<Integer, String>();
        Set<Integer> doneSeqs = new HashSet<Integer>();
        Set<Integer> compensatedSeqs = new HashSet<Integer>();

        for (String line : lines) {
            String[] parts = line.split("\\|", -1);
            if (parts.length != 4) {
                return false;
            }
            int seq;
            try {
                seq = Integer.parseInt(parts[0].trim());
            } catch (NumberFormatException e) {
                return false;
            }
            String cmdId = parts[1].trim();
            String status = parts[2].trim();
            idBySeq.put(Integer.valueOf(seq), cmdId);
            if ("DONE".equals(status)) {
                doneSeqs.add(Integer.valueOf(seq));
            }
            if ("COMPENSATED".equals(status)) {
                compensatedSeqs.add(Integer.valueOf(seq));
            }
        }

        List<Integer> targets = new ArrayList<Integer>();
        for (Integer seq : doneSeqs) {
            if (!compensatedSeqs.contains(seq)) {
                targets.add(seq);
            }
        }
        Collections.sort(targets, Collections.reverseOrder());

        boolean allOk = true;
        for (Integer seq : targets) {
            String cmdId = idBySeq.get(seq);
            CompensableCommand cmd = byId.get(cmdId);
            if (cmd == null) {
                allOk = false;
                continue;
            }
            try {
                cmd.compensate();
                log(sagaId, seq.intValue(), cmdId, "COMPENSATED");
            } catch (RuntimeException e) {
                log(sagaId, seq.intValue(), cmdId, "COMPENSATE_FAILED");
                allOk = false;
            }
        }
        return allOk;
    }

    public List<String> readLog(String sagaId) {
        Path file = logFile(sagaId);
        if (!Files.exists(file)) {
            return Collections.emptyList();
        }
        try {
            return Collections.unmodifiableList(
                    Files.readAllLines(file, StandardCharsets.UTF_8));
        } catch (IOException e) {
            throw new UncheckedIOException("读取 Saga 日志失败: " + file, e);
        }
    }

    private void log(String sagaId, int seq, String cmdId, String status) {
        Path file = logFile(sagaId);
        String line = seq + "|" + cmdId + "|" + status + "|"
                + LocalDateTime.now().format(TIME_FORMAT) + "\n";
        try {
            Path parent = file.toAbsolutePath().getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            // 每行独立 write + 关闭文件，确保进程崩溃前已 flush
            Files.write(file, line.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException("写 Saga 日志失败: " + file, e);
        }
    }

    private Path logFile(String sagaId) {
        return dir.resolve("saga-" + sagaId + ".log");
    }
}
