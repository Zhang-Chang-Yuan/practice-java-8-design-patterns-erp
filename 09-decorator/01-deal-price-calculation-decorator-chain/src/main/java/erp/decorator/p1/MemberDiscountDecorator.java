package erp.decorator.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/** 会员折扣装饰器：V1 95 折、V2 9 折、V3 85 折，V0 原价。 */
public class MemberDiscountDecorator extends AbstractPriceDecorator {
    private static final Map<String, BigDecimal> RATES;
    private static final Map<String, String> LABELS;

    static {
        Map<String, BigDecimal> rates = new HashMap<String, BigDecimal>();
        rates.put("V0", new BigDecimal("1.00"));
        rates.put("V1", new BigDecimal("0.95"));
        rates.put("V2", new BigDecimal("0.90"));
        rates.put("V3", new BigDecimal("0.85"));
        RATES = Collections.unmodifiableMap(rates);

        Map<String, String> labels = new HashMap<String, String>();
        labels.put("V0", "会员原价");
        labels.put("V1", "会员95折");
        labels.put("V2", "会员9折");
        labels.put("V3", "会员85折");
        LABELS = Collections.unmodifiableMap(labels);
    }

    private volatile String lastLabel = "会员折扣";

    public MemberDiscountDecorator(PriceCalculator delegate) {
        super(delegate);
    }

    public BigDecimal calc(OrderContext ctx) {
        if (ctx == null) {
            throw new IllegalArgumentException("OrderContext 不能为空");
        }
        String level = ctx.getMemberLevel();
        BigDecimal rate = RATES.get(level);
        if (rate == null) {
            throw new IllegalArgumentException("未知会员等级: " + level);
        }
        lastLabel = LABELS.get(level);
        return delegate.calc(ctx).multiply(rate).setScale(2, RoundingMode.HALF_UP);
    }

    public String describe() {
        // 描述在 calc 后能反映本次实际会员等级；未 calc 时给通用名称
        return delegate.describe() + " -> " + lastLabel;
    }
}
