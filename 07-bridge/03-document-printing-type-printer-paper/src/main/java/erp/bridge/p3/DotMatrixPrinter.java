package erp.bridge.p3;

/**
 * 针式打印机
 */
public class DotMatrixPrinter implements Printer {
    public boolean support(String paperType) {
        // TODO: 只支持 A4_MULTI
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void print(String content) {
        // TODO: 打印 [DOT-MATRIX] 前缀
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 返回 针式打印机
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
