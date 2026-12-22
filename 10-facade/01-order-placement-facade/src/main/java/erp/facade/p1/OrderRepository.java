package erp.facade.p1;

import java.math.BigDecimal;

/**
 * 订单存储（子系统）
 */
public class OrderRepository {
    public String save(String customer, String item, int qty, BigDecimal amount) {
        // TODO: 生成订单号并返回；可模拟 5% 落单失败
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
