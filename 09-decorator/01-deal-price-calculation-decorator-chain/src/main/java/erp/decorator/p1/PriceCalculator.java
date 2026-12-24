package erp.decorator.p1;

import java.math.BigDecimal;

/** 价格计算组件接口。 */
public interface PriceCalculator {
    BigDecimal calc(OrderContext ctx);

    String describe();
}
