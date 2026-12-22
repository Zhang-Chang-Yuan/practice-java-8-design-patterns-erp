package erp.chain.p3;

import java.util.*;
import java.math.BigDecimal;

/**
 * 折扣上下文
 */
public class DiscountContext {
    private final BigDecimal original;
    private BigDecimal current;
    private final List<String> applied = new ArrayList<String>();
    private boolean stopped;
    private final BigDecimal maxRate = new BigDecimal("0.30");

    public DiscountContext(BigDecimal original, String category, String memberLevel) {
        // TODO: 校验原价 > 0，current 初始化为原价
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getOriginal() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getCurrent() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void apply(String rule, BigDecimal amount) {
        // TODO: 记录规则 + 设置新金额 + 校验上限（超了就截断并记录）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean hasApplied(String rule) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void stop() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isStopped() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
