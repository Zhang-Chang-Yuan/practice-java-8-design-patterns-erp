package erp.abstractfactory.p3;

/** 中国报关单。 */
public class CnCustomsForm implements CustomsForm {
    public String country() { return "CN"; }
    public String render(OrderInfo o) {
        CnInvoice.requireOrder(o);
        return "[CN-CUSTOMS-FORM] 报关单 | 订单=" + o.getOrderNo() + " | 目的国="
                + o.getCountry() + " | 申报金额=" + o.getAmount().toPlainString()
                + " " + o.getCurrency();
    }
}
