package erp.proxy.p3;

import java.util.*;

/**
 * 大报表接口
 */
public interface BigReport {
    /** TODO: 分页取行 */
    List<String[]> rows(int offset, int limit);

    /** TODO: 总行数 */
    int totalRows();

    /** TODO: 全量导出 */
    byte[] exportAll();
}
