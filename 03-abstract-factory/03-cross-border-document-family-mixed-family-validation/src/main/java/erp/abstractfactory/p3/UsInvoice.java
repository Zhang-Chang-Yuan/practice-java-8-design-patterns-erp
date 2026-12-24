package erp.abstractfactory.p3;

/** 美国商业发票。 */
public class UsInvoice implements Invoice {
    public String country() { return "US"; }
    public String render(OrderInfo o) {
        if (o == null) { throw new IllegalArgumentException("OrderInfo 不能为空"); }
        return "[US-INVOICE] Commercial Invoice | order=" + o.getOrderNo()
                + " | consignee=" + o.getConsignee() + " | shipTo=" + o.getCountry()
                + " | amount=" + o.getAmount().toPlainString() + " " + o.getCurrency()
                + " | items=" + o.getItemCodes();
    }
}
