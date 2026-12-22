package erp.decorator.p2;

/**
 * 导出组件
 */
public interface ReportExporter {
    /** TODO: 导出字节 */
    byte[] export(ReportData data);

    /** TODO: 链路描述 */
    String describe();
}
