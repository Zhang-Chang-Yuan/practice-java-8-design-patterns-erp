package erp.facade.p3;

import java.math.BigDecimal;

/**
 * 差异项
 */
public class DiffItem {
    private String poNo;
    private String type;
    private BigDecimal grnAmount;
    private BigDecimal invoiceAmount;
    private String remark;

    public DiffItem(String poNo, String type, BigDecimal grnAmount, BigDecimal invoiceAmount, String remark) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toCsv() {
        // TODO: 逗号分隔一行
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getPoNo() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getType() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
