package erp.chain.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/** 会员折扣：V0 原价、V1 95 折、V2 9 折、V3 85 折。 */
public class MemberHandler extends DiscountHandler {
    private static final Map<String, BigDecimal> RATES;

    static {
        Map<String, BigDecimal> map = new HashMap<String, BigDecimal>();
        map.put("V0", new BigDecimal("1.00"));
        map.put("V1", new BigDecimal("0.95"));
        map.put("V2", new BigDecimal("0.90"));
        map.put("V3", new BigDecimal("0.85"));
        RATES = Collections.unmodifiableMap(map);
    }

    private final String level;

    public MemberHandler(String level) {
        if (level == null || !RATES.containsKey(level.trim())) {
            throw new IllegalArgumentException("未知会员等级: " + level);
        }
        this.level = level.trim();
    }

    protected void doHandle(DiscountContext ctx) {
        if (ctx.hasApplied(ruleName())) {
            return;
        }
        BigDecimal nextAmount = ctx.getCurrent().multiply(RATES.get(level))
                .setScale(2, RoundingMode.HALF_UP);
        ctx.apply(ruleName(), nextAmount);
    }

    public String ruleName() {
        return "MEMBER";
    }
}
