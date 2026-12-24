package erp.abstractfactory.p3;

/** 中国装箱单。 */
public class CnPackingList implements PackingList {
    public String country() { return "CN"; }
    public String render(OrderInfo o) {
        CnInvoice.requireOrder(o);
        return "[CN-PACKING-LIST] 装箱单 | 订单=" + o.getOrderNo() + " | 收货人="
                + o.getConsignee() + " | 件数=" + o.getItemCodes().size()
                + " | 商品=" + o.getItemCodes();
    }
}
