package erp.proxy.p1;

import java.math.BigDecimal;

/** 成本查询接口。 */
public interface CostService {
    BigDecimal queryCost(String item);

    BigDecimal queryMargin(String item);
}
