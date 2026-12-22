package erp.strategy.p3;

import java.math.BigDecimal;

/**
 * 运费计算上下文
 */
public class FreightContext {
    private final BigDecimal weightKg;
    private final int lengthCm;
    private final int widthCm;
    private final int heightCm;
    private final BigDecimal orderAmount;
    private final boolean vip;

    public FreightContext(BigDecimal weightKg, int lengthCm, int widthCm, int heightCm, BigDecimal orderAmount, boolean vip) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getWeightKg() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal volumetricWeight() {
        // TODO: 长*宽*高/6000，保留 3 位
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getOrderAmount() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isVip() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
