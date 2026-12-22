package erp.decorator.p3;

/**
 * 装饰器基类
 */
public abstract class AbstractStockDecorator implements StockQueryService {
    protected final StockQueryService delegate;

    protected AbstractStockDecorator(StockQueryService delegate) {
        // TODO: 拒绝 null
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int query(String item, String wh) {
        // TODO: 默认转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void deduct(String item, String wh, int qty) {
        // TODO: 默认转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
