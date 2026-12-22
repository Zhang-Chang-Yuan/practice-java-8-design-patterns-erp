package erp.prototype.p1;

import java.math.BigDecimal;

/**
 * 订单明细行（可克隆）
 */
public class OrderLine implements Cloneable {
    private String itemCode;
    private BigDecimal qty;
    private BigDecimal price;

    public OrderLine(String itemCode, BigDecimal qty, BigDecimal price) {
        // TODO: 赋值
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public OrderLine clone() {
        // TODO: 返回独立副本；BigDecimal 不可变可以不重新 new，但要注释说明
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setQty(BigDecimal qty) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getQty() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
