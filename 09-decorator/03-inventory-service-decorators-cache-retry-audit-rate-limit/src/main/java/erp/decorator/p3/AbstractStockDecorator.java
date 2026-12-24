package erp.decorator.p3;

/** 库存服务装饰器基类。 */
public abstract class AbstractStockDecorator implements StockQueryService {
    protected final StockQueryService delegate;

    protected AbstractStockDecorator(StockQueryService delegate) {
        if (delegate == null) {
            throw new IllegalArgumentException("delegate 不能为空");
        }
        this.delegate = delegate;
    }

    public int query(String item, String wh) {
        return delegate.query(item, wh);
    }

    public void deduct(String item, String wh, int qty) {
        delegate.deduct(item, wh, qty);
    }
}
