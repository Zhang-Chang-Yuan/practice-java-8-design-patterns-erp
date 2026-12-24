package erp.visitor.p2;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.Deque;

/** 成本访问者：qtyStack 维护当前路径的用量累乘。 */
public class CostVisitor implements BomVisitor {
    private final Deque<BigDecimal> qtyStack = new ArrayDeque<BigDecimal>();
    private BigDecimal total = BigDecimal.ZERO;

    public void visit(MaterialNode node) {
        BigDecimal cumulative = qtyStack.isEmpty()
                ? BigDecimal.ONE : qtyStack.peek();
        BigDecimal cost = node.getUnitPrice().multiply(node.getQty())
                .multiply(cumulative).setScale(2, RoundingMode.HALF_UP);
        total = total.add(cost);
        System.out.println("[成本] 采购件 " + node.code() + " 单价="
                + node.getUnitPrice().toPlainString() + " 用量=" + node.getQty()
                + " 累乘用量=" + cumulative.toPlainString() + " 成本=" + cost);
    }

    public void visit(AssemblyNode node) {
        BigDecimal parentCumulative = qtyStack.isEmpty()
                ? BigDecimal.ONE : qtyStack.peek();
        BigDecimal cumulative = parentCumulative.multiply(node.getQty());
        qtyStack.push(cumulative);
        try {
            BigDecimal labor = node.getLaborCost().multiply(cumulative)
                    .setScale(2, RoundingMode.HALF_UP);
            total = total.add(labor);
            System.out.println("[成本] 自制件 " + node.code() + " 人工费="
                    + node.getLaborCost().toPlainString() + " 累乘用量="
                    + cumulative.toPlainString() + " 人工成本=" + labor);
            for (BomElement child : node.getChildren()) {
                child.accept(this);
            }
        } finally {
            qtyStack.pop();
        }
    }

    public BigDecimal getTotal() {
        return total;
    }

    public boolean isStackEmpty() {
        return qtyStack.isEmpty();
    }

    public int getStackDepth() {
        return qtyStack.size();
    }
}
