package erp.decorator.p3;

/**
 * 库存服务组件
 */
public interface StockQueryService {
    /** TODO: 查询库存 */
    int query(String item, String wh);

    /** TODO: 扣减库存 */
    void deduct(String item, String wh, int qty);
}
