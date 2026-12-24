package erp.adapter.p1;

import java.math.BigDecimal;

/** 业务层期望的统一库存接口。 */
public interface StockService {
    /** 扣减库存，成功返回 true。 */
    boolean deduct(String item, BigDecimal qty, String wh);

    /** 查询可用库存。 */
    BigDecimal available(String item, String wh);
}
