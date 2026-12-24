package erp.abstractfactory.p3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 跨境订单信息。 */
public class OrderInfo {
    private String orderNo;
    private String consignee;
    private String country;
    private BigDecimal amount;
    private String currency;
    private final List<String> itemCodes = new ArrayList<String>();

    public OrderInfo() {
    }

    public OrderInfo(String orderNo, String consignee, String country,
                     BigDecimal amount, String currency, List<String> itemCodes) {
        this.orderNo = orderNo;
        this.consignee = consignee;
        this.country = country;
        this.amount = amount;
        this.currency = currency;
        if (itemCodes != null) {
            this.itemCodes.addAll(itemCodes);
        }
    }

    public String getOrderNo() { return orderNo; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
    public String getConsignee() { return consignee; }
    public void setConsignee(String consignee) { this.consignee = consignee; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public List<String> getItemCodes() { return Collections.unmodifiableList(itemCodes); }
    public void addItemCode(String code) { itemCodes.add(code); }
}
