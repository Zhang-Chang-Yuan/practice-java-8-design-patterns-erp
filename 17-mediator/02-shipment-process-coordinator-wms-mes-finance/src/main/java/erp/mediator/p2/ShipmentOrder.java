package erp.mediator.p2;

import java.math.BigDecimal;

/** 出库单。 */
public class ShipmentOrder {
    private final String orderNo;
    private final String itemCode;
    private final int qty;
    private final BigDecimal amount;

    public ShipmentOrder(String orderNo, String itemCode, int qty, BigDecimal amount) {
        if (orderNo == null || orderNo.trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        if (itemCode == null || itemCode.trim().isEmpty()) {
            throw new IllegalArgumentException("itemCode 不能为空");
        }
        if (qty <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0");
        }
        if (amount == null || amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("amount 不能为空且不能为负");
        }
        this.orderNo = orderNo.trim();
        this.itemCode = itemCode.trim();
        this.qty = qty;
        this.amount = amount;
    }

    public String getOrderNo() { return orderNo; }
    public String getItemCode() { return itemCode; }
    public int getQty() { return qty; }
    public BigDecimal getAmount() { return amount; }

    @Override
    public String toString() {
        return orderNo + "[item=" + itemCode + ", qty=" + qty
                + ", amount=" + amount.toPlainString() + "]";
    }
}
