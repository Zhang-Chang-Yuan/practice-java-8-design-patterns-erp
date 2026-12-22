package erp.bridge.p3;

/**
 * 单据抽象（持有纸张类型）
 */
public abstract class Document {
    /** TODO: 该单据需要的纸张 */
    public abstract String paperType();

    /** TODO: 生成打印内容 */
    public abstract String buildContent();

    public void printTo(Printer printer) {
        // TODO: 先校验 support，不支持抛 UnsupportedOperationException；支持则打印单据名 + 内容
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
