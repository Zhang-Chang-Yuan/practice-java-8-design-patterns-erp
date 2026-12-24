package erp.proxy.p1;

import java.math.BigDecimal;

/** 成本查询安全代理（静态代理）：权限校验后转发给真实对象。 */
public class CostServiceSecurityProxy implements CostService {
    public static final String ROLE_COST_ACCOUNTANT = "COST_ACCOUNTANT";
    public static final String ROLE_SALESMAN = "SALESMAN";

    private final CostService target;
    private final UserContext user;

    public CostServiceSecurityProxy(CostService target, UserContext user) {
        if (target == null) {
            throw new IllegalArgumentException("target 不能为空");
        }
        if (user == null) {
            throw new IllegalArgumentException("user 不能为空");
        }
        this.target = target;
        this.user = user;
    }

    public BigDecimal queryCost(String item) {
        if (!user.hasRole(ROLE_COST_ACCOUNTANT)) {
            throw new AccessDeniedException("用户 [" + user.getUserId()
                    + "] 缺少角色 [" + ROLE_COST_ACCOUNTANT + "]，无权查询成本");
        }
        return target.queryCost(item);
    }

    public BigDecimal queryMargin(String item) {
        boolean accountant = user.hasRole(ROLE_COST_ACCOUNTANT);
        boolean approvedSalesman = user.hasRole(ROLE_SALESMAN) && user.isMarginApproved();
        if (!accountant && !approvedSalesman) {
            throw new AccessDeniedException("用户 [" + user.getUserId()
                    + "] 无权查询毛利：需要角色 [" + ROLE_COST_ACCOUNTANT
                    + "] 或已审批的业务员（marginApproved=true）");
        }
        return target.queryMargin(item);
    }
}
