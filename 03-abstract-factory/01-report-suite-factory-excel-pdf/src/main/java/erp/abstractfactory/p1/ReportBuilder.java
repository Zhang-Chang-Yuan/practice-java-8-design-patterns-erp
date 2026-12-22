package erp.abstractfactory.p1;

/**
 * 报表构建客户端（只依赖抽象）
 */
public class ReportBuilder {
    public ReportBuilder(ReportSuiteFactory factory) {
        // TODO: 注入工厂，保存到字段
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String build(String title, String[][] data, int[] series) {
        // TODO: 用同一族产品依次渲染，返回拼好的文本；内部不许 new 具体产品
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String suiteName() {
        // TODO: 转发给工厂
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
