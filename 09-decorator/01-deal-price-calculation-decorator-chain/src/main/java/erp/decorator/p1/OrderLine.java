package erp.decorator.p1;

import java.math.BigDecimal;

/**
 * 订单行
 */
public class OrderLine {
    private String itemCode;
    private BigDecimal qty;
    private BigDecimal price;

    public OrderLine(String itemCode, BigDecimal qty, BigDecimal price) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal amount() {
        // TODO: qty × price 保留 2 位
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getAmount() {
        // TODO: 同上，便于调用
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
