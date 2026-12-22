package erp.decorator.p2;

/**
 * 基础导出（纯文本）
 */
public class PlainTextExporter implements ReportExporter {
    public byte[] export(ReportData data) {
        // TODO: 标题 + 每行用逗号拼接，UTF-8
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String describe() {
        // TODO: 返回 Plain
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
