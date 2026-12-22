package erp.proxy.p2;

import java.lang.reflect.*;
import java.util.*;
import java.util.function.*;

/**
 * 第二个被代理的接口（用于验证通用性）
 */
public interface ReportService {
    /** TODO: 生成报表 */
    String buildReport(String period);

    /** TODO: 刷新缓存 */
    void refresh();
}
