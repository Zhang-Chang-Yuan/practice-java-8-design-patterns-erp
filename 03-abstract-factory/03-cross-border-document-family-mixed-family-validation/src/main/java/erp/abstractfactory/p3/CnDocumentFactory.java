package erp.abstractfactory.p3;

/** 中国单据族工厂。 */
public class CnDocumentFactory implements DocumentFactory {
    public Invoice createInvoice() { return new CnInvoice(); }
    public PackingList createPackingList() { return new CnPackingList(); }
    public CustomsForm createCustomsForm() { return new CnCustomsForm(); }
    public String country() { return "CN"; }
}
