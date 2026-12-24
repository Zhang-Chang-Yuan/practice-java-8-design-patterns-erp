package erp.bridge.p1;

import java.util.List;

/** 输出格式实现化接口。 */
public interface ReportRenderer {
    String render(String title, List<String[]> rows);

    String format();
}
