package erp.abstractfactory.p3;

/** 欧盟装箱单。 */
public class EuPackingList implements PackingList {
    public String country() { return "EU"; }
    public String render(OrderInfo o) {
        if (o == null) { throw new IllegalArgumentException("OrderInfo 不能为空"); }
        return "[EU-PACKING-LIST] Packing List | order=" + o.getOrderNo()
                + " | items=" + o.getItemCodes();
    }
}
