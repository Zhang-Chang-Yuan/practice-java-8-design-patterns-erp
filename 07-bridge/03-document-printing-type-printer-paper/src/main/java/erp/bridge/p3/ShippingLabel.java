package erp.bridge.p3;

/**
 * 快递面单（100×150 标签）
 */
public class ShippingLabel extends Document {
    public String paperType() {
        // TODO: 返回 PaperType.LABEL_100x150
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String buildContent() {
        // TODO: 返回 ZPL 风格指令（^XA...^XZ）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
