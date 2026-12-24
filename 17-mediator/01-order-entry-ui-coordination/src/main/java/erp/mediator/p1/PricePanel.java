package erp.mediator.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** 价格模块：VIP 9 折，STANDARD 原价。 */
public class PricePanel extends Colleague {
    private static final BigDecimal BASE_PRICE = new BigDecimal("100.00");

    private BigDecimal price = BASE_PRICE;
    private int applyCount;

    public PricePanel(OrderMediator mediator) {
        super(mediator, "价格面板");
    }

    public void applyLevel(String level) {
        if (level == null || level.trim().isEmpty()) {
            throw new IllegalArgumentException("level 不能为空");
        }
        String normalized = level.trim();
        if ("VIP".equalsIgnoreCase(normalized)) {
            price = BASE_PRICE.multiply(new BigDecimal("0.90")).setScale(2, RoundingMode.HALF_UP);
        } else if ("STANDARD".equalsIgnoreCase(normalized)) {
            price = BASE_PRICE;
        } else {
            throw new IllegalArgumentException("未知价格等级: " + level);
        }
        applyCount++;
        System.out.println("[价格面板] 按 " + normalized + " 计算价格=" + price.toPlainString());
        changed("PRICE_CHANGED", price);
    }

    public BigDecimal getPrice() { return price; }
    public int getApplyCount() { return applyCount; }
}
