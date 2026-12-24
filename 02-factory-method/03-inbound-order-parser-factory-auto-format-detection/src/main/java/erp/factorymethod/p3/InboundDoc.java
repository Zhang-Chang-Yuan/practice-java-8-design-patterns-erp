package erp.factorymethod.p3;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 解析后的统一入库单。
 */
public class InboundDoc {
    private String docNo;
    private String supplier;
    private LocalDate docDate;
    private final List<InboundLine> lines = new ArrayList<InboundLine>();

    public InboundDoc() {
    }

    public InboundDoc(String docNo, String supplier, LocalDate docDate) {
        this.docNo = docNo;
        this.supplier = supplier;
        this.docDate = docDate;
    }

    /**
     * 添加入库明细。数量 <= 0 时抛带来源行号的 IllegalArgumentException。
     */
    public void addLine(InboundLine line) {
        if (line == null) {
            throw new IllegalArgumentException("入库明细行不能为空");
        }
        String prefix = line.getLineNumber() > 0 ? "第 " + line.getLineNumber() + " 行: " : "";
        if (line.getItemCode() == null || line.getItemCode().trim().isEmpty()) {
            throw new IllegalArgumentException(prefix + "物料编码不能为空");
        }
        if (line.getQty() == null || line.getQty().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(prefix + "数量必须大于 0，当前=" + line.getQty());
        }
        lines.add(line);
    }

    public BigDecimal totalQty() {
        BigDecimal total = BigDecimal.ZERO;
        for (InboundLine line : lines) {
            total = total.add(line.getQty());
        }
        return total;
    }

    public String getDocNo() {
        return docNo;
    }

    public String getSupplier() {
        return supplier;
    }

    public LocalDate getDocDate() {
        return docDate;
    }

    public List<InboundLine> getLines() {
        return Collections.unmodifiableList(lines);
    }
}
