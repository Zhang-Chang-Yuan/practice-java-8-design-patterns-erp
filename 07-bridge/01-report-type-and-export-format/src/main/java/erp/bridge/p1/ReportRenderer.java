package erp.bridge.p1;

import java.util.*;

/**
 * 输出格式实现化接口
 */
public interface ReportRenderer {
    /** TODO: 把标题与行数据渲染成字符串 */
    String render(String title, List<String[]> rows);

    /** TODO: 格式名 */
    String format();
}
