package erp.adapter.p2;

/** 统一支付网关。 */
public interface PaymentGateway {
    PaymentResult pay(PaymentRequest req);

    PaymentResult query(String tradeNo);

    String bankCode();
}
