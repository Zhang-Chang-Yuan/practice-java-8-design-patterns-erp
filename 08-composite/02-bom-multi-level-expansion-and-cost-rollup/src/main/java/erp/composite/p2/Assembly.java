package erp.composite.p2;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 自制件（容器）。 */
public class Assembly extends BomComponent {
    private final String code;
    private final String name;
    private final BigDecimal laborCost;
    private final Map<BomComponent, BigDecimal> children =
            new LinkedHashMap<BomComponent, BigDecimal>();

    public Assembly(String code, String name, BigDecimal laborCost) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code 不能为空");
        }
        if (laborCost == null || laborCost.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("laborCost 不能为空且不能为负数");
        }
        this.code = code.trim();
        this.name = name == null ? "" : name.trim();
        this.laborCost = laborCost;
    }

    public String code() {
        return code;
    }

    public String getName() {
        return name;
    }

    public BigDecimal laborCost() {
        return laborCost;
    }

    public void add(BomComponent child, BigDecimal qty) {
        if (child == null) {
            throw new IllegalArgumentException("child 不能为空");
        }
        if (child == this) {
            throw new IllegalArgumentException("自制件不能添加自己为子件");
        }
        if (qty == null || qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("子件用量 qty 必须大于 0，实际=" + qty);
        }
        if (children.containsKey(child)) {
            throw new IllegalArgumentException("不能重复添加同一个子件: " + child.code());
        }
        children.put(child, qty);
    }

    /** 单位成本 = Σ(子件单位成本 * 用量) + 人工费，保留 2 位。 */
    public BigDecimal unitCost() {
        BigDecimal total = laborCost;
        for (Map.Entry<BomComponent, BigDecimal> entry : children.entrySet()) {
            total = total.add(entry.getKey().unitCost().multiply(entry.getValue()));
        }
        return total.setScale(2, RoundingMode.HALF_UP);
    }

    public void explode(int level, BigDecimal parentQty, List<String> out) {
        if (parentQty == null || parentQty.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("parentQty 非法");
        }
        if (out == null) {
            throw new IllegalArgumentException("out 不能为空");
        }
        out.add(Material.indent(level) + code + " x" + Material.formatQty(parentQty));
        for (Map.Entry<BomComponent, BigDecimal> entry : children.entrySet()) {
            BigDecimal childQty = parentQty.multiply(entry.getValue());
            entry.getKey().explode(level + 1, childQty, out);
        }
    }
}
