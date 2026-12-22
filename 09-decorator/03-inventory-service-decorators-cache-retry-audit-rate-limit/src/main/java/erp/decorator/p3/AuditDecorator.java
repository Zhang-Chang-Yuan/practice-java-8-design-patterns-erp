package erp.decorator.p3;

/**
 * 审计装饰器
 */
public class AuditDecorator extends AbstractStockDecorator {
    private final String operator;

    public AuditDecorator(StockQueryService delegate, String operator) {
        super(delegate);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int query(String item, String wh) {
        // TODO: 记录操作人/参数/耗时/结果
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void deduct(String item, String wh, int qty) {
        // TODO: 同上
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
