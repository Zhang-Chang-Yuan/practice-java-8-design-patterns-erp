package erp.flyweight.p1;

import java.math.BigDecimal;

/**
 * 物料享元（不可变内在状态）
 */
public final class MaterialFlyweight {
    private final String code;
    private final String name;
    private final String spec;
    private final String unit;
    private final BigDecimal taxRate;

    public MaterialFlyweight(String code, String name, String spec, String unit, BigDecimal taxRate) {
        // TODO: 全部 final 赋值
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getCode() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getName() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getTaxRate() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
