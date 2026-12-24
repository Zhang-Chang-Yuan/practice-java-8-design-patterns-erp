package erp.adapter.p1;

import java.math.BigDecimal;

/** 对象适配器：把 LegacyStockApi 翻译成业务层的 StockService。 */
public class LegacyStockAdapter implements StockService {
    private final LegacyStockApi legacy;

    /** 便利构造器，生产环境建议使用注入构造器。 */
    public LegacyStockAdapter() {
        this(new LegacyStockApi());
    }

    public LegacyStockAdapter(LegacyStockApi legacy) {
        if (legacy == null) {
            throw new IllegalArgumentException("legacy 不能为空");
        }
        this.legacy = legacy;
    }

    public boolean deduct(String item, BigDecimal qty, String wh) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        if (wh == null || wh.trim().isEmpty()) {
            throw new IllegalArgumentException("wh 不能为空");
        }
        int qtyInt = toInt(qty);
        try {
            // 业务语义是“扣减正数”，老接口 delta 为负表示扣减
            int result = legacy.updateStock(wh, item, -qtyInt);
            if (result == 0) {
                return true;
            }
            if (result == 2) {
                throw new StockShortageException("库存不足: 物料=" + item
                        + ", 仓库=" + wh + ", 请求扣减=" + qtyInt);
            }
            throw new StockDeductException("库存扣减失败: resultCode=" + result
                    + ", 物料=" + item + ", 仓库=" + wh + ", 数量=" + qtyInt);
        } catch (LegacyException e) {
            throw new StockDeductException("老库存接口扣减异常: 物料=" + item
                    + ", 仓库=" + wh, e);
        }
    }

    public BigDecimal available(String item, String wh) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        if (wh == null || wh.trim().isEmpty()) {
            throw new IllegalArgumentException("wh 不能为空");
        }
        try {
            return BigDecimal.valueOf(legacy.queryStock(wh, item));
        } catch (LegacyException e) {
            throw new StockDeductException("查询可用库存失败: 物料=" + item
                    + ", 仓库=" + wh, e);
        }
    }

    /** 有小数、非正数或超出 int 范围均拒绝，绝不静默截断。 */
    private int toInt(BigDecimal qty) {
        if (qty == null) {
            throw new IllegalArgumentException("扣减数量不能为空");
        }
        if (qty.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("扣减数量必须大于 0，原值=" + qty.toPlainString());
        }
        try {
            return qty.intValueExact();
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("扣减数量必须为整数且不超过 int 范围，原值="
                    + qty.toPlainString(), e);
        }
    }
}
