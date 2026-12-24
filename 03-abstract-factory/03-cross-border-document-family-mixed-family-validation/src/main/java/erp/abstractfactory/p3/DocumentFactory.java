package erp.abstractfactory.p3;

/** 跨境单据族抽象工厂。 */
public interface DocumentFactory {
    Invoice createInvoice();

    PackingList createPackingList();

    CustomsForm createCustomsForm();

    String country();
}
