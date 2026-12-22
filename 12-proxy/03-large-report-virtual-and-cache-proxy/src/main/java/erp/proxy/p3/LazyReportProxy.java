package erp.proxy.p3;

import java.util.*;
import java.util.function.*;

/**
 * 虚拟代理（懒加载）
 */
public class LazyReportProxy implements BigReport {
    private final Supplier<BigReport> supplier;
    private BigReport real;
    private long initMs = -1;

    public LazyReportProxy(Supplier<BigReport> supplier) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String[]> rows(int offset, int limit) {
        // TODO: 首次调用才 getReal()，并打印初始化耗时
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int totalRows() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public byte[] exportAll() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private BigReport getReal() {
        // TODO: 双重检查，只初始化一次
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
