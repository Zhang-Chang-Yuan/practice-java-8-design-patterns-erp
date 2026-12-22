package erp.composite.p2;

import java.util.*;
import java.math.BigDecimal;

/**
 * 采购件（叶子）
 */
public class Material extends BomComponent {
    private final String code;
    private final String name;
    private final BigDecimal price;

    public Material(String code, String name, BigDecimal price) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String code() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal unitCost() {
        // TODO: 返回 price
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void explode(int level, BigDecimal parentQty, List<String> out) {
        // TODO: 按 level 缩进，输出 code x 累乘数量
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
