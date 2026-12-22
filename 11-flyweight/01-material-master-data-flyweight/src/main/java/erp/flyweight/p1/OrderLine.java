package erp.flyweight.p1;

import java.math.BigDecimal;

/**
 * 订单行（外在状态 + 享元引用）
 */
public class OrderLine {
    private final int lineNo;
    private final MaterialFlyweight material;
    private final BigDecimal qty;
    private final BigDecimal price;

    public OrderLine(int lineNo, MaterialFlyweight material, BigDecimal qty, BigDecimal price) {
        // TODO: material 为 null 抛 IllegalArgumentException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal amount() {
        // TODO: qty × price，税率从 material 取
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
