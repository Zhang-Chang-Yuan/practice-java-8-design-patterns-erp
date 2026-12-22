package erp.decorator.p1;

import java.math.BigDecimal;

/**
 * 价格计算组件
 */
public interface PriceCalculator {
    /** TODO: 计算金额 */
    BigDecimal calc(OrderContext ctx);

    /** TODO: 描述计算链 */
    String describe();
}
