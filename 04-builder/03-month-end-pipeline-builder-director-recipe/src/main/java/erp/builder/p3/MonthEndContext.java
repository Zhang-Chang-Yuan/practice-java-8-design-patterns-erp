package erp.builder.p3;

import java.util.*;
import java.time.*;

/**
 * 月结上下文
 */
public class MonthEndContext {
    private final YearMonth period;
    private final String companyCode;
    private final boolean dryRun;
    private final List<String> logs = new ArrayList<String>();

    public MonthEndContext(YearMonth period, String companyCode, boolean dryRun) {
        // TODO: 赋值
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void log(String msg) {
        // TODO: 带时间戳追加到 logs
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public YearMonth getPeriod() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isDryRun() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> getLogs() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
