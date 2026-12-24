package erp.observer.p3;

import java.math.BigDecimal;

/** 风控监听器：金额 > 10000 时故意抛异常，用于验收异常隔离。 */
public class RiskListener implements EventListener {
    private static final BigDecimal THRESHOLD = new BigDecimal("10000");
    private int attemptCount;
    private int passCount;

    public void onEvent(Object event) {
        attemptCount++;
        if (!(event instanceof OrderPaidEvent)) {
            passCount++;
            return;
        }
        OrderPaidEvent paid = (OrderPaidEvent) event;
        if (paid.getAmount().compareTo(THRESHOLD) > 0) {
            throw new IllegalStateException("风控拦截: 订单 " + paid.getOrderNo()
                    + " 金额 " + paid.getAmount().toPlainString() + " 超过 10000");
        }
        passCount++;
        System.out.println("[Risk] 订单 " + paid.getOrderNo() + " 风控通过");
    }

    public String name() {
        return "RiskListener";
    }

    public int getAttemptCount() { return attemptCount; }
    public int getPassCount() { return passCount; }
}
