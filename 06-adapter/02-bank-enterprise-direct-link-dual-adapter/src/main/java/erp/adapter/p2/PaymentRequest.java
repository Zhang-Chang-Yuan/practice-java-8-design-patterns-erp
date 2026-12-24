package erp.adapter.p2;

import java.math.BigDecimal;

/** 统一付款请求。 */
public class PaymentRequest {
    private String orderNo;
    private BigDecimal amount;
    private String payeeAccount;
    private String memo;

    public PaymentRequest() {
    }

    public PaymentRequest(String orderNo, BigDecimal amount, String payeeAccount, String memo) {
        this.orderNo = orderNo;
        this.amount = amount;
        this.payeeAccount = payeeAccount;
        this.memo = memo;
    }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getPayeeAccount() { return payeeAccount; }
    public void setPayeeAccount(String payeeAccount) { this.payeeAccount = payeeAccount; }
    public String getMemo() { return memo; }
    public void setMemo(String memo) { this.memo = memo; }
}
