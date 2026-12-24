package erp.decorator.p3;

/** 库存服务统一组件接口。 */
public interface StockQueryService {
    int query(String item, String wh);

    void deduct(String item, String wh, int qty);
}
