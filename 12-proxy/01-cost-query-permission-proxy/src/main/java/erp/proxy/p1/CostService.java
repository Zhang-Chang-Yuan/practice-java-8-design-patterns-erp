package erp.proxy.p1;

import java.math.BigDecimal;

/**
 * 成本查询接口
 */
public interface CostService {
    /** TODO: 查询成本 */
    BigDecimal queryCost(String item);

    /** TODO: 查询毛利率 */
    BigDecimal queryMargin(String item);
}
