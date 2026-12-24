package erp.proxy.p3;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/** 虚拟代理：第一次调用任何方法时才初始化真实对象。 */
public class LazyReportProxy implements BigReport {
    private final Supplier<BigReport> supplier;
    private final Object lock = new Object();
    private volatile BigReport real;
    private volatile long initMs = -1L;

    public LazyReportProxy(Supplier<BigReport> supplier) {
        if (supplier == null) {
            throw new IllegalArgumentException("supplier 不能为空");
        }
        this.supplier = supplier;
    }

    public List<String[]> rows(int offset, int limit) {
        return getReal().rows(offset, limit);
    }

    public int totalRows() {
        return getReal().totalRows();
    }

    public byte[] exportAll() {
        return getReal().exportAll();
    }

    public boolean isInitialized() {
        return real != null;
    }

    public long getInitMs() {
        return initMs;
    }

    private BigReport getReal() {
        BigReport local = real;
        if (local == null) {
            synchronized (lock) {
                local = real;
                if (local == null) {
                    long start = System.nanoTime();
                    local = supplier.get();
                    if (local == null) {
                        throw new IllegalStateException("Supplier 返回了 null BigReport");
                    }
                    initMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
                    real = local;
                    System.out.println("[LAZY] 第一次访问触发了真实对象初始化，耗时=" + initMs + " ms");
                }
            }
        }
        return local;
    }
}
