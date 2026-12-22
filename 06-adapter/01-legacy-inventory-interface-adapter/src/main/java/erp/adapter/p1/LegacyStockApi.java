package erp.adapter.p1;

/**
 * 老库存接口（第三方，不能改）
 */
public class LegacyStockApi {
    public int updateStock(String wh, String item, int delta) {
        // TODO: 模拟实现：库存不足返回 2，参数为空返回 1，正常扣减并返回 0
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int queryStock(String wh, String item) {
        // TODO: 返回当前库存，物料不存在抛 LegacyException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
