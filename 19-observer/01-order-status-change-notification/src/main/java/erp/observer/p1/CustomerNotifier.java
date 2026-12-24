package erp.observer.p1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 客户通知（邮件）。 */
public class CustomerNotifier implements OrderObserver {
    private final List<String> receivedStatuses = new ArrayList<String>();

    public void onStatusChanged(OrderEvent e) {
        receivedStatuses.add(e.getToStatus());
        System.out.println("[EMAIL] 客户：订单 " + e.getOrderNo()
                + " 状态变为 " + e.getToStatus()
                + "（原 " + e.getFromStatus() + "）");
    }

    public String name() {
        return "客户邮件";
    }

    public List<String> getReceivedStatuses() {
        return Collections.unmodifiableList(new ArrayList<String>(receivedStatuses));
    }
}
