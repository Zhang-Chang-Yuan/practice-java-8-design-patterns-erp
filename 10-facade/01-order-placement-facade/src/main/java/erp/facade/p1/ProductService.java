package erp.facade.p1;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/** 商品中心（子系统）。 */
public class ProductService {
    private final Map<String, BigDecimal> prices = new HashMap<String, BigDecimal>();

    public ProductService() {
        prices.put("M001", new BigDecimal("100.00"));
        prices.put("M002", new BigDecimal("50.00"));
        prices.put("M003", new BigDecimal("200.00"));
    }

    public BigDecimal priceOf(String itemCode) {
        if (itemCode == null || itemCode.trim().isEmpty()) {
            throw new IllegalArgumentException("itemCode 不能为空");
        }
        BigDecimal price = prices.get(itemCode.trim());
        if (price == null) {
            throw new IllegalArgumentException("商品不存在: " + itemCode);
        }
        return price;
    }
}
