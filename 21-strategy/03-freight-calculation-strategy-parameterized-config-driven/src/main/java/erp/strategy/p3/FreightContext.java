package erp.strategy.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 运费计算上下文。 */
public class FreightContext {
    private final BigDecimal weightKg;
    private final int lengthCm;
    private final int widthCm;
    private final int heightCm;
    private final BigDecimal orderAmount;
    private final boolean vip;

    public FreightContext(BigDecimal weightKg, int lengthCm, int widthCm, int heightCm,
                          BigDecimal orderAmount, boolean vip) {
        if (weightKg == null || weightKg.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("weightKg 不能为空且不能为负");
        }
        if (lengthCm < 0 || widthCm < 0 || heightCm < 0) {
            throw new IllegalArgumentException("长宽高不能为负");
        }
        if (orderAmount == null || orderAmount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("orderAmount 不能为空且不能为负");
        }
        this.weightKg = weightKg;
        this.lengthCm = lengthCm;
        this.widthCm = widthCm;
        this.heightCm = heightCm;
        this.orderAmount = orderAmount;
        this.vip = vip;
    }

    public BigDecimal getWeightKg() { return weightKg; }
    public int getLengthCm() { return lengthCm; }
    public int getWidthCm() { return widthCm; }
    public int getHeightCm() { return heightCm; }

    /** 体积重 = 长×宽×高 / 6000，保留 3 位小数。 */
    public BigDecimal volumetricWeight() {
        long volume = (long) lengthCm * (long) widthCm * (long) heightCm;
        return BigDecimal.valueOf(volume)
                .divide(new BigDecimal("6000"), 3, RoundingMode.HALF_UP);
    }

    public BigDecimal getOrderAmount() { return orderAmount; }
    public boolean isVip() { return vip; }
}
