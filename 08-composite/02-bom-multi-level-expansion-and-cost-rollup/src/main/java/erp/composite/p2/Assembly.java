package erp.composite.p2;

import java.util.*;
import java.math.BigDecimal;

/**
 * 自制件（容器）
 */
public class Assembly extends BomComponent {
    private final String code;
    private final String name;
    private final BigDecimal laborCost;
    private final Map<BomComponent, BigDecimal> children = new LinkedHashMap<BomComponent, BigDecimal>();

    public Assembly(String code, String name, BigDecimal laborCost) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String code() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal laborCost() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void add(BomComponent child, BigDecimal qty) {
        // TODO: 拒绝 null 与 qty<=0
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal unitCost() {
        // TODO: Σ(child.unitCost × qty) + laborCost，保留 2 位
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void explode(int level, BigDecimal parentQty, List<String> out) {
        // TODO: 先输出自己，再递归子件
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
