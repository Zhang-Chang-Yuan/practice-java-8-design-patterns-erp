package erp.abstractfactory.p3;

/** 美国报关单。 */
public class UsCustomsForm implements CustomsForm {
    public String country() { return "US"; }
    public String render(OrderInfo o) {
        if (o == null) { throw new IllegalArgumentException("OrderInfo 不能为空"); }
        return "[US-CUSTOMS-FORM] Customs Declaration | order=" + o.getOrderNo()
                + " | country=" + o.getCountry() + " | value=" + o.getAmount().toPlainString()
                + " " + o.getCurrency();
    }
}
