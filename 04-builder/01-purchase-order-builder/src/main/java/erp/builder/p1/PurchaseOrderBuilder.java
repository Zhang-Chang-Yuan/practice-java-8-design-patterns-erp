package erp.builder.p1;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** 采购订单构建器。链式设置字段，build() 时统一校验并创建不可变产品。 */
public class PurchaseOrderBuilder {
    String orderNo;
    String supplier;
    String currency;
    LocalDate orderDate = LocalDate.now();
    LocalDate deliveryDate;
    String paymentTerm;
    String deliveryAddress;
    String remark;
    String approver;
    final List<PurchaseOrderLine> lines = new ArrayList<PurchaseOrderLine>();

    public PurchaseOrderBuilder orderNo(String orderNo) {
        this.orderNo = orderNo;
        return this;
    }

    public PurchaseOrderBuilder supplier(String supplier) {
        this.supplier = supplier;
        return this;
    }

    public PurchaseOrderBuilder currency(String currency) {
        this.currency = currency;
        return this;
    }

    public PurchaseOrderBuilder orderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
        return this;
    }

    public PurchaseOrderBuilder deliveryDate(LocalDate deliveryDate) {
        this.deliveryDate = deliveryDate;
        return this;
    }

    public PurchaseOrderBuilder addLine(String itemCode, String qty, String unitPrice) {
        BigDecimal qtyValue = decimal(qty, "qty");
        BigDecimal priceValue = decimal(unitPrice, "unitPrice");
        lines.add(new PurchaseOrderLine(itemCode, qtyValue, priceValue));
        return this;
    }

    public PurchaseOrderBuilder deliveryAddress(String address) {
        this.deliveryAddress = address;
        return this;
    }

    public PurchaseOrderBuilder paymentTerm(String term) {
        this.paymentTerm = term;
        return this;
    }

    public PurchaseOrderBuilder remark(String remark) {
        this.remark = remark;
        return this;
    }

    public PurchaseOrderBuilder approver(String approver) {
        this.approver = approver;
        return this;
    }

    /**
     * 统一校验并构建不可变订单。默认 currency=CNY、paymentTerm=NET30、
     * deliveryDate=下单日+7 天。
     */
    public PurchaseOrder build() {
        if (isBlank(orderNo)) {
            throw new IllegalStateException("缺少字段 orderNo");
        }
        if (isBlank(supplier)) {
            throw new IllegalStateException("缺少字段 supplier");
        }
        if (lines.isEmpty()) {
            throw new IllegalStateException("缺少明细行 lines，至少需要一行");
        }
        for (int i = 0; i < lines.size(); i++) {
            PurchaseOrderLine line = lines.get(i);
            if (isBlank(line.getItemCode())) {
                throw new IllegalStateException("第 " + (i + 1) + " 行字段 itemCode 不能为空");
            }
            if (line.getQty() == null || line.getQty().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalStateException("第 " + (i + 1) + " 行字段 qty 必须大于 0");
            }
            if (line.getUnitPrice() == null || line.getUnitPrice().compareTo(BigDecimal.ZERO) < 0) {
                throw new IllegalStateException("第 " + (i + 1) + " 行字段 unitPrice 不能小于 0");
            }
        }
        if (isBlank(currency)) {
            currency = "CNY";
        }
        if (isBlank(paymentTerm)) {
            paymentTerm = "NET30";
        }
        if (orderDate == null) {
            orderDate = LocalDate.now();
        }
        if (deliveryDate == null) {
            deliveryDate = orderDate.plusDays(7);
        }
        return new PurchaseOrder(this);
    }

    private static BigDecimal decimal(String raw, String field) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException("字段 " + field + " 不能为空");
        }
        try {
            return new BigDecimal(raw.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("字段 " + field + " 不是合法数字: " + raw, e);
        }
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
