package erp.chain.p1;

import java.math.BigDecimal;

/** 审批人（责任链节点）。 */
public abstract class Approver {
    protected Approver next;
    protected final String role;
    protected final BigDecimal limit;

    protected Approver(String role, BigDecimal limit) {
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("role 不能为空");
        }
        if (limit == null || limit.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("limit 不能为空且不能为负数");
        }
        this.role = role.trim();
        this.limit = limit;
    }

    /** 返回 next 而不是 this，因此可以写 a.setNext(b).setNext(c)。 */
    public Approver setNext(Approver next) {
        this.next = next;
        return next;
    }

    /**
     * 能处理就通过；否则转发给下一节点；没有下一节点则返回“无人可审”。
     * 每经过一个节点都把角色记入 path，回溯时 prepend 保证顺序为链头到链尾。
     */
    public ApprovalResult approve(PurchaseRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("PurchaseRequest 不能为空");
        }
        if (canHandle(req.getAmount())) {
            ApprovalResult result = new ApprovalResult(true, role, "审批通过");
            result.addPath(role);
            return result;
        }
        if (next != null) {
            ApprovalResult result = next.approve(req);
            result.prependPath(role);
            return result;
        }
        ApprovalResult result = new ApprovalResult(false, null,
                "无人可审: 金额 " + req.getAmount().toPlainString() + " 超过最高审批额度");
        result.addPath(role);
        return result;
    }

    protected boolean canHandle(BigDecimal amount) {
        return amount != null && amount.compareTo(limit) <= 0;
    }

    public String role() {
        return role;
    }

    public BigDecimal limit() {
        return limit;
    }
}
