package erp.adapter.p2;

/**
 * 统一支付网关
 */
public interface PaymentGateway {
    /** TODO: 付款 */
    PaymentResult pay(PaymentRequest req);

    /** TODO: 查单 */
    PaymentResult query(String tradeNo);

    /** TODO: 银行编码 */
    String bankCode();
}
