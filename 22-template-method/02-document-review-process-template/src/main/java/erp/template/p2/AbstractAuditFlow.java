package erp.template.p2;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 审核流程模板：校验 -> 计算 -> 审批 -> 记账 -> 通知，五步顺序固定。
 * 每步统一打 [步骤名] 开始/成功/失败；任何一步异常都转成失败 AuditResult，不向外抛出。
 */
public abstract class AbstractAuditFlow {
    private static final AtomicLong FLOW_SEQ = new AtomicLong(1L);

    public final AuditResult audit(Document doc) {
        long start = System.currentTimeMillis();
        if (doc == null) {
            AuditResult invalid = AuditResult.fail("参数", "Document 不能为空");
            invalid.setCostMs(System.currentTimeMillis() - start);
            return invalid;
        }
        // 审核流水号在审核开始时即生成，失败时也可追溯本次审核
        final String flowNo = "AP-" + doc.getDocNo() + "-" + FLOW_SEQ.getAndIncrement();
        AuditResult result;
        try {
            beforeAudit(doc);
            runStep("校验", new StepAction() {
                public void run() {
                    preCheck(doc);
                }
            });
            final BigDecimal[] calculated = new BigDecimal[1];
            runStep("计算", new StepAction() {
                public void run() {
                    calculated[0] = calculate(doc);
                }
            });
            runStep("审批", new StepAction() {
                public void run() {
                    approve(doc, flowNo);
                }
            });
            runStep("记账", new StepAction() {
                public void run() {
                    postAccounting(doc, calculated[0]);
                }
            });
            runStep("通知", new StepAction() {
                public void run() {
                    if (needNotify()) {
                        afterAudit(doc);
                    }
                }
            });
            result = AuditResult.ok(flowNo);
        } catch (StepFailure e) {
            result = AuditResult.fail(e.getStep(), e.getMessage());
        } catch (RuntimeException e) {
            result = AuditResult.fail("审核前", messageOf(e));
        }
        result.setFlowNo(flowNo);
        result.setCostMs(System.currentTimeMillis() - start);
        return result;
    }

    protected abstract void preCheck(Document doc);

    protected abstract BigDecimal calculate(Document doc);

    protected abstract void postAccounting(Document doc, BigDecimal amount);

    /** 审批步骤默认通过，子类可覆盖。 */
    protected void approve(Document doc, String flowNo) {
    }

    protected void beforeAudit(Document doc) {
    }

    protected void afterAudit(Document doc) {
    }

    protected boolean needNotify() {
        return true;
    }

    private void runStep(String step, StepAction action) {
        System.out.println("[" + step + "] 开始");
        try {
            action.run();
            System.out.println("[" + step + "] 成功");
        } catch (RuntimeException e) {
            String message = messageOf(e);
            System.out.println("[" + step + "] 失败: " + message);
            throw new StepFailure(step, message);
        }
    }

    private static String messageOf(RuntimeException e) {
        return e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage();
    }

    private interface StepAction {
        void run();
    }

    private static final class StepFailure extends RuntimeException {
        private final String step;

        StepFailure(String step, String message) {
            super(message);
            this.step = step;
        }

        String getStep() {
            return step;
        }
    }
}
