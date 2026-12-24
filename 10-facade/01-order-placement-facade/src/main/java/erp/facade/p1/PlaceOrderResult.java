package erp.facade.p1;

import java.math.BigDecimal;

/** 下单结果。 */
public class PlaceOrderResult {
    private final boolean success;
    private final String orderNo;
    private final BigDecimal payAmount;
    private final String message;

    private PlaceOrderResult(boolean success, String orderNo, BigDecimal payAmount, String message) {
        this.success = success;
        this.orderNo = orderNo;
        this.payAmount = payAmount;
        this.message = message;
    }

    public static PlaceOrderResult ok(String orderNo, BigDecimal payAmount) {
        return new PlaceOrderResult(true, orderNo, payAmount, "下单成功");
    }

    public static PlaceOrderResult fail(String message) {
        return new PlaceOrderResult(false, null, null, message);
    }

    public boolean isSuccess() { return success; }
    public String getOrderNo() { return orderNo; }
    public BigDecimal getPayAmount() { return payAmount; }
    public String getMessage() { return message; }

    @Override
    public String toString() {
        return "PlaceOrderResult{success=" + success + ", orderNo='" + orderNo
                + "', payAmount=" + payAmount + ", message='" + message + "'}";
    }
}
