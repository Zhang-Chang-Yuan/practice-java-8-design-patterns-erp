package erp.chain.p3;

/**
 * 会员折扣
 */
public class MemberHandler extends DiscountHandler {
    private final String level;

    public MemberHandler(String level) {
        // TODO: 等级 V0~V3
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected void doHandle(DiscountContext ctx) {
        // TODO: 按等级打折，已应用则跳过
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String ruleName() {
        // TODO: 返回 MEMBER
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
