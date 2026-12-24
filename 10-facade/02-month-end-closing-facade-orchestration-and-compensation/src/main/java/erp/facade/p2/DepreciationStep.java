package erp.facade.p2;

/** 计提折旧。 */
public class DepreciationStep implements CloseStep {
    public String name() { return "计提折旧"; }

    public void execute(String period) {
        System.out.println("[EXECUTE] 计提折旧 period=" + period);
    }

    public void compensate(String period) {
        System.out.println("[COMPENSATE] 冲销计提折旧 period=" + period);
    }
}
