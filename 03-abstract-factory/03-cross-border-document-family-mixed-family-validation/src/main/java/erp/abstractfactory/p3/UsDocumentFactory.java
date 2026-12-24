package erp.abstractfactory.p3;

/** 美国单据族工厂。 */
public class UsDocumentFactory implements DocumentFactory {
    public Invoice createInvoice() { return new UsInvoice(); }
    public PackingList createPackingList() { return new UsPackingList(); }
    public CustomsForm createCustomsForm() { return new UsCustomsForm(); }
    public String country() { return "US"; }
}
