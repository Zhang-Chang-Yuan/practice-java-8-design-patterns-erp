package erp.command.p3;

/** 生成应收（子系统 C）。 */
public class CreateReceivableCommand implements CompensableCommand {
    private boolean executed;
    private boolean compensated;
    private int compensateCount;

    public String id() {
        return "STEP_CREATE_AR";
    }

    public void execute() {
        executed = true;
        compensated = false;
        System.out.println("[C-应收] 生成应收单");
    }

    public void compensate() {
        if (compensated) {
            System.out.println("[C-应收] 冲销幂等跳过");
            return;
        }
        if (executed) {
            compensateCount++;
        }
        executed = false;
        compensated = true;
        System.out.println("[C-应收] 冲销应收单");
    }

    public int getCompensateCount() {
        return compensateCount;
    }
}
