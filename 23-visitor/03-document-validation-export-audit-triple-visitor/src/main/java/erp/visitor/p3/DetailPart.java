package erp.visitor.p3;

import java.util.*;
import java.math.BigDecimal;

/**
 * 明细
 */
public class DetailPart implements DocumentPart {
    private final List<BigDecimal> amounts = new ArrayList<BigDecimal>();

    public void accept(DocumentVisitor v) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String title() {
        // TODO: 返回 明细
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public DetailPart addAmount(BigDecimal amount) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<BigDecimal> getAmounts() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal sum() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
