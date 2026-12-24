package erp.proxy.p3;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/** 真实实现：构造时 sleep 2000ms 模拟慢初始化。 */
public class DbBigReport implements BigReport {
    private final List<String[]> data = new ArrayList<String[]>();
    private final AtomicInteger exportCalls = new AtomicInteger();

    public DbBigReport(int rowCount) {
        if (rowCount < 0) {
            throw new IllegalArgumentException("rowCount 不能为负数");
        }
        System.out.println("[DB] DbBigReport 开始初始化，模拟慢加载 2000ms...");
        try {
            Thread.sleep(2000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("DbBigReport 初始化被中断", e);
        }
        for (int i = 0; i < rowCount; i++) {
            String orderNo = "SO" + pad6(i + 1);
            String customer = "客户" + (i % 10 + 1);
            String amount = new BigDecimal(i + 1).multiply(new BigDecimal("10.50"))
                    .setScale(2).toPlainString();
            String date = "2026-12-" + (i % 28 + 1 < 10 ? "0" + (i % 28 + 1) : String.valueOf(i % 28 + 1));
            data.add(new String[]{orderNo, customer, amount, date});
        }
        System.out.println("[DB] DbBigReport 初始化完成，共 " + data.size() + " 行");
    }

    public List<String[]> rows(int offset, int limit) {
        if (offset < 0 || limit < 0) {
            throw new IllegalArgumentException("offset/limit 不能为负数");
        }
        if (offset >= data.size() || limit == 0) {
            return new ArrayList<String[]>();
        }
        int end = (int) Math.min((long) data.size(), (long) offset + (long) limit);
        return deepCopy(data.subList(offset, end));
    }

    public int totalRows() {
        return data.size();
    }

    public byte[] exportAll() {
        exportCalls.incrementAndGet();
        StringBuilder sb = new StringBuilder();
        sb.append("orderNo,customer,amount,date\n");
        for (String[] row : data) {
            sb.append(row[0]).append(',').append(row[1]).append(',')
                    .append(row[2]).append(',').append(row[3]).append('\n');
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    public int getExportCalls() {
        return exportCalls.get();
    }

    static List<String[]> deepCopy(List<String[]> source) {
        List<String[]> copy = new ArrayList<String[]>(source.size());
        for (String[] row : source) {
            copy.add(row == null ? null : row.clone());
        }
        return copy;
    }

    private static String pad6(int value) {
        String text = String.valueOf(value);
        StringBuilder sb = new StringBuilder();
        for (int i = text.length(); i < 6; i++) {
            sb.append('0');
        }
        return sb.append(text).toString();
    }
}
