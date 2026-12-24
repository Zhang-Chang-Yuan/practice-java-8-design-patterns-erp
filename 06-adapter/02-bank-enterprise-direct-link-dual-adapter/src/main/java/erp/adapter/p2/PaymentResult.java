package erp.adapter.p2;

/** 统一付款结果。 */
public class PaymentResult {
    private final boolean success;
    private final String code;
    private final String message;
    private final String bankTradeNo;

    private PaymentResult(boolean success, String code, String message, String bankTradeNo) {
        this.success = success;
        this.code = code;
        this.message = message;
        this.bankTradeNo = bankTradeNo;
    }

    public static PaymentResult ok(String bankTradeNo) {
        return new PaymentResult(true, "SUCCESS", "支付成功", bankTradeNo);
    }

    public static PaymentResult fail(String code, String message) {
        return new PaymentResult(false, code, message, null);
    }

    public boolean isSuccess() { return success; }
    public String getCode() { return code; }
    public String getMessage() { return message; }
    public String getBankTradeNo() { return bankTradeNo; }

    @Override
    public String toString() {
        return "PaymentResult{success=" + success + ", code='" + code
                + "', message='" + message + "', bankTradeNo='" + bankTradeNo + "'}";
    }
}
