package erp.builder.p1;

import java.util.*;
import java.math.BigDecimal;
import java.time.*;

/**
 * 采购订单（不可变产品）
 */
public final class PurchaseOrder {
    private final String orderNo;
    private final String supplier;
    private final String currency;
    private final LocalDate deliveryDate;
    private final String paymentTerm;
    private final String deliveryAddress;
    private final String remark;
    private final String approver;
    private final List<PurchaseOrderLine> lines;
    private final BigDecimal totalAmount;

    PurchaseOrder(PurchaseOrderBuilder b) {
        // TODO: 包级构造，从 builder 拷贝字段（集合要防御性拷贝）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getOrderNo() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getTotalAmount() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<PurchaseOrderLine> getLines() {
        // TODO: 返回只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 多行输出，便于 Demo 核对
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
