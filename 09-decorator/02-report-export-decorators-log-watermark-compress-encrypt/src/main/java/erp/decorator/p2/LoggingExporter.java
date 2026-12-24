package erp.decorator.p2;

import java.util.concurrent.TimeUnit;

/** 日志装饰器：记录 delegate 实际返回的字节数与耗时。 */
public class LoggingExporter extends AbstractExporterDecorator {
    private int lastBytes = -1;

    public LoggingExporter(ReportExporter delegate) {
        super(delegate);
    }

    public byte[] export(ReportData data) {
        long start = System.nanoTime();
        byte[] result = delegate.export(data);
        long elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
        this.lastBytes = result.length;
        System.out.println("[LOG] " + delegate.describe() + " 返回字节数=" + result.length
                + "，耗时=" + elapsedMs + " ms");
        return result;
    }

    public String describe() {
        return delegate.describe() + " -> Log";
    }

    public int getLastBytes() {
        return lastBytes;
    }
}
