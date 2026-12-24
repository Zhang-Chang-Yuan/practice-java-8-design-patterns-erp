package erp.flyweight.p1;

import java.math.BigDecimal;

/** 物料享元：全部内在状态 final，不提供 setter。 */
public final class MaterialFlyweight {
    private final String code;
    private final String name;
    private final String spec;
    private final String unit;
    private final BigDecimal taxRate;

    public MaterialFlyweight(String code, String name, String spec, String unit, BigDecimal taxRate) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("code 不能为空");
        }
        if (taxRate == null || taxRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("taxRate 不能为空且不能为负数");
        }
        this.code = code.trim();
        this.name = name == null ? "" : name.trim();
        this.spec = spec == null ? "" : spec.trim();
        this.unit = unit == null ? "" : unit.trim();
        this.taxRate = taxRate;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public String getSpec() { return spec; }
    public String getUnit() { return unit; }
    public BigDecimal getTaxRate() { return taxRate; }

    @Override
    public String toString() {
        return "MaterialFlyweight{code='" + code + "', name='" + name + "', spec='" + spec
                + "', unit='" + unit + "', taxRate=" + taxRate.toPlainString() + "}";
    }
}
