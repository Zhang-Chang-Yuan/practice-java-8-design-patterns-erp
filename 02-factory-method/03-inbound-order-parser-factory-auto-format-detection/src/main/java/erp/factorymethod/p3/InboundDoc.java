package erp.factorymethod.p3;

import java.util.*;
import java.math.BigDecimal;
import java.time.*;

/**
 * 解析后的统一入库单
 */
public class InboundDoc {
    private String docNo;
    private String supplier;
    private LocalDate docDate;
    private final List<InboundLine> lines = new ArrayList<InboundLine>();

    public void addLine(InboundLine line) {
        // TODO: 数量 <= 0 时抛带行号的 IllegalArgumentException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal totalQty() {
        // TODO: 汇总数量
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getDocNo() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<InboundLine> getLines() {
        // TODO: 返回只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
