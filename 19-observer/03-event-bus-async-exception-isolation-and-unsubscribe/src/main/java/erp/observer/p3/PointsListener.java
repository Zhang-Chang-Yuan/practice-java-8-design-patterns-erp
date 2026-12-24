package erp.observer.p3;

/** 积分监听器：1 元加 1 积分。 */
public class PointsListener implements EventListener {
    private int totalPoints;
    private int callCount;

    public void onEvent(Object event) {
        callCount++;
        if (!(event instanceof OrderPaidEvent)) {
            return;
        }
        OrderPaidEvent paid = (OrderPaidEvent) event;
        int points = paid.getAmount().intValue();
        totalPoints += points;
        System.out.println("[Points] 订单 " + paid.getOrderNo() + " 增加积分 " + points
                + "，累计=" + totalPoints);
    }

    public String name() {
        return "PointsListener";
    }

    public int getTotalPoints() { return totalPoints; }
    public int getCallCount() { return callCount; }
}
