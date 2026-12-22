package erp.visitor.p2;

import java.util.*;
import java.math.BigDecimal;

/**
 * 成本访问者
 */
public class CostVisitor implements BomVisitor {
    private final Deque<BigDecimal> qtyStack = new ArrayDeque<BigDecimal>();
    private BigDecimal total = BigDecimal.ZERO;

    public void visit(MaterialNode node) {
        // TODO: 单价 × 累乘用量 × 本节点用量，累加到 total
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(AssemblyNode node) {
        // TODO: 压入用量并加人工费，递归子件后弹出
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getTotal() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
