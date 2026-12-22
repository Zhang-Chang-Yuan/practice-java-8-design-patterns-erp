package erp.adapter.p1;

import java.math.BigDecimal;

/**
 * 业务层期望的库存接口
 */
public interface StockService {
    /** TODO: 扣减库存 */
    boolean deduct(String item, BigDecimal qty, String wh);

    /** TODO: 可用库存 */
    BigDecimal available(String item, String wh);
}
