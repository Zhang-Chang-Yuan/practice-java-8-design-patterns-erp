package erp.abstractfactory.p3;

/** 欧盟报关单。 */
public class EuCustomsForm implements CustomsForm {
    public String country() { return "EU"; }
    public String render(OrderInfo o) {
        if (o == null) { throw new IllegalArgumentException("OrderInfo 不能为空"); }
        return "[EU-CUSTOMS-FORM] Customs Declaration | order=" + o.getOrderNo()
                + " | destination=" + o.getCountry() + " | value=" + o.getAmount().toPlainString()
                + " " + o.getCurrency();
    }
}
