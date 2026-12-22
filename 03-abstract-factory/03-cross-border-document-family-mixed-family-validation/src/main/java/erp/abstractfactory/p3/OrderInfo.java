package erp.abstractfactory.p3;

import java.util.*;
import java.math.BigDecimal;

/**
 * 跨境订单信息
 */
public class OrderInfo {
    private String orderNo;
    private String consignee;
    private String country;
    private BigDecimal amount;
    private String currency;
    private final List<String> itemCodes = new ArrayList<String>();

    public String getOrderNo() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getCountry() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getAmount() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getCurrency() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> getItemCodes() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
