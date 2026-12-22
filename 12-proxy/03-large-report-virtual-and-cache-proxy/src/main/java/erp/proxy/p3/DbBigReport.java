package erp.proxy.p3;

import java.util.*;

/**
 * 真实实现（慢初始化）
 */
public class DbBigReport implements BigReport {
    private List<String[]> data;

    public DbBigReport(int rowCount) {
        // TODO: sleep 2000ms 后生成 rowCount 行假数据（列：单号/客户/金额/日期）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String[]> rows(int offset, int limit) {
        // TODO: 越界要安全处理
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int totalRows() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public byte[] exportAll() {
        // TODO: 全部行拼成 CSV 字节
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
