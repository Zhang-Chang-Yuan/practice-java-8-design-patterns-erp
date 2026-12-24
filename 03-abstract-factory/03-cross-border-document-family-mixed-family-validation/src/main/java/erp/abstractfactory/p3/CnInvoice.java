package erp.abstractfactory.p3;

/** 中国商业发票。 */
public class CnInvoice implements Invoice {
    public String country() { return "CN"; }
    public String render(OrderInfo o) {
        requireOrder(o);
        return "[CN-INVOICE] 商业发票 | 订单=" + o.getOrderNo() + " | 收货人=" + o.getConsignee()
                + " | 目的国=" + o.getCountry() + " | 金额=" + o.getAmount().toPlainString()
                + " " + o.getCurrency() + " | 商品=" + o.getItemCodes();
    }
    static void requireOrder(OrderInfo o) {
        if (o == null) { throw new IllegalArgumentException("OrderInfo 不能为空"); }
    }
}
