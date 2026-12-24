package erp.decorator.p2;

/** 报表导出组件接口。 */
public interface ReportExporter {
    byte[] export(ReportData data);

    String describe();
}
