package erp.facade.p1;

import java.util.*;
import java.math.BigDecimal;

/**
 * 商品中心（子系统）
 */
public class ProductService {
    private final Map<String, BigDecimal> prices = new HashMap<String, BigDecimal>();

    public ProductService() {
        // TODO: 塞 2~3 个商品价格
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal priceOf(String itemCode) {
        // TODO: 不存在抛 IllegalArgumentException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
