package erp.proxy.p3;

import java.util.*;

/**
 * 缓存代理
 */
public class CachingReportProxy implements BigReport {
    private final BigReport target;
    private final Map<String, List<String[]>> cache = new HashMap<String, List<String[]>>();
    private int hit;
    private int miss;

    public CachingReportProxy(BigReport target) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String[]> rows(int offset, int limit) {
        // TODO: key 用 offset+/':/'+limit，命中返回副本
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int totalRows() {
        // TODO: 直接转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public byte[] exportAll() {
        // TODO: 不缓存，直接转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String stats() {
        // TODO: 返回命中率
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
