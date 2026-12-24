package erp.facade.p2;

/** 结转成本。 */
public class CostCarryStep implements CloseStep {
    public String name() { return "结转成本"; }

    public void execute(String period) {
        System.out.println("[EXECUTE] 结转成本 period=" + period);
    }

    public void compensate(String period) {
        System.out.println("[COMPENSATE] 冲销结转成本 period=" + period);
    }
}
