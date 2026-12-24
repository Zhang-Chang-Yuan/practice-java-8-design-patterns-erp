package erp.abstractfactory.p3;

/**
 * 整套单据：三个产品必须由同一个工厂创建，渲染前校验国家标识一致。
 */
public class DocumentBundle {
    private Invoice invoice;
    private final PackingList packingList;
    private final CustomsForm customsForm;

    public DocumentBundle(DocumentFactory factory) {
        if (factory == null) {
            throw new IllegalArgumentException("DocumentFactory 不能为空");
        }
        this.invoice = factory.createInvoice();
        this.packingList = factory.createPackingList();
        this.customsForm = factory.createCustomsForm();
        if (invoice == null || packingList == null || customsForm == null) {
            throw new IllegalStateException("工厂返回了 null 单据");
        }
    }

    /**
     * 校验三份单据国家标识一致，不一致时抛 IllegalStateException 并列出三者国家。
     */
    public void validateSameCountry() {
        String invoiceCountry = invoice.country();
        String packingCountry = packingList.country();
        String customsCountry = customsForm.country();
        if (invoiceCountry == null || packingCountry == null || customsCountry == null
                || !invoiceCountry.equals(packingCountry)
                || !invoiceCountry.equals(customsCountry)) {
            throw new IllegalStateException("单据串族: invoice=" + invoiceCountry
                    + ", packingList=" + packingCountry + ", customsForm=" + customsCountry);
        }
    }

    public String render(OrderInfo o) {
        validateSameCountry();
        return invoice.render(o) + "\n" + packingList.render(o) + "\n" + customsForm.render(o);
    }

    /** 仅供测试复现串族事故；生产代码不应调用。 */
    public void replaceInvoice(Invoice invoice) {
        if (invoice == null) {
            throw new IllegalArgumentException("invoice 不能为空");
        }
        this.invoice = invoice;
    }
}
