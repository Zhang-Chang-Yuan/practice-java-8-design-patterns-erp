package erp.visitor.p3;

/** 表头。 */
public class HeaderPart implements DocumentPart {
    private final String docNo;
    private final String customer;

    public HeaderPart(String docNo, String customer) {
        // 允许空单号进入元素，由 ValidationVisitor 负责校验
        this.docNo = docNo == null ? "" : docNo.trim();
        this.customer = customer == null ? "" : customer.trim();
    }

    public void accept(DocumentVisitor v) {
        v.visit(this);
    }

    public String title() {
        return "表头";
    }

    public String getDocNo() { return docNo; }
    public String getCustomer() { return customer; }
}
