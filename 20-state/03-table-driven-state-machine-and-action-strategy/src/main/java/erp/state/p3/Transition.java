package erp.state.p3;

/** 状态转换表的一行。 */
public class Transition {
    private final String from;
    private final String event;
    private final String to;
    private final String guardName;
    private final String actionName;

    public Transition(String from, String event, String to,
                      String guardName, String actionName) {
        if (from == null || from.trim().isEmpty()) {
            throw new IllegalArgumentException("from 不能为空");
        }
        if (event == null || event.trim().isEmpty()) {
            throw new IllegalArgumentException("event 不能为空");
        }
        if (to == null || to.trim().isEmpty()) {
            throw new IllegalArgumentException("to 不能为空");
        }
        this.from = from.trim();
        this.event = event.trim();
        this.to = to.trim();
        this.guardName = guardName == null ? "" : guardName.trim();
        this.actionName = actionName == null ? "" : actionName.trim();
    }

    public String getFrom() { return from; }
    public String getEvent() { return event; }
    public String getTo() { return to; }
    public String getGuardName() { return guardName; }
    public String getActionName() { return actionName; }

    @Override
    public String toString() {
        return from + " --" + event + "--> " + to
                + " [guard=" + (guardName.isEmpty() ? "-" : guardName)
                + ", action=" + (actionName.isEmpty() ? "-" : actionName) + "]";
    }
}
