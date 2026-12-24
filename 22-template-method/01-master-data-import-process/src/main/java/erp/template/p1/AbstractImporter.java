package erp.template.p1;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** 导入模板：read -> validate -> convert -> persist 固定流程。 */
public abstract class AbstractImporter {
    /**
     * 固定五步模板：读取、逐行校验、转换、写入、出报告。
     * 异常语义：任意步骤抛异常都返回 failedStep，不向调用方抛出；
     * 已写入的数据不回滚（本题无事务，导入场景以批量吞吐优先，失败明细供人工重跑）。
     */
    public final ImportResult importFile(Path file) {
        long start = System.currentTimeMillis();
        ImportResult result = new ImportResult();
        String currentStep = "read";
        try {
            List<String[]> rows = read(file);
            currentStep = "validate";
            List<String[]> validRows = new ArrayList<String[]>();
            boolean stopped = false;
            for (int i = 0; i < rows.size(); i++) {
                String[] row = rows.get(i);
                List<String> rowErrors = new ArrayList<String>();
                int errorCount = validate(row, i + 2, rowErrors);
                if (errorCount > 0 || !rowErrors.isEmpty()) {
                    result.addError(i + 2, join(rowErrors));
                    if (!skipInvalidRows()) {
                        // 不跳过脏数据：当前批按失败处理并停止后续行校验；
                        // 前面已通过的批次仍继续转换/写入（无事务回滚的取舍）。
                        result.setFailedStep("validate");
                        stopped = true;
                        break;
                    }
                } else {
                    validRows.add(row);
                }
            }
            currentStep = "convert";
            List<String> converted = new ArrayList<String>();
            for (String[] row : validRows) {
                converted.add(convert(row));
            }
            currentStep = "persist";
            persist(converted);
            for (int i = 0; i < validRows.size(); i++) {
                result.incSuccess();
            }
            if (stopped) {
                result.setFailureMessage("存在非法行，批量校验失败（未跳过脏数据）");
            }
        } catch (IOException e) {
            result.setFailedStep("read");
            result.setFailureMessage(e.getClass().getSimpleName() + ": " + e.getMessage());
        } catch (RuntimeException e) {
            result.setFailedStep(currentStep);
            result.setFailureMessage(e.getClass().getSimpleName() + ": " + e.getMessage());
        } finally {
            result.setCostMs(System.currentTimeMillis() - start);
        }
        return result;
    }

    protected abstract List<String[]> read(Path file) throws IOException;

    protected abstract int validate(String[] row, int lineNo, List<String> errors);

    protected abstract String convert(String[] row);

    protected abstract void persist(List<String> converted);

    /** 钩子：脏数据是跳过还是整批失败，默认 false。 */
    protected boolean skipInvalidRows() {
        return false;
    }

    /** 公共 CSV 读取：UTF-8、跳过表头/空行、split(",", -1) 保留空列。 */
    protected List<String[]> readCsv(Path file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("file 不能为空");
        }
        List<String[]> rows = new ArrayList<String[]>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            int lineNo = 0;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (lineNo == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                if (lineNo == 1 || line.trim().isEmpty()) {
                    continue; // 跳过表头与空行
                }
                String[] parts = line.split(",", -1);
                for (int i = 0; i < parts.length; i++) {
                    parts[i] = parts[i].trim();
                }
                rows.add(parts);
            }
        }
        return rows;
    }

    private static String join(List<String> errors) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < errors.size(); i++) {
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(errors.get(i));
        }
        return sb.toString();
    }
}
