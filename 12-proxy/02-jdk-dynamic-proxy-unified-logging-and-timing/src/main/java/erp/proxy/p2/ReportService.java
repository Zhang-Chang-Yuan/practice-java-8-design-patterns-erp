package erp.proxy.p2;

/** 报表服务接口（用于验证动态代理通用性）。 */
public interface ReportService {
    String buildReport(String period);

    void refresh();
}
