package erp.builder.p3;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 月结上下文，记录账期、公司、是否演练与执行日志。 */
public class MonthEndContext {
    private static final DateTimeFormatter TS =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");

    private final YearMonth period;
    private final String companyCode;
    private final boolean dryRun;
    private final List<String> logs = new ArrayList<String>();

    public MonthEndContext(YearMonth period, String companyCode, boolean dryRun) {
        if (period == null) {
            throw new IllegalArgumentException("period 不能为空");
        }
        if (companyCode == null || companyCode.trim().isEmpty()) {
            throw new IllegalArgumentException("companyCode 不能为空");
        }
        this.period = period;
        this.companyCode = companyCode.trim();
        this.dryRun = dryRun;
    }

    public synchronized void log(String msg) {
        logs.add(LocalDateTime.now().format(TS) + " | " + msg);
    }

    public YearMonth getPeriod() {
        return period;
    }

    public String getCompanyCode() {
        return companyCode;
    }

    public boolean isDryRun() {
        return dryRun;
    }

    public synchronized List<String> getLogs() {
        return Collections.unmodifiableList(new ArrayList<String>(logs));
    }
}
