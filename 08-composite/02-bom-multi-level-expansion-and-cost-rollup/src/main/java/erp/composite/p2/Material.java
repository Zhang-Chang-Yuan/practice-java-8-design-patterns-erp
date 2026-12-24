package erp.composite.p2;

import java.math.BigDecimal;
import java.util.List;

/** 采购件（叶子）。 */
public class Material extends BomComponent {
    private final String code;
    private final String name;
    private final BigDecimal price;

    public Material(String code, String name, BigDecimal price) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code 不能为空");
        }
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("price 不能为空且不能为负数");
        }
        this.code = code.trim();
        this.name = name == null ? "" : name.trim();
        this.price = price;
    }

    public String code() {
        return code;
    }

    public String getName() {
        return name;
    }

    public BigDecimal unitCost() {
        return price;
    }

    public void explode(int level, BigDecimal parentQty, List<String> out) {
        if (parentQty == null || parentQty.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("parentQty 非法");
        }
        if (out == null) {
            throw new IllegalArgumentException("out 不能为空");
        }
        out.add(indent(level) + code + " x" + formatQty(parentQty));
    }

    static String indent(int level) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < level; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }

    static String formatQty(BigDecimal qty) {
        if (qty.compareTo(BigDecimal.ZERO) == 0) {
            return "0";
        }
        return qty.stripTrailingZeros().toPlainString();
    }
}
