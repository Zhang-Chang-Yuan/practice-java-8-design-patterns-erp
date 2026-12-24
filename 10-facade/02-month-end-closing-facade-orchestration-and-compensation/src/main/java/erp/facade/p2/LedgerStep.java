package erp.facade.p2;

/** 生成凭证。 */
public class LedgerStep implements CloseStep {
    public String name() { return "生成凭证"; }

    public void execute(String period) {
        System.out.println("[EXECUTE] 生成凭证 period=" + period);
    }

    public void compensate(String period) {
        System.out.println("[COMPENSATE] 冲销生成凭证 period=" + period);
    }
}
