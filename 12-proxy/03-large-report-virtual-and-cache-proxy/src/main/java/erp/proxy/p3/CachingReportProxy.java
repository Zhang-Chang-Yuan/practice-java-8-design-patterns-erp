package erp.proxy.p3;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/** 缓存代理：缓存 rows(offset,limit) 并返回深拷贝；exportAll 不缓存。 */
public class CachingReportProxy implements BigReport {
    private final BigReport target;
    private final Map<String, List<String[]>> cache = new HashMap<String, List<String[]>>();
    private int hit;
    private int miss;

    public CachingReportProxy(BigReport target) {
        if (target == null) {
            throw new IllegalArgumentException("target 不能为空");
        }
        this.target = target;
    }

    public synchronized List<String[]> rows(int offset, int limit) {
        if (offset < 0 || limit < 0) {
            throw new IllegalArgumentException("offset/limit 不能为负数");
        }
        String key = offset + ":" + limit;
        List<String[]> cached = cache.get(key);
        if (cached != null) {
            hit++;
            return DbBigReport.deepCopy(cached);
        }
        miss++;
        List<String[]> loaded = target.rows(offset, limit);
        if (loaded == null) {
            throw new IllegalStateException("target.rows 返回了 null");
        }
        List<String[]> stored = DbBigReport.deepCopy(loaded);
        cache.put(key, stored);
        return DbBigReport.deepCopy(stored);
    }

    public int totalRows() {
        return target.totalRows();
    }

    /** 大对象只导出一次，不缓存，避免 300MB 字节数组常驻内存。 */
    public byte[] exportAll() {
        return target.exportAll();
    }

    public synchronized String stats() {
        int total = hit + miss;
        double rate = total == 0 ? 0.0 : (double) hit / (double) total;
        return "hit=" + hit + ", miss=" + miss + ", hitRate="
                + String.format(Locale.ROOT, "%.2f", rate);
    }
}
