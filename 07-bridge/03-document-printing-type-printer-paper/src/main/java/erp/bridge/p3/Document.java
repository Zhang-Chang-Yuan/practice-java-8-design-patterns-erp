package erp.bridge.p3;

/** 单据抽象（抽象化角色）。 */
public abstract class Document {
    public abstract String paperType();

    public abstract String buildContent();

    /** 单据业务名称，用于打印输出与错误信息。 */
    public abstract String documentName();

    /**
     * 先校验打印机是否支持该纸张，再输出单据名 + 内容。
     * 不支持的组合在抽象层显式拒绝，消息包含单据名与打印机名。
     */
    public void printTo(Printer printer) {
        if (printer == null) {
            throw new IllegalArgumentException("Printer 不能为空");
        }
        String paper = paperType();
        if (!PaperType.isValid(paper)) {
            throw new IllegalStateException("单据 [" + documentName() + "] 使用了未知纸张: " + paper);
        }
        if (!printer.support(paper)) {
            throw new UnsupportedOperationException("单据 [" + documentName()
                    + "] 不支持打印机 [" + printer.name() + "]，纸张=" + paper);
        }
        printer.print(documentName() + " [" + paper + "]\n" + buildContent());
    }
}
