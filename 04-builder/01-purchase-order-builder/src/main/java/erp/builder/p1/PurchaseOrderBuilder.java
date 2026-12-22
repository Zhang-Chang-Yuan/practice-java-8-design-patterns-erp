package erp.builder.p1;

import java.util.*;
import java.math.BigDecimal;

/**
 * 采购订单构建器
 */
public class PurchaseOrderBuilder {
    private final List<PurchaseOrderLine> lines = new ArrayList<PurchaseOrderLine>();

    public PurchaseOrderBuilder orderNo(String orderNo) {
        // TODO: 链式返回 this
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PurchaseOrderBuilder supplier(String supplier) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PurchaseOrderBuilder currency(String currency) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PurchaseOrderBuilder addLine(String itemCode, String qty, String unitPrice) {
        // TODO: 字符串转 BigDecimal，转换失败抛 IllegalArgumentException 带字段名
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PurchaseOrderBuilder deliveryAddress(String address) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PurchaseOrderBuilder paymentTerm(String term) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PurchaseOrderBuilder remark(String remark) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PurchaseOrderBuilder approver(String approver) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PurchaseOrder build() {
        // TODO: 统一校验 + 汇总金额 + 返回不可变订单
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
