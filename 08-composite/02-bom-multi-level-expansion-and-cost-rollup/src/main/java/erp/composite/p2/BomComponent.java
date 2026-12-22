package erp.composite.p2;

import java.util.*;
import java.math.BigDecimal;

/**
 * BOM 组件（采购件与自制件的统一接口）
 */
public abstract class BomComponent {
    /** TODO: 物料编码 */
    public abstract String code();

    /** TODO: 单位成本 */
    public abstract BigDecimal unitCost();

    public BigDecimal totalCost(BigDecimal qty) {
        // TODO: 默认实现 = unitCost × qty，保留 2 位
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 展开清单 */
    public abstract void explode(int level, BigDecimal parentQty, List<String> out);
}
