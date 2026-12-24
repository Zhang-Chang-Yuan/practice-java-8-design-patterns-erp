package erp.builder.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 采购订单（不可变产品）。构造器包级私有，只能由 Builder 创建。 */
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
        this.orderNo = b.orderNo;
        this.supplier = b.supplier;
        this.currency = b.currency;
        this.deliveryDate = b.deliveryDate;
        this.paymentTerm = b.paymentTerm;
        this.deliveryAddress = b.deliveryAddress;
        this.remark = b.remark;
        this.approver = b.approver;
        this.lines = Collections.unmodifiableList(
                new ArrayList<PurchaseOrderLine>(b.lines));
        BigDecimal total = BigDecimal.ZERO;
        for (PurchaseOrderLine line : this.lines) {
            total = total.add(line.amount());
        }
        this.totalAmount = total.setScale(2, RoundingMode.HALF_UP);
    }

    public String getOrderNo() { return orderNo; }
    public String getSupplier() { return supplier; }
    public String getCurrency() { return currency; }
    public LocalDate getDeliveryDate() { return deliveryDate; }
    public String getPaymentTerm() { return paymentTerm; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public String getRemark() { return remark; }
    public String getApprover() { return approver; }
    public BigDecimal getTotalAmount() { return totalAmount; }

    public List<PurchaseOrderLine> getLines() {
        return lines;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("采购订单{orderNo='").append(orderNo)
                .append("', supplier='").append(supplier)
                .append("', currency='").append(currency)
                .append("', deliveryDate=").append(deliveryDate)
                .append(", paymentTerm='").append(paymentTerm)
                .append("', deliveryAddress='").append(deliveryAddress)
                .append("', approver='").append(approver)
                .append("', remark='").append(remark)
                .append("', totalAmount=").append(totalAmount).append("}\n");
        for (PurchaseOrderLine line : lines) {
            sb.append("  - ").append(line.getItemCode())
                    .append(" qty=").append(line.getQty())
                    .append(" price=").append(line.getUnitPrice())
                    .append(" amount=").append(line.amount()).append('\n');
        }
        return sb.toString();
    }
}
