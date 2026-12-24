package erp.abstractfactory.p3;

/** 美国装箱单。 */
public class UsPackingList implements PackingList {
    public String country() { return "US"; }
    public String render(OrderInfo o) {
        if (o == null) { throw new IllegalArgumentException("OrderInfo 不能为空"); }
        return "[US-PACKING-LIST] Packing List | order=" + o.getOrderNo()
                + " | packages=" + o.getItemCodes().size() + " | items=" + o.getItemCodes();
    }
}
