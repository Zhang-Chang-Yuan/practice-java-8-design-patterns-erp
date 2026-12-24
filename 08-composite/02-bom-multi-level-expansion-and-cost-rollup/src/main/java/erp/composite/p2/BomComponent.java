package erp.composite.p2;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/** BOM 组件（采购件与自制件的统一接口）。 */
public abstract class BomComponent {
    public abstract String code();

    public abstract BigDecimal unitCost();

    /** 默认总成本 = 单位成本 * 数量，四舍五入保留 2 位。 */
    public BigDecimal totalCost(BigDecimal qty) {
        if (qty == null || qty.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("qty 不能为空且不能为负数");
        }
        return unitCost().multiply(qty).setScale(2, RoundingMode.HALF_UP);
    }

    public abstract void explode(int level, BigDecimal parentQty, List<String> out);
}
