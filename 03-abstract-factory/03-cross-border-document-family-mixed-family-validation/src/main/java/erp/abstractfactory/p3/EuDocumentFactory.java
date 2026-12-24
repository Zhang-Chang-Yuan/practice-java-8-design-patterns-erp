package erp.abstractfactory.p3;

/** 欧盟单据族工厂。新增本族无需修改 DocumentBundle。 */
public class EuDocumentFactory implements DocumentFactory {
    public Invoice createInvoice() { return new EuInvoice(); }
    public PackingList createPackingList() { return new EuPackingList(); }
    public CustomsForm createCustomsForm() { return new EuCustomsForm(); }
    public String country() { return "EU"; }
}
