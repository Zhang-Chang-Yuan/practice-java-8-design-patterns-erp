package erp.bridge.p3;

/**
 * 标签打印机
 */
public class ZplLabelPrinter implements Printer {
    public boolean support(String paperType) {
        // TODO: 只支持 LABEL_100x150
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void print(String content) {
        // TODO: 打印 [ZPL] 前缀
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 返回 标签机
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
