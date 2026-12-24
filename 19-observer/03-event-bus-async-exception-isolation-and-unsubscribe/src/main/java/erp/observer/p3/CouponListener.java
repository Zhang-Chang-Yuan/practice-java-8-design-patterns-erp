package erp.observer.p3;

/** 优惠券监听器。 */
public class CouponListener implements EventListener {
    private int couponCount;
    private int callCount;

    public void onEvent(Object event) {
        callCount++;
        if (!(event instanceof OrderPaidEvent)) {
            return;
        }
        OrderPaidEvent paid = (OrderPaidEvent) event;
        couponCount++;
        System.out.println("[Coupon] 订单 " + paid.getOrderNo() + " 发放优惠券，累计="
                + couponCount);
    }

    public String name() {
        return "CouponListener";
    }

    public int getCouponCount() { return couponCount; }
    public int getCallCount() { return callCount; }
}
