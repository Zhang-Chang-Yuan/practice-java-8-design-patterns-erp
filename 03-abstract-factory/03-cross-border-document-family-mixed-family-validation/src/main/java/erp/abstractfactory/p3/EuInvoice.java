package erp.abstractfactory.p3;

/** 欧盟商业发票。 */
public class EuInvoice implements Invoice {
    public String country() { return "EU"; }
    public String render(OrderInfo o) {
        if (o == null) { throw new IllegalArgumentException("OrderInfo 不能为空"); }
        return "[EU-INVOICE] VAT Invoice | order=" + o.getOrderNo()
                + " | consignee=" + o.getConsignee() + " | destination=" + o.getCountry()
                + " | amount=" + o.getAmount().toPlainString() + " " + o.getCurrency()
                + " | items=" + o.getItemCodes();
    }
}
