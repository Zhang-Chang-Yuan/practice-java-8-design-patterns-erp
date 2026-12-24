package erp.proxy.p3;

import java.util.List;

/** 大报表接口。 */
public interface BigReport {
    List<String[]> rows(int offset, int limit);

    int totalRows();

    byte[] exportAll();
}
